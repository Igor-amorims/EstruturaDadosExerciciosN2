package ListaaFilasPilhasDeques;

import java.util.Scanner;

public class Exerc9 {
	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);

	        Exerc8 lista = new Exerc8();

	        lista.add(5);
	        lista.add(8);
	        lista.add(20);
	        lista.add(30);

	        System.out.println("Lista inicial: " + lista);

	        System.out.println("Digite 5 números inteiros:");
	        for (int i = 0; i < 5; i++) {
	            int valor = scanner.nextInt();

	            int pos = 0;
	            while (pos < lista.size() && lista.get(pos) < valor) {
	                pos++;
	            }

	            lista.insert(valor, pos);

	            System.out.println("Após inserir " + valor + ": " + lista);
	        }

	        scanner.close();
	    }
	}

