package ListaaFilasPilhasDeques;

import java.util.Scanner;

public class Exerc5TestaLista {
	
	    private static Exerc4Aluno inicio = null;

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.println("Digite os dados de 40 alunos (matrícula, nome, idade):");

	        for (int i = 0; i < 40; i++) {
	            System.out.printf("Aluno %d:\n", i + 1);
	            
	            System.out.print("Matrícula: ");
	            String matricula = sc.nextLine().trim();
	            while (matricula.isEmpty()) {
	                System.out.print("Matrícula não pode ser vazia. Digite novamente: ");
	                matricula = sc.nextLine().trim();
	            }

	            System.out.print("Nome: ");
	            String nome = sc.nextLine().trim();

	            System.out.print("Idade: ");
	            int idade;
	            while (true) {
	                try {
	                    idade = Integer.parseInt(sc.nextLine().trim());
	                    if (idade < 0 || idade > 150) {
	                        System.out.print("Idade inválida. Digite novamente: ");
	                        continue;
	                    }
	                    break;
	                } catch (NumberFormatException e) {
	                    System.out.print("Idade deve ser um número inteiro. Digite novamente: ");
	                }
	            }

	            // Verifica se já existe na lista
	            if (estaNaLista(matricula)) {
	                Exerc4Aluno removido = remover(matricula);
	                if (removido != null) {
	                    System.out.println("Aluno REMOVIDO: " + removido);
	                }
	            } else {
	                Exerc4Aluno novo = new Exerc4Aluno(matricula, nome, idade);
	                inserir(novo);
	                System.out.println("Aluno INSERIDO: " + novo);
	            }
	        }

	        sc.close();

	        // Exibe a lista final (opcional)
	        System.out.println("\n--- LISTA FINAL DE ALUNOS ---");
	        exibirLista();
	    }

	    private static boolean estaNaLista(String matricula) {
	        Exerc4Aluno atual = inicio;
	        while (atual != null) {
	            if (atual.getMatricula().equals(matricula)) {
	                return true;
	            }
	            atual = atual.getProximo();
	        }
	        return false;
	    }

	    private static void inserir(Exerc4Aluno novo) {
	        novo.setProximo(inicio);
	        inicio = novo;
	    }

	    private static Exerc4Aluno remover(String matricula) {
	        if (inicio == null) return null;

	        if (inicio.getMatricula().equals(matricula)) {
	            Exerc4Aluno removido = inicio;
	            inicio = inicio.getProximo();
	            removido.setProximo(null);
	            return removido;
	        }

	        Exerc4Aluno anterior = inicio;
	        while (anterior.getProximo() != null &&
	               !anterior.getProximo().getMatricula().equals(matricula)) {
	            anterior = anterior.getProximo();
	        }

	        if (anterior.getProximo() == null) {
	            return null; // Não deveria ocorrer, pois já verificamos com estaNaLista
	        }

	        Exerc4Aluno removido = anterior.getProximo();
	        anterior.setProximo(removido.getProximo());
	        removido.setProximo(null);
	        return removido;
	    }

	    private static void exibirLista() {
	        Exerc4Aluno atual = inicio;
	        if (atual == null) {
	            System.out.println("Lista vazia.");
	            return;
	        }
	        int i = 1;
	        while (atual != null) {
	            System.out.println(i + ": " + atual);
	            atual = atual.getProximo();
	            i++;
	        }
	    }
	}