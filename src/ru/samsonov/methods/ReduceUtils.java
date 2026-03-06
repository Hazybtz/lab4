package ru.samsonov.methods;

import ru.samsonov.generics.FunctionalInterface;
import ru.samsonov.generics.FunctionalInterface.Reduction;
import ru.samsonov.generics.FunctionalInterface.Function;

import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

public class ReduceUtils {

    public static void demonstrate() {
        System.out.println("\n=== 3.3 СОКРАЩЕНИЕ ===\n");

        // Пример 1: Объединение строк
        System.out.println("1. Объединение строк:");
        List<String> strings = Arrays.asList("qwerty", "asdfg", "zx");
        System.out.println("Исходный список: " + strings);

        Reduction<String> joining = (s1, s2) -> s1 + s2;

        String concatenated = GenericMethods.reduce(strings, joining, "");
        System.out.println("Результат: \"" + concatenated + "\"");

        // Пример 2: Сумма чисел
        System.out.println("\n2. Сумма чисел:");
        List<Integer> numbers = Arrays.asList(1, -3, 7);
        System.out.println("Исходный список: " + numbers);

        Reduction<Integer> sum = (a, b) -> a + b;

        int result = GenericMethods.reduce(numbers, sum, 0);
        System.out.println("Сумма: " + result);

        // Пример 3: Общее количество элементов в списке списков
        System.out.println("\n3. Общее количество элементов в списке списков:");

        List<List<Integer>> listOfLists = Arrays.asList(
                Arrays.asList(1, 2, 3),
                Arrays.asList(4, 5),
                Arrays.asList(6, 7, 8, 9),
                Arrays.asList()
        );

        System.out.println("Список списков:");
        for (List<Integer> list : listOfLists) {
            System.out.println("  " + list);
        }

        // Через function + reduction
        Function<List<Integer>, Integer> getSize = list -> list.size();
        List<Integer> sizes = GenericMethods.function(listOfLists, getSize);
        System.out.println("Размеры списков: " + sizes);

        // Затем суммируем размеры
        Reduction<Integer> summa = (a, b) -> a + b;
        int totalSize = GenericMethods.reduce(sizes, summa, 0);
        System.out.println("Общее количество элементов: " + totalSize);

        // Пример 4: Работа с пустым списком
        System.out.println("\n4. Работа с пустым списком:");

        List<String> emptyList = new ArrayList<>();
        System.out.println("Пустой список: " + emptyList);

        String emptyResult = GenericMethods.reduce(emptyList, joining, "ПУСТО");
        System.out.println("Результат для пустого: \"" + emptyResult + "\"");
    }
}