package ru.masha.injector;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.masha.sample.SomeBean;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Набор unit-тестов для класса {@link Injector}.
 *
 * @author Masha
 * @version 1.0
 */
class InjectorTest {

    @Test
    @DisplayName("Инжектор успешно внедряет зависимости в SomeBean")
    void shouldInjectDependenciesIntoBean() {
        SomeBean bean = new SomeBean();
        Injector injector = new Injector();

        SomeBean injectedBean = injector.inject(bean);

        // Проверяем, что метод foo() не выбрасывает NullPointerException
        // Это означает, что поля field1 и field2 были успешно инициализированы
        assertDoesNotThrow(injectedBean::foo,
                "Метод foo() должен работать после внедрения зависимостей");
    }

    @Test
    @DisplayName("Инжектор возвращает тот же самый объект")
    void shouldReturnSameObjectInstance() {
        SomeBean originalBean = new SomeBean();
        Injector injector = new Injector();

        SomeBean injectedBean = injector.inject(originalBean);

        assertSame(originalBean, injectedBean,
                "Инжектор должен модифицировать и возвращать исходный объект");
    }

    @Test
    @DisplayName("Выбрасывается InjectionException при передаче null")
    void shouldThrowExceptionWhenInjectingIntoNull() {
        Injector injector = new Injector();

        InjectionException exception = assertThrows(
                InjectionException.class,
                () -> injector.inject(null)
        );

        assertTrue(exception.getMessage().contains("null"));
    }

    @Test
    @DisplayName("Инжектор игнорирует объекты без аннотаций")
    void shouldIgnoreObjectsWithoutAnnotations() {
        Object plainObject = new Object();
        Injector injector = new Injector();

        Object result = injector.inject(plainObject);

        assertSame(plainObject, result,
                "Объект без @AutoInjectable полей должен вернуться без изменений");
    }

    @Test
    @DisplayName("Выбрасывается исключение, если в конфиге нет нужной реализации")
    void shouldThrowExceptionWhenImplementationNotConfigured() {
        // Создаём инжектор с пустым конфигом
        ConfigurationLoader emptyConfig = new ConfigurationLoader("empty-test.properties");
        Injector injector = new Injector(emptyConfig);

        SomeBean bean = new SomeBean();

        InjectionException exception = assertThrows(
                InjectionException.class,
                () -> injector.inject(bean)
        );

        assertTrue(exception.getMessage().contains("No implementation configured"));
    }
}