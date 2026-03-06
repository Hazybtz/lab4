package ru.samsonov.student;

import ru.samsonov.checkInput.CheckInput;

public class StudentsUtils {
    public static void demonstrate() {
        System.out.println("\n=== СРАВНЕНИЕ СТУДЕНТОВ ===");
        try {
            // Создание первого студента с проверкой ввода
            System.out.println("\n--- Ввод данных первого студента ---");
            Student student1 = createStudent();

            // Создание второго студента с проверкой ввода
            System.out.println("\n--- Ввод данных второго студента ---");
            Student student2 = createStudent();

            // Вывод информации о студентах
            System.out.println("\n--- Информация о студентах ---");
            System.out.println("Студент 1: " + student1);
            System.out.println("Средняя оценка: " + student1.getAverageGrade());
            System.out.println("\nСтудент 2: " + student2);
            System.out.println("Средняя оценка: " + student2.getAverageGrade());

            // Сравнение студентов
            System.out.println("\n--- Результат сравнения ---");
            int result = student1.сравнить(student2);

            if (result > 0) {
                System.out.println("Студент '" + student1.getName() +
                        "' имеет БОЛЬШУЮ среднюю оценку, чем студент '" +
                        student2.getName() + "'");
            } else if (result < 0) {
                System.out.println("Студент '" + student1.getName() +
                        "' имеет МЕНЬШУЮ среднюю оценку, чем студент '" +
                        student2.getName() + "'");
            } else {
                System.out.println("Средние оценки студентов '" + student1.getName() +
                        "' и '" + student2.getName() + "' ОДИНАКОВЫ");
            }

            System.out.println("\nРезультат метода сравнить(): " + result);

        } catch (Exception e) {
            System.out.println("Произошла ошибка: " + e.getMessage());
        }

    }

    private static Student createStudent() {
        String name = CheckInput.getString("Введите имя студента: ");

        // Создание студента
        Student student = new Student(name);
        System.out.println("Создан студент: \n" + student);

        // Ввод количества оценок
        int gradeCount = CheckInput.getInt("\nСколько оценок хотите добавить? ");

        // Ввод оценок
        for (int i = 0; i < gradeCount; i++) {
            while (true) {
                try {
                    int grade = CheckInput.getInt("Введите оценку " + (i + 1) + " (2-5): ");

                    // Пытаемся добавить оценку
                    student.addGrade(grade);
                    break;

                } catch (IllegalArgumentException e) {
                    // Ошибка от Student.addGrade()
                    System.out.println("❌ " + e.getMessage());
                    System.out.println("Попробуйте снова.");
                }
            }
        }
        return student;
    }
}
