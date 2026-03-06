package ru.samsonov.methods;

import ru.samsonov.generics.FunctionalInterface.Function;
import java.util.List;
import java.util.Arrays;

public class FunctionUtils {
    public static void demonstrate() {
            System.out.println("=== 3.1 ФУНКЦИЯ ===\n");

            // Пример 1: Строки -> Длины строк
            System.out.println("1. Строки -> Длины строк:");
            List<String> strings = Arrays.asList("qwerty", "asdfg", "zx");
            System.out.println("Исходный список: " + strings);

            // Создаем преобразователь строки в длину
            Function <String, Integer> stringLength  = new Function<String, Integer>() {

                @Override
                public Integer apply(String s) {
                    return s.length();
                }
            };

            List<Integer> lengths = GenericMethods.function(strings, stringLength);
            System.out.println("Длины строк: " + lengths);

            // Пример 2: Числа -> Модули чисел (с лямбда-выражением)
            System.out.println("\n2. Числа -> Модули чисел:");
            List<Integer> numbers = Arrays.asList(1, -3, 7);
            System.out.println("Исходный список: " + numbers);

            // Лямбда-выражение работает с нашим интерфейсом
            List<Integer> absoluteValues = GenericMethods.function(
                    numbers,
                    n -> Math.abs(n)
            );
            System.out.println("Модули чисел: " + absoluteValues);

            // Пример 3: Массивы -> Максимальные значения
            System.out.println("\n3. Массивы -> Максимальные значения:");
            List<int[]> arrays = Arrays.asList(
                    new int[]{3, 7, 2, 9},
                    new int[]{-5, -2, -8},
                    new int[]{10, 20, 5}
            );

            System.out.println("Исходные массивы:");
            for (int[] arr : arrays) {
                System.out.println("  " + Arrays.toString(arr));
            }

            // Создаем преобразователь массива в максимальное значение
            Function<int[], Integer> findMax = arr -> {
                int max = arr[0];
                for (int num : arr) {
                    if (num > max) max = num;
                }
                return max;
            };

            List<Integer> maxValues = GenericMethods.function(arrays, findMax);
            System.out.println("Максимальные значения: " + maxValues);
    }
}

