package ru.samsonov.main;

import ru.samsonov.box.BoxUtils;
import ru.samsonov.student.StudentsUtils;
import ru.samsonov.methods.*;
import ru.samsonov.checkInput.CheckInput;

public class Main {

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== ГЛАВНОЕ МЕНЮ (9 вариант)===");
            System.out.println("1. Задача 1 (3, 4)");
            System.out.println("2. Задача 2 (3)");
            System.out.println("3. Задача 3 (1-4)");
            System.out.println("0. Выход");

            int choice = CheckInput.getInt("Выберите задачу: ");

            switch (choice) {
                case 1:
                    StudentsUtils.demonstrate();
                    break;
                case 2:
                    BoxUtils.demonstrate();
                    break;
                case 3:
                    FunctionUtils.demonstrate();
                    FilterUtils.demonstrate();
                    ReduceUtils.demonstrate();
                    CollectUtils.demonstrate();
                    break;
                case 0:
                    System.out.println("Выход...");
                    return;
                default:
                    System.out.println("Неверный выбор!");
            }
        }
    }

}
