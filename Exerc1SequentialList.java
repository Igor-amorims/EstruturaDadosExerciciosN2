package ListaaFilasPilhasDeques;

import java.util.Scanner;

class Exerc1SequentialList {
    private int[] data;
    private int size;
    private int capacity;

    public Exerc1SequentialList(int initialCapacity) {
        if (initialCapacity <= 0) initialCapacity = 1;
        this.capacity = initialCapacity;
        this.data = new int[capacity];
        this.size = 0;
    }

    private void resize() {
        capacity *= 2;
        int[] newData = new int[capacity];
        for (int i = 0; i < size; i++) {
            newData[i] = data[i];
        }
        data = newData;
    }

    public void insertAtEnd(int value) {
        if (size >= capacity) {
            resize();
        }
        data[size] = value;
        size++;
    }

    public void insertAtBeginning(int value) {
        if (size >= capacity) {
            resize();
        }
        for (int i = size; i > 0; i--) {
            data[i] = data[i - 1];
        }
        data[0] = value;
        size++;
    }

    public int search(int value) {
        for (int i = 0; i < size; i++) {
            if (data[i] == value) {
                return i;
            }
        }
        return -1;
    }

    public void print() {
        if (size == 0) {
            System.out.println("Lista vazia.");
            return;
        }
        for (int i = 0; i < size; i++) {
            System.out.print(data[i]);
            if (i < size - 1) System.out.print(" ");
        }
        System.out.println();
    }
}