package ru.samsonov.generics;

/**
 *  Обобщенный класс Box (Коробка), который может хранить один объект
 *  @param <T> тип хранимого объекта
 */
public class Box<T> {
    private T content;      // содержимое коробки
    private boolean isFilled; // флаг: заполнена ли коробка

    /**
     * Конструктор создает пустую коробку
     */
    public Box() {
        this.content = null;
        this.isFilled = false;
    }

    /**
     * Положить объект в коробку
     * @param item объект для хранения
     * @throws IllegalStateException если коробка уже заполнена
     */
    public void put(T item) {
        if (isFilled) {
            throw new IllegalStateException("Коробка уже заполнена! Нельзя положить новый объект.");
        }
        this.content = item;
        this.isFilled = true;
        System.out.println("Объект помещен в коробку: " + item);
    }

    /**
     * Взять объект из коробки
     * @return хранимый объект или null, если коробка пуста
     */
    public T take() {
        if (!isFilled) {
            System.out.println("Коробка пуста, нечего брать");
            return null;
        }

        T item = content;
        content = null; // обнуляем ссылку
        isFilled = false;
        System.out.println("Объект взят из коробки: " + item);
        return item;
    }

    /**
     * Проверка, заполнена ли коробка
     * @return true если коробка содержит объект
     */
    public boolean isFilled() {
        return isFilled;
    }

    /**
     * Посмотреть содержимое коробки без извлечения
     * @return хранимый объект или null
     */
    public T lookContent() {
        return content;
    }

    /**
     * Очистить коробку
     */
    public void clear() {
        content = null;
        isFilled = false;
        System.out.println("Коробка очищена");
    }

    @Override
    public String toString() {
        if (isFilled) {
            return "Коробка содержит: " + content;
        } else {
            return "Коробка пуста";
        }
    }
}
