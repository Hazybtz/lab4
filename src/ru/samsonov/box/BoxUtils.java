package ru.samsonov.box;

import ru.samsonov.geometry.*;
import ru.samsonov.generics.Box;
import ru.samsonov.checkInput.CheckInput;

public class BoxUtils {
    /**
     * МЕТОД, КОТОРЫЙ ПРИНИМАЕТ КОРОБКУ С РАЗНЫМИ ВИДАМИ ПАРАМЕТРИЗАЦИИ
     * и кладет в нее трехмерную точку
     *
     * @param box коробка, которая может быть параметризована:
     *            - Использование маски
     *            - Класс Point (родитель) - МОЖНО
     *            - Point3D (сам класс) - МОЖНО
     *            - Object (суперкласс всех) - МОЖНО
     *            - Потомки класса Point3D - НЕЛЬЗЯ
     */
    public static void putPoint3DInBox(Box<? super Point3D> box) {
        if (box.isFilled()) {
            throw new IllegalStateException("Коробка уже заполнена!");
        }

        double x = CheckInput.getDouble("Введите X координату: ");
        double y = CheckInput.getDouble("Введите Y координату: ");
        double z = CheckInput.getDouble("Введите Z координату: ");

        Point3D point = new Point3D(x, y, z);
        System.out.println("\nТочка 3D: " + point);

        box.put(point);
        System.out.println("Точка " + point + " помещена в коробку");
    }

    /**
     * Демонстрация работы с разными коробки
     */
    public static void demonstrate() {
        System.out.println("\n=== ДЕМОНСТРАЦИЯ КОРОБКА ===\n");

        Box<Point3D> point3DBox = new Box<>();
        System.out.println("Box<Point3D>:");
        putPoint3DInBox(point3DBox);
        System.out.println(point3DBox);
        point3DBox.take();

    }
}
