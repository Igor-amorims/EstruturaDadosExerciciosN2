package ListaaFilasPilhasDeques;

import java.util.Scanner;

public class Exerc3Principal {
	
	 public static void main(String[] args) {
	     Scanner scanner = new Scanner(System.in);

	     Exerc3ListaOrdenada lista = new Exerc3ListaOrdenada(5);

	     lista.insert(50);
	     lista.insert(30);
	     lista.insert(70);
	     lista.insert(10);
	     lista.insert(90);

	     System.out.println("Lista inicial (ordenada):");
	     lista.print(); 
	     System.out.print("Digite um valor X para inserir: ");
	     int x = scanner.nextInt();
	     lista.insert(x);

	     System.out.println("Lista após inserir " + x + ":");
	     lista.print();

	     scanner.close();
	 }
	}
