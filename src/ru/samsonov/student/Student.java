package ru.samsonov.student;

import ru.samsonov.generics.Сравнимое;
import java.util.Arrays;

public class Student implements Сравнимое<Student> {
    private String name;
    private int[] grades;

    public Student(String name, int... grades) {
        this.name = name;
        if (grades != null) {
            // Проверяем каждую оценку
            for (int grade : grades) {
                if (grade < 2 || grade > 5) {
                    throw new IllegalArgumentException(
                            "Оценка " + grade + " недопустима. Оценки должны быть от 2 до 5"
                    );
                }
            }
            // Копируем массив для безопасности
            this.grades = Arrays.copyOf(grades, grades.length);
            this.grades = Arrays.copyOf(grades, grades.length);
        } else {
            this.grades = new int[0];
        }
    }

    public String getName() {
        return name;
    }

    public int[] getGrades() {
        return Arrays.copyOf(grades, grades.length);
    }

    public double getAverageGrade() {
        if (grades.length == 0) {
            return 0.0;
        }

        int sum = 0;
        for (int grade : grades) {
            sum += grade;
        }
        return (double) sum / grades.length;
    }

    public boolean isExcellentStudent() {
        if (grades.length == 0) {
            return false;
        }

        for (int grade : grades) {
            if (grade != 5) {
                return false;
            }
        }
        return true;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void addGrade(int grade) {
        if (grade < 2 || grade > 5) {
            throw new IllegalArgumentException("Оценка должна быть от 2 до 5");
        }
        int[] newGrades = Arrays.copyOf(grades, grades.length + 1);
        newGrades[newGrades.length - 1] = grade;
        grades = newGrades;
    }

    public void setGrades(int[] grades) {
        if (grades == null) {
            this.grades = new int[0];
            return;
        }
        for (int g : grades) {
            if (g < 2 || g > 5) {
                throw new IllegalArgumentException("Некорректная оценка: " + g);
            }
        }
        this.grades = Arrays.copyOf(grades, grades.length);
    }

    public String toString() {
        return "Имя: " + name + " Оценки: " + Arrays.toString(grades);
    }

    @Override
    public int сравнить(Student другойСтудент) {
        if (this.getAverageGrade() > другойСтудент.getAverageGrade()) {
            return 1;
        } else if (this.getAverageGrade() < другойСтудент.getAverageGrade()) {
            return -1;
        } else {
            return 0;
        }
    }
}
