package DesafiosVetor;

import java.util.Scanner;

public class Soma {
	
	public static void main(String[] args) {

		int vet[] = new int[5];
		int soma = 0;

		Scanner ippo = new Scanner(System.in);

		for (int i = 0; i < 5; i++) {
			System.out.println("Informe um valor:");
			vet[i] = ippo.nextInt();
		}
		for (int i = 0; i < 5; i++) {
			System.out.println(vet[i]);
			
			soma = vet[0] + vet[1] + vet[2] + vet[3] + vet[4];
			ippo.close();
		}
		if (soma > 30) { 
			System.out.println("Soma maior que 30:");
			System.out.println("Soma dos valores inseridos: " +soma);
		}
		else { System.out.println("Soma menor que 30, portanto, não será apresentada.");
		
		}
		


	}

}
