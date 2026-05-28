package ru.masha.injector;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Аннотация для пометки полей, в которые {@link Injector}
 * должен автоматически внедрить реализацию интерфейса.
 *
 * <p>Конкретный класс-реализация определяется из файла свойств
 * (по умолчанию {@code injector.properties} в classpath),
 * где ключом является полное имя интерфейса, а значением —
 * полное имя класса-реализации.</p>
 *
 * <p>Аннотация работает только для полей ({@link ElementType#FIELD})
 * и доступна во время выполнения ({@link RetentionPolicy#RUNTIME}).</p>
 *
 *
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface AutoInjectable {
}