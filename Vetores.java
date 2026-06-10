package DesafiosVetor;

import java.util.Scanner;

public class Vetores {
	
	public static void main(String[] args) {

		int vetA[] = new int[5];
		int vetB[] = new int[5];
		int vetC[] = new int[10];

		Scanner ippo = new Scanner(System.in);

		for (int i = 0; i < 5; i++) {
			System.out.println("Informe um valor do vetor A:");
			vetA[i] = ippo.nextInt();
			vetC[i] += vetA[i];
		}
		for (int i = 0; i < 5; i++) {
			System.out.println(vetA[i]);
		}
		for (int i = 0; i < 5; i++) {
			System.out.println("Informe um valor do vetor B:");
			vetB[i] = ippo.nextInt();
			vetC[i+5] += vetB[i];
		}
		for (int i = 0; i < 5; i++) {
			System.out.println(vetB[i]);
		}
		System.out.println("Vetor C:");
		for (int i = 0; i < 10; i++) {
			System.out.println(vetC[i]);
		}


		ippo.close();

	}

}



