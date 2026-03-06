package ru.samsonov.methods;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import ru.samsonov.generics.FunctionalInterface.*;

public class GenericMethods {

    /**
     * 3.1 Функция - применяет преобразование к каждому элементу
     */
    public static <T, P> List<P> function(List<T> list, Function<T, P> function) {
        List<P> result = new ArrayList<>();
        for (T item : list) {
            result.add(function.apply(item));
        }
        return result;
    }

    /**
     * 3.2 Фильтр - оставляет только элементы, прошедшие проверку
     */
    public static <T> List<T> filter(List<T> list, Filter<T> filter) {
        List<T> result = new ArrayList<>();
        for (T item : list) {
            if (filter.test(item)) {
                result.add(item);
            }
        }
        return result;
    }

    /**
     * 3.3 Сокращение - сводит список к одному значению (с начальным значением)
     */
    public static <T> T reduce(List<T> list, Reduction<T> reduction, T initial) {
        T result = initial;
        for (T item : list) {
            result = reduction.apply(result, item);
        }
        return result;
    }

    /**
     * 3.3 Сокращение - для непустого списка (без начального значения)
     */
    public static <T> T reduce(List<T> list, Reduction<T> reduction) {
        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException("Список не может быть пустым");
        }

        T result = list.getFirst();
        for (int i = 1; i < list.size(); i++) {
            result = reduction.apply(result, list.get(i));
        }
        return result;
    }


    public static <T, P> P collect(List<T> sourceList,
                                   CollectionCreator<P, T> creator,
                                   CollectionAdder<P, T> adder) {
        // 1. Создаем пустую коллекцию
        P result = creator.create();

        // 2. Добавляем для каждого элемента исходного списка
        for (T element : sourceList) {
            // В результирующую коллекцию
            adder.add(result, element);
        }

        return result;
    }
}