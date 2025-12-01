package ListaaFilasPilhasDeques;

public class Exerc7 {

	    protected int[] data;
	    protected int size;
	    protected int capacity;

	    public Exerc7(int initialCapacity) {
	        if (initialCapacity <= 0) initialCapacity = 1;
	        this.capacity = initialCapacity;
	        this.data = new int[capacity];
	        this.size = 0;
	    }

	    public Exerc7() {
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

	    // Método solicitado: concatena a lista 'l' ao final desta lista
	    public void concat(Exerc7 l) {
	        if (l == null || l.size == 0) {
	            return; // nada a concatenar
	        }

	        // Garante capacidade suficiente para todos os novos elementos
	        while (size + l.size > capacity) {
	            ensureCapacity(); // dobra a capacidade até caber tudo
	        }

	        // Copia todos os elementos de 'l' para o final desta lista
	        for (int i = 0; i < l.size; i++) {
	            data[size + i] = l.data[i];
	        }
	        size += l.size;
	    }

	    // === Métodos auxiliares (mantidos para funcionalidade completa) ===

	    public void add(int value) {
	        ensureCapacity();
	        data[size] = value;
	        size++;
	    }

	    public int get(int index) {
	        if (index < 0 || index >= size) {
	            throw new IndexOutOfBoundsException("Índice inválido: " + index);
	        }
	        return data[index];
	    }

	    public int size() {
	        return size;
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
	}

