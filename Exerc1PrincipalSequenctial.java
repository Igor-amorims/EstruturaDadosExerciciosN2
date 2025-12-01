package ListaaFilasPilhasDeques;

import java.util.Scanner;

public class Exerc1PrincipalSequenctial {
	
	public static void main (String args[]) {
		
		 Scanner scanner = new Scanner(System.in);

	        Exerc1SequentialList lista = new Exerc1SequentialList(5);

	        lista.insertAtEnd(10);
	        lista.insertAtEnd(20);
	        lista.insertAtEnd(30);
	        lista.insertAtEnd(40);
	        lista.insertAtEnd(50);

	        System.out.println("b) Lista após inserções iniciais:");
	        lista.print();

	        lista.insertAtEnd(14);
	        System.out.println("c) Lista após inserir 14 no fim:");
	        lista.print();

	        System.out.print("d) Digite um número para inserir no início: ");
	        int numInicio = scanner.nextInt();
	        lista.insertAtBeginning(numInicio);
	        System.out.println("Lista após inserir " + numInicio + " no início:");
	        lista.print();

	        System.out.print("e) Digite um número para buscar: ");
	        int numBusca = scanner.nextInt();
	        int pos = lista.search(numBusca);
	        if (pos != -1) {
	            System.out.println("O número " + numBusca + " foi encontrado na posição " + pos + " (0-based).");
	        } else {
	            System.out.println("O número " + numBusca + " não está na lista.");
	        }

	        scanner.close();
	    }
	}