package ru.masha.injector;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Набор unit-тестов для класса {@link ConfigurationLoader}.
 */
class ConfigurationLoaderTest {

    @Test
    @DisplayName("Загрузчик успешно читает injector.properties из classpath")
    void shouldLoadDefaultConfigSuccessfully() {
        ConfigurationLoader loader = new ConfigurationLoader();

        // Проверяем, что для известного интерфейса находится реализация
        String implName = loader.getImplementationName(ru.masha.sample.SomeInterface.class);

        assertNotNull(implName, "Имя реализации не должно быть null");
        assertEquals("ru.masha.sample.SomeImpl", implName);
    }

    @Test
    @DisplayName("Выбрасывается InjectionException при отсутствии файла конфигурации")
    void shouldThrowExceptionWhenConfigFileIsMissing() {
        InjectionException exception = assertThrows(
                InjectionException.class,
                () -> new ConfigurationLoader("non-existent-config.properties")
        );

        assertTrue(exception.getMessage().contains("Configuration file not found"));
    }

    @Test
    @DisplayName("Возвращает null для интерфейса, которого нет в конфиге")
    void shouldReturnNullForUnknownInterface() {
        ConfigurationLoader loader = new ConfigurationLoader();

        // Используем встроенный интерфейс Java, которого точно нет в нашем конфиге
        String implName = loader.getImplementationName(Runnable.class);

        assertNull(implName, "Для неизвестного интерфейса должен вернуться null");
    }
}