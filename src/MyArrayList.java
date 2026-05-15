/*

Завдання 2 - LinkedList
Напишіть свій клас MyLinkedList як аналог класу LinkedList.

Не можна використовувати масив. Кожний елемент повинен бути окремим об'єктом-посередником (Node - нода), що зберігає посилання на попередній та наступний елемент колекції (двозв'язний список).

Методи

add(Object value) додає елемент в кінець
remove(int index) видаляє елемент із вказаним індексом
clear() очищає колекцію
size() повертає розмір колекції
get(int index) повертає елемент за індексом

*/

public class MyArrayList<E> {
    private E[] array;
    private int size;

    public MyArrayList() {
        array = (E[]) new Object[10];
        size = 0; // скільки зайнято комірок
    }

    public int size() {
        return size;
    }

    public void add(E value) {
        if (size == array.length) {
            resize();
        }
        array[size] = value;
        size++;
    }

    // викликається, якщо масив переповнений
    private void resize() {
        int newCapacity = array.length * 2;
        E[] newArray = (E[]) new Object[newCapacity];

        // перенесення старого масиву в новий, розширений масив
        for (int i = 0; i < array.length; i++) {
            newArray[i] = array[i];
        }

        array = newArray;
    }

    public E get(int index) {
        checkIndex(index);
        return array[index];
    }

    // захист від помилок
    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
    }

    public void remove(int index) {
        checkIndex(index);

        for (int i = index; i < size - 1; i++) {
            array[i] = array[i + 1];
        }

        array[size - 1] = null;
        size--;
    }

    public void clear() {
        for (int i = 0; i < size; i++) {
            array[i] = null;
        }
        size = 0;
    }

    @Override
    public String toString() {
        if (size == 0) {
            return "[]";
        }

        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            sb.append(array[i]);
            if (i < size - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
