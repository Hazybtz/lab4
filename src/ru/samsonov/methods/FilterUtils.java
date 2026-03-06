package ru.samsonov.methods;

import ru.samsonov.generics.FunctionalInterface.Filter;
import java.util.List;
import java.util.Arrays;

public class FilterUtils {

    public static void demonstrate() {
        System.out.println("\n=== 3.2 ФИЛЬТР ===\n");

        // Пример 1: Фильтр строк по длине
        System.out.println("1. Фильтр строк (длина >= 3):");
        List<String> strings = Arrays.asList("qwerty", "asdfg", "zx", "abc", "qw");
        System.out.println("Исходный список: " + strings);

        // Создаем проверку для строк
        Filter<String> lengthGreaterThree  = s -> s.length() >= 3;

        List<String> longStrings = GenericMethods.filter(strings, lengthGreaterThree);
        System.out.println("Строки с длиной >= 3: " + longStrings);

        // Пример 2: Фильтр положительных чисел
        System.out.println("\n2. Фильтр положительных чисел:");
        List<Integer> numbers = Arrays.asList(1, -3, 7, -5, 10, -2);
        System.out.println("Исходный список: " + numbers);

        Filter<Integer> positive = n -> n > 0;

        List<Integer> positiveNumbers = GenericMethods.filter(numbers, positive);
        System.out.println("Положительные числа: " + positiveNumbers);

        // Пример 3: Фильтр массивов без положительных элементов
        System.out.println("\n3. Фильтр массивов (нет положительных элементов):");
        List<int[]> arrays = Arrays.asList(
                new int[]{-3, -7, -2},
                new int[]{1, -2, 3},
                new int[]{-5, -1, -8},
                new int[]{0, -1, -2}
        );

        System.out.println("Исходные массивы:");
        for (int[] arr : arrays) {
            System.out.println("  " + Arrays.toString(arr));
        }

        Filter<int[]> notPositive  = arr -> {
            for (int num : arr) {
                if (num > 0) return false;
            }
            return true;
        };

        List<int[]> arraysWithoutPositive = GenericMethods.filter(arrays, notPositive);

        System.out.println("Массивы без положительных элементов:");
        for (int[] arr : arraysWithoutPositive) {
            System.out.println("  " + Arrays.toString(arr));
        }
    }
}