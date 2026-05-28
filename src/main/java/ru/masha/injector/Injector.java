package ru.masha.injector;

import java.lang.reflect.Field;

/**
 * Инжектор зависимостей на основе рефлексии.
 *
 * Анализирует поля переданного объекта, помеченные {@link AutoInjectable},
 * и внедряет в них экземпляры классов, указанные в файле конфигурации.
 *
 * Пример использования:
 * SomeBean bean = new Injector().inject(new SomeBean());
 * bean.foo();
 *
 * @author Masha
 * @version 1.0
 */
public class Injector {

    private final ConfigurationLoader configuration;

    /**
     * Создаёт инжектор с конфигурацией по умолчанию.
     */
    public Injector() {
        this(new ConfigurationLoader());
    }

    /**
     * Создаёт инжектор с заданным загрузчиком конфигурации.
     *
     * @param configuration загрузчик конфигурации
     */
    public Injector(ConfigurationLoader configuration) {
        this.configuration = configuration;
    }

    /**
     * Внедряет зависимости во все поля объекта, помеченные {@link AutoInjectable}.
     *
     * @param object объект, в который внедряются зависимости
     * @param <T>    тип объекта
     * @return тот же объект с заполненными полями
     * @throws InjectionException если внедрение невозможно
     */
    public <T> T inject(T object) {
        if (object == null) {
            throw new InjectionException("Cannot inject into null object");
        }

        Class<?> clazz = object.getClass();
        for (Field field : clazz.getDeclaredFields()) {
            if (field.isAnnotationPresent(AutoInjectable.class)) {
                injectField(object, field);
            }
        }
        return object;
    }

    /**
     * Внедряет значение в конкретное поле.
     *
     * @param target объект-владелец поля
     * @param field  поле для внедрения
     */
    private void injectField(Object target, Field field) {
        Class<?> fieldType = field.getType();
        String implName = configuration.getImplementationName(fieldType);

        if (implName == null) {
            throw new InjectionException(
                    "No implementation configured for: " + fieldType.getName());
        }

        Object instance = createInstance(implName, fieldType);
        setFieldValue(target, field, instance);
    }

    /**
     * Создаёт экземпляр класса через конструктор без параметров.
     *
     * @param className  полное имя класса
     * @param targetType ожидаемый тип (для проверки)
     * @return созданный экземпляр
     */
    private Object createInstance(String className, Class<?> targetType) {
        try {
            Class<?> implClass = Class.forName(className);
            if (!targetType.isAssignableFrom(implClass)) {
                throw new InjectionException(
                        implClass.getName() + " is not assignable to " + targetType.getName());
            }
            return implClass.getDeclaredConstructor().newInstance();
        } catch (ReflectiveOperationException e) {
            throw new InjectionException("Cannot instantiate: " + className, e);
        }
    }

    /**
     * Устанавливает значение поля, обходя модификатор доступа.
     *
     * @param target объект-владелец
     * @param field  поле
     * @param value  значение
     */
    private void setFieldValue(Object target, Field field, Object value) {
        try {
            field.setAccessible(true);
            field.set(target, value);
        } catch (IllegalAccessException e) {
            throw new InjectionException(
                    "Cannot set value to field: " + field.getName(), e);
        }
    }
}