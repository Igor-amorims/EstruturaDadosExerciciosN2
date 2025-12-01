package ListaaFilasPilhasDeques;

public class Exerc8 {
	
	    protected int[] data;
	    protected int size;
	    protected int capacity;

	    public Exerc8(int initialCapacity) {
	        if (initialCapacity <= 0) initialCapacity = 1;
	        this.capacity = initialCapacity;
	        this.data = new int[capacity];
	        this.size = 0;
	    }

	    public Exerc8() {
	        this(10);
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

	    public void add(int value) {
	        ensureCapacity();
	        data[size] = value;
	        size++;
	    }

	    public void transferirMaior() {
	        if (size == 0) {
	            System.out.println("Lista vazia.");
	            return;
	        }

	        if (size == 1) {
	            System.out.println("Lista com um só nó.");
	            return;
	        }

	        int indiceMaior = 0;
	        for (int i = 1; i < size; i++) {
	            if (data[i] > data[indiceMaior]) {
	                indiceMaior = i;
	            }
	        }

	        if (indiceMaior == 0) {
	            System.out.println("Maior valor já está no início da lista.");
	            return;
	        }

	        int valorMaior = data[indiceMaior];

	        for (int i = indiceMaior; i > 0; i--) {
	            data[i] = data[i - 1];
	        }

	        data[0] = valorMaior;
	    }

	    public int size() {
	        return size;
	    }

	    public int get(int index) {
	        if (index < 0 || index >= size) {
	            throw new IndexOutOfBoundsException("Índice inválido: " + index);
	        }
	        return data[index];
	    }

	    @Override
	    public String toString() {
	        if (size == 0) return "[]";
	        StringBuilder sb = new StringBuilder();
	        sb.append('[');
	        for (int i = 0; i < size; i++) {
	            sb.append(data[i]);
	            if (i < size - 1) sb.append(", ");
	        }
	        sb.append(']');
	        return sb.toString();
	    }

		public void insert(int valor, int pos) {			
		}
	}

