package ru.masha.sample;

/**
 * Альтернативная реализация SomeInterface, выводящая символ "B".
 * Используется для демонстрации смены реализации через properties.
 */
public class OtherImpl implements SomeInterface {

    @Override
    public void doSomething() {
        System.out.print("B");
    }
}