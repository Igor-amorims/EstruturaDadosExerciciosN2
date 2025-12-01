package ListaaFilasPilhasDeques;

	class Exerc3ListaOrdenada extends Exerc3SequentialList {

	 public Exerc3ListaOrdenada(int initialCapacity) {
	     super(initialCapacity);
	 }

	 public void insert(int value) {
	     for (int i = 0; i < size; i++) {
	         if (data[i] == value) {
	             return;
	         }
	     }

	     ensureCapacity();

	     int pos = size;
	     for (int i = 0; i < size; i++) {
	         if (data[i] > value) {
	             pos = i;
	             break;
	         }
	     }

	     for (int i = size; i > pos; i--) {
	         data[i] = data[i - 1];
	     }

	     data[pos] = value;
	     size++;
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