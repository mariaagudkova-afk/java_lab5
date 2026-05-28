package ru.masha.injector;

/**
 * Базовое исключение фреймворка внедрения зависимостей.
 * Выбрасывается, когда Injector не может выполнить внедрение.
 */
public class InjectionException extends RuntimeException {

    public InjectionException(String message) {
        super(message);
    }

    public InjectionException(String message, Throwable cause) {
        super(message, cause);
    }
}