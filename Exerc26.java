package ListaaFilasPilhasDeques;

import java.util.Arrays;

public class Exerc26 {
	
	    private int[] data;
	    private int top;
	    private int capacity;

	    public Exerc26(int size) {
	        capacity = size;
	        data = new int[capacity];
	        top = -1;
	    }

	    public void push(int value) {
	        if (top < capacity - 1) {
	            data[++top] = value;
	        } else {
	            throw new RuntimeException("Stack overflow");
	        }
	    }

	    public int pop() {
	        if (top >= 0) {
	            return data[top--];
	        } else {
	            throw new RuntimeException("Stack underflow");
	        }
	    }

	    public void printState() {
	        System.out.print("Pilha s: [");
	        for (int i = 0; i <= top; i++) {
	            System.out.print(data[i]);
	            if (i < top) System.out.print(", ");
	        }
	        System.out.println("]");
	    }

	    public Exerc26 copy() {
	        Exerc26 newStack = new Exerc26(capacity);
	        for (int i = 0; i <= top; i++) {
	            newStack.push(data[i]);
	        }
	        return newStack;
	    }
	}

	class Queue {
	    private int[] data;
	    private int front;
	    private int rear;
	    private int size;
	    private int capacity;

	    public Queue(int size) {
	        capacity = size;
	        data = new int[capacity];
	        front = 0;
	        rear = -1;
	        this.size = 0;
	    }

	    public void enqueue(int value) {
	        if (size < capacity) {
	            rear = (rear + 1) % capacity;
	            data[rear] = value;
	            size++;
	        } else {
	            throw new RuntimeException("Queue overflow");
	        }
	    }

	    public int dequeue() {
	        if (size > 0) {
	            int value = data[front];
	            front = (front + 1) % capacity;
	            size--;
	            return value;
	        } else {
	            throw new RuntimeException("Queue underflow");
	        }
	    }

	    public int getFirst() {
	        if (size > 0) {
	            return data[front];
	        } else {
	            throw new RuntimeException("Queue is empty");
	        }
	    }

	    public void printState() {
	        System.out.print("Fila q: [");
	        for (int i = 0; i < size; i++) {
	            int index = (front + i) % capacity;
	            System.out.print(data[index]);
	            if (i < size - 1) System.out.print(", ");
	        }
	        System.out.println("]");
	    }

	    public Queue copy() {
	        Queue newQueue = new Queue(capacity);
	        for (int i = 0; i < size; i++) {
	            int index = (front + i) % capacity;
	            newQueue.enqueue(data[index]);
	        }
	        return newQueue;
	    }
	}
