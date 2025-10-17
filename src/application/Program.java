package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Numbers;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Quanto números você vai digitar? ");
		int n = sc.nextInt();
		Numbers [] vect = new Numbers[n];
		double sum = 0;
		for (int i =0; i<n; i++) {
			System.out.print("Digite um número: ");
			double num = sc.nextDouble();
			vect[i] = new Numbers(num);
			sum += vect[i].getNum();
		}
		
		System.out.print("\nVALORES = ");
		for (int i =0; i<n; i++) {
			System.out.printf(" %.1f", vect[i].getNum());
		}
		System.out.printf("\nSOMA = %.2f%n", sum);
			double media = sum/n;
			System.out.printf("MEDIA = %.2f%n", media);
		

		
		
		sc.close();
	}

}
