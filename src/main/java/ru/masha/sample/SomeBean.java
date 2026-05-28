package ru.masha.sample;

import ru.masha.injector.AutoInjectable;

/**
 * Демонстрационный бин, поля которого внедряются Injector.
 *
 * <p>Обратите внимание: поля нигде не инициализируются явно.
 * Их заполняет {@link ru.masha.injector.Injector} на основе
 * файла {@code injector.properties}.</p>
 */
public class SomeBean {

    @AutoInjectable
    private SomeInterface field1;

    @AutoInjectable
    private SomeOtherInterface field2;

    /**
     * Вызывает методы внедрённых зависимостей.
     * При правильной конфигурации выводит "AC".
     */
    public void foo() {
        field1.doSomething();
        field2.doSomeOther();
    }
}