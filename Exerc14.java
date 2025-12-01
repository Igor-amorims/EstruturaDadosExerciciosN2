package ListaaFilasPilhasDeques;

import java.util.Scanner;
import java.util.Stack;

public class Exerc14 {

	public static void main(String[] args) {

		        Scanner scanner = new Scanner(System.in);
		        Stack<Integer> pilha = new Stack<>();

		        System.out.println("Digite 15 números inteiros:");

		        for (int i = 0; i < 15; i++) {
		            System.out.print("Número " + (i + 1) + ": ");
		            int numero = scanner.nextInt();

		            if (numero % 2 == 0) {
		                pilha.push(numero);
		                System.out.println("  -> " + numero + " é par. Inserido na pilha.");
		            } else {
		                if (!pilha.isEmpty()) {
		                    int removido = pilha.pop();
		                    System.out.println("  -> " + numero + " é ímpar. Removido " + removido + " da pilha.");
		                } else {
		                    System.out.println("  -> " + numero + " é ímpar, mas a pilha está vazia. Nada foi removido.");
		                }
		            }
		        }

		        System.out.println("\nEsvaziando a pilha (ordem de remoção - topo para base):");
		        while (!pilha.isEmpty()) {
		            System.out.println(pilha.pop());
		        }

		    }
		}
