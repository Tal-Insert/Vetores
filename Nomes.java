package DesafiosVetor;

import java.util.Scanner;

public class Nomes {

	public static void main(String[] args) {

		String Vet[] = new String[5];

		Scanner ippo = new Scanner(System.in);

		for (int i = 0; i < 5; i++) {
			System.out.println("Informe o nome:");
			Vet[i] = ippo.next();

		}
		for (int i = 0; i < 5; i++) {
			System.out.println(Vet[i]);
		}
		ippo.close();
	}

}
