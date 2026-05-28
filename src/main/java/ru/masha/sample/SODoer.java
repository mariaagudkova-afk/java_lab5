package ru.masha.sample;

/**
 * Реализация SomeOtherInterface, выводящая символ "C".
 */
public class SODoer implements SomeOtherInterface {

    @Override
    public void doSomeOther() {
        System.out.print("C");
    }
}