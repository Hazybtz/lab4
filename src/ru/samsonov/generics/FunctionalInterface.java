package ru.samsonov.generics;

public interface FunctionalInterface {
    /**
     * Свой функциональный интерфейс для преобразования
     */

    interface Function<T, P> {
        /**
         * Применяет преобразование к значению
         * @param item исходное значение
         * @return преобразованное значение
         */
        P apply(T item);
    }

    /**
     * Свой функциональный интерфейс для проверки условия
     */
    interface Filter<T> {
        /**
         * Проверяет, удовлетворяет ли значение условию
         * @param item проверяемое значение
         * @return true если условие выполнено
         */
        boolean test(T item);
    }

    /**
     * Свой функциональный интерфейс для свертки
     */
    interface Reduction<T> {
        /**
         * Применяет операцию к двум значениям
         * @param first первое значение
         * @param second второе значение
         * @return результат операции
         */
        T apply(T first, T second);
    }

    /**
     * Функциональный интерфейс для создания коллекции
     */
    interface CollectionCreator<P, T> {
        /**
         * Создает новую коллекцию типа P
         * @return новая коллекция
         */
        P create();
    }

    /**
     * Функциональный интерфейс для добавления элемента в коллекцию
     */
    interface CollectionAdder<P, T> {
        /**
         * Добавляет элемент в коллекцию
         * @param collection  целевая коллекция
         * @param value добавляемый элемент
         */
        void add(P collection, T value);
    }
}
