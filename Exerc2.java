package ListaaFilasPilhasDeques;

public class Exerc2 {
	
	class SequentialList {
	    private int[] data;
	    private int size;
	    private int capacity;

	    public SequentialList(int initialCapacity) {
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

	    public void insert(int o) {
	        if (contains(o)) {
	            return; // já existe, não insere
	        }
	        if (size >= capacity) {
	            resize();
	        }
	        data[size] = o;
	        size++;
	    }

	    // Método auxiliar (opcional, mas mais claro)
	    public boolean contains(int value) {
	        for (int i = 0; i < size; i++) {
	            if (data[i] == value) {
	                return true;
	            }
	        }
	        return false;
	    }

	    // search pode ser mantido ou substituído por contains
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
	            System.out.print(data[i] + " ");
	        }
	        System.out.println();
	    }

	    public int size() {
	        return size;
	    }
	}

}
