package ListaaFilasPilhasDeques;

import java.util.Scanner;
import java.util.Stack;

public class Exwec15 {

	public static void main(String[] args) {

		        Scanner scanner = new Scanner(System.in);
		        Stack<Integer> P = new Stack<>();
		        Stack<Integer> N = new Stack<>();

		        System.out.println("Digite números inteiros (digite um valor não numérico para encerrar):");

		        while (scanner.hasNextInt()) {
		            int numero = scanner.nextInt();

		            if (numero > 0) {
		                P.push(numero);
		            } else if (numero < 0) {
		                N.push(numero);
		            } else {
		                if (!P.isEmpty()) {
		                    P.pop();
		                }
		                if (!N.isEmpty()) {
		                    N.pop();
		                }
		            }
		        }

		        System.out.println("\nConteúdo final da pilha P (positivos):");
		        while (!P.isEmpty()) {
		            System.out.println(P.pop());
		        }

		        System.out.println("\nConteúdo final da pilha N (negativos):");
		        while (!N.isEmpty()) {
		            System.out.println(N.pop());
		        }
		    }
		}
