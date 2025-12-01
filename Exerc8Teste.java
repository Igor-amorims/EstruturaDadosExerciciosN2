package ListaaFilasPilhasDeques;

public class Exerc8Teste {

	public static void main(String[] args) {

		        Exerc8 lista = new Exerc8();
		        lista.add(5);
		        lista.add(2);
		        lista.add(9);
		        lista.add(1);
		        lista.add(7);

		        System.out.println("Antes: " + lista); // [5, 2, 9, 1, 7]
		        lista.transferirMaior();
		        System.out.println("Depois: " + lista); // [9, 5, 2, 1, 7]

		        Exerc8 lista2 = new Exerc8();
		        lista2.add(10);
		        lista2.add(3);
		        lista2.transferirMaior();

		        new Exerc8().transferirMaior();

		        Exerc8 lista3 = new Exerc8();
		        lista3.add(42);
		        lista3.transferirMaior();
		    }
		
	}

