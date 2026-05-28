package ru.masha.sample;

/**
 * Реализация SomeInterface, выводящая символ "A".
 */
public class SomeImpl implements SomeInterface {

    @Override
    public void doSomething() {
        System.out.print("A");
    }
}