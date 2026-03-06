package ru.samsonov.methods;

import java.util.*;
import ru.samsonov.generics.FunctionalInterface.CollectionAdder;
import ru.samsonov.generics.FunctionalInterface.CollectionCreator;

public class CollectUtils {
    private static class Collection {
        /**
         * 1. Разбиение на положительные и отрицательные числа
         * @return Map<Boolean, List<Integer>>
         */
        private static Map<Boolean, List<Integer>> separation(
                List<Integer> nums) {

            // Создатель: создаем HashMap
            CollectionCreator<Map<Boolean, List<Integer>>, Integer> creator =
                    () -> {
                        Map<Boolean, List<Integer>> map = new HashMap<>();
                        map.put(true, new ArrayList<>());
                        map.put(false, new ArrayList<>());
                        return map;
                    };

            // Добавляем число в нужный список
            CollectionAdder<Map<Boolean, List<Integer>>, Integer> adder =
                    (map, num) -> {
                        if (num > 0) {
                            map.get(true).add(num);
                        } else {
                            map.get(false).add(num);
                        }
                    };

            return GenericMethods.collect(nums, creator, adder);
        }

        /**
         * 2. Группировка строк по длине
         * Возвращает Map<Integer, List<String>>
         */
        private static Map<Integer, List<String>> collectByLen(
                List<String> strings) {

            CollectionCreator<Map<Integer, List<String>>, String> creator =
                    HashMap::new;

            CollectionAdder<Map<Integer, List<String>>, String> adder =
                    (map, str) -> {
                        int len = str.length();
                        if (!map.containsKey(len)) {
                            map.put(len, new ArrayList<>());
                        }
                        map.get(len).add(str);
                    };

            return GenericMethods.collect(strings, creator, adder);
        }

        /**
         * 3. Получение уникальных значений (Set)
         */
        private static Set<String> getUniq(List<String> strings) {
            CollectionCreator<Set<String>, String> creator =
                    HashSet::new;

            CollectionAdder<Set<String>, String> adder =
                    Set::add;

            return GenericMethods.collect(strings, creator, adder);
        }
    }

    public static void demonstrate() {
        System.out.println(
"=== 3.4 КОЛЛЕКЦИОНИРОВАНИЕ ===\n");

        // ЗАДАНИЕ 1: Разбиение на положительные и отрицательные
        System.out.println("1. РАЗБИЕНИЕ НА ПОЛОЖИТЕЛЬНЫЕ И ОТРИЦАТЕЛЬНЫЕ:");
        List<Integer> numbers = Arrays.asList(1, -3, 7, -5, 10, -2, 0);
        System.out.println("Исходный список: " + numbers);

        Map<Boolean, List<Integer>> result = Collection.separation(numbers);

        System.out.println("Положительные: " + result.get(true));
        System.out.println("Отрицательные и ноль: " + result.get(false));

        // ЗАДАНИЕ 2: Группировка строк по длине
        System.out.println("\n2. ГРУППИРОВКА СТРОК ПО ДЛИНЕ:");
        List<String> strings = Arrays.asList("qwerty", "asdfg", "zx", "qw", "abc", "hello");
        System.out.println("Исходный список: " + strings);

        Map<Integer, List<String>> groupedByLength = Collection.collectByLen(strings);

        System.out.println("Группировка по длине:");
        for (Map.Entry<Integer, List<String>> entry : groupedByLength.entrySet()) {
            System.out.println("  Длина " + entry.getKey() + ": " + entry.getValue());
        }

        // ЗАДАНИЕ 3: Уникальные значения (Set)
        System.out.println("\n3. УНИКАЛЬНЫЕ ЗНАЧЕНИЯ:");
        List<String> withDuplicates = Arrays.asList("qwerty", "asdfg", "qwerty", "zx", "qw", "asdfg");
        System.out.println("Список с дубликатами: " + withDuplicates);

        Set<String> unique = Collection.getUniq(withDuplicates);
        System.out.println("Уникальные значения: " + unique);

    }
}