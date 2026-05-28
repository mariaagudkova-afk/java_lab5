package ru.masha.sample;

import ru.masha.injector.Injector;

/**
 * Точка входа для демонстрации работы инжектора.
 *
 * <p>При запуске выводит "AC". Если в {@code injector.properties}
 * поменять {@code SomeImpl} на {@code OtherImpl}, выведется "BC".</p>
 */
public final class Main {

    private Main() {
    }

    /**
     * Главный метод приложения.
     *
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {
        SomeBean bean = new Injector().inject(new SomeBean());
        bean.foo();
    }
}