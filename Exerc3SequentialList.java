package ListaaFilasPilhasDeques;

import java.util.Scanner;

import java.util.Scanner;

class Exerc3SequentialList {
 protected int[] data;
 protected int size;
 protected int capacity;

 public Exerc3SequentialList(int initialCapacity) {
     if (initialCapacity <= 0) initialCapacity = 1;
     this.capacity = initialCapacity;
     this.data = new int[capacity];
     this.size = 0;
 }

 protected void ensureCapacity() {
     if (size >= capacity) {
         int newCapacity = capacity * 2;
         int[] newData = new int[newCapacity];
         for (int i = 0; i < size; i++) {
             newData[i] = data[i];
         }
         data = newData;
         capacity = newCapacity;
     }
 }
}