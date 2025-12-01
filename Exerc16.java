package ListaaFilasPilhasDeques;

import java.util.*;

public class Exerc16 {

	public static void main(String[] args) {

		        Stack<Integer> pilhaA = new Stack<>();
		        Stack<Integer> pilhaB = new Stack<>();

		        pilhaA.push(5);
		        pilhaA.push(3);
		        pilhaA.push(1);

		        pilhaB.push(6);
		        pilhaB.push(4);
		        pilhaB.push(2);

		        List<Integer> listaA = new ArrayList<>();
		        while (!pilhaA.isEmpty()) {
		            listaA.add(pilhaA.pop());
		        }

		        List<Integer> listaB = new ArrayList<>();
		        while (!pilhaB.isEmpty()) {
		            listaB.add(pilhaB.pop());
		        }

		        List<Integer> fundida = merge(listaA, listaB);

		        Stack<Integer> pilhaResultado = new Stack<>();
		        for (int valor : fundida) {
		            pilhaResultado.push(valor);
		        }

		        System.out.println("Pilha final (desempilhando -> ordem decrescente):");
		        while (!pilhaResultado.isEmpty()) {
		            System.out.println(pilhaResultado.pop());
		        }
		    }

		    private static List<Integer> merge(List<Integer> a, List<Integer> b) {
		        List<Integer> resultado = new ArrayList<>();
		        int i = 0, j = 0;

		        while (i < a.size() && j < b.size()) {
		            if (a.get(i) <= b.get(j)) {
		                resultado.add(a.get(i++));
		            } else {
		                resultado.add(b.get(j++));
		            }
		        }

		        while (i < a.size()) resultado.add(a.get(i++));
		        while (j < b.size()) resultado.add(b.get(j++));

		        return resultado;
		        
	}

}
