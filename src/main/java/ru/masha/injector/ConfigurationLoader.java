package ru.masha.injector;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Загрузчик конфигурации внедрения из файла .properties.
 *
 * Файл ищется в classpath. Формат записей:
 * full.interface.Name=full.implementation.ClassName
 *
 * @author Masha
 * @version 1.0
 */
public class ConfigurationLoader {

    /** Имя файла конфигурации по умолчанию. */
    public static final String DEFAULT_CONFIG = "injector.properties";

    private final Properties properties;

    /**
     * Создаёт загрузчик с конфигурацией по умолчанию.
     */
    public ConfigurationLoader() {
        this(DEFAULT_CONFIG);
    }

    /**
     * Создаёт загрузчик с указанным именем файла конфигурации.
     *
     * @param resourceName имя ресурса в classpath
     * @throws InjectionException если файл не найден или не может быть прочитан
     */
    public ConfigurationLoader(String resourceName) {
        this.properties = new Properties();
        try (InputStream in = getClass().getClassLoader().getResourceAsStream(resourceName)) {
            if (in == null) {
                throw new InjectionException("Configuration file not found: " + resourceName);
            }
            properties.load(in);
        } catch (IOException e) {
            throw new InjectionException("Failed to read configuration: " + resourceName, e);
        }
    }

    /**
     * Возвращает полное имя класса-реализации для данного интерфейса.
     *
     * @param interfaceType тип интерфейса
     * @return имя класса-реализации или null, если запись отсутствует
     */
    public String getImplementationName(Class<?> interfaceType) {
        return properties.getProperty(interfaceType.getName());
    }
}