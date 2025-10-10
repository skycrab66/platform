package com.fbi.platform.common.utils;

import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

/**
 * Created by yihaibo on 2025-09-08.
 *
 *  rethowxxx 需要在外层try catch
 *
 *  uncheckxxx 无需再try catch
 *
 *  可参考：https://github.com/jOOQ/jOOL
 *
 */
public final class LambdaExceptionUtil {

    @FunctionalInterface
    public interface ConsumerWithException<T, E extends Exception> {
        void accept(T t) throws E;
    }

    @FunctionalInterface
    public interface BiConsumerWithException<T, U, E extends Exception> {
        void accept(T t, U u) throws E;
    }

    @FunctionalInterface
    public interface FunctionWithException<T, R, E extends Exception> {
        R apply(T t) throws E;
    }

    @FunctionalInterface
    public interface SupplierWithException<T, E extends Exception> {
        T get() throws E;
    }

    @FunctionalInterface
    public interface RunnableWithException<E extends Exception> {
        void run() throws E;
    }

    /** .forEach(rethrowConsumer(name -> System.out.println(Class.forName(name)))); or .forEach(rethrowConsumer(ClassNameUtil::println)); */
    public static <T, E extends Exception> Consumer<T> rethrowConsumer(ConsumerWithException<T, E> consumer) throws E {
        return t -> {
            try {
                consumer.accept(t);
            }catch (Exception exception) {
                throwAsUnchecked(exception);
            }
        };
    }

    public static <T, U, E extends Exception> BiConsumer<T, U> rethrowBiConsumer(BiConsumerWithException<T, U, E> biConsumer) throws E {
        return (t, u) -> {
            try {
                biConsumer.accept(t, u);
            }catch (Exception exception) {
                throwAsUnchecked(exception);
            }
        };
    }

    /** .map(rethrowFunction(name -> Class.forName(name))) or .map(rethrowFunction(Class::forName)) */
    public static <T, R, E extends Exception> Function<T, R> rethrowFunction(FunctionWithException<T, R, E> function) throws E {
        return t -> {
            try {
                return function.apply(t);
            }catch (Exception exception) {
                throwAsUnchecked(exception);
                return null;
            }
        };
    }

    /** rethrowSupplier(() -> new StringJoiner(new String(new byte[]{77, 97, 114, 107}, "UTF-8"))), */
    public static <T, E extends Exception> Supplier<T> rethrowSupplier(SupplierWithException<T, E> function) throws E {
        return () -> {
            try {
                return function.get();
            }catch (Exception exception) {
                throwAsUnchecked(exception);
                return null;
            }
        };
    }

    /** uncheck(() -> Class.forName("xxx")); */
    public static void uncheck(RunnableWithException t) {
        try {
            t.run();
        }catch (Exception exception) {
            throwAsUnchecked(exception);
        }
    }

    /** uncheck(() -> Class.forName("xxx")); */
    public static <R, E extends Exception> R uncheck(SupplierWithException<R, E> supplier) {
        try {
            return supplier.get();
        }catch (Exception exception) {
            throwAsUnchecked(exception);
            return null;
        }
    }

    /** .map(LambdaExceptionUtil.uncheck(Future::get)) */
    public static <T, R, E extends Exception> Function<T, R> uncheck(FunctionWithException<T, R, E> function) {
        return t -> {
            try {
                return function.apply(t);
            } catch (Exception e) {
                throwAsUnchecked(e);
                return null;
            }
        };
    }

    /** uncheck(Class::forName, "xxx"); */
    public static <T, R, E extends Exception> R uncheck(FunctionWithException<T, R, E> function, T t) {
        try {
            return function.apply(t);
        }catch (Exception exception) {
            throwAsUnchecked(exception);
            return null;
        }
    }

    @SuppressWarnings ("unchecked")
    private static <E extends Throwable> void throwAsUnchecked(Exception exception) throws E {
        throw (E)exception;
    }
}