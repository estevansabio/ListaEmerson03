package pctEx01;

import java.util.Scanner;

public class Ex01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      
		Scanner receba = new Scanner(System.in);
		char option;
		double preço= 0;
		int quantidade;
		
		System.out.println("MENU CAFETEIRA");
		System.out.println("a- Café (R$4)");
		System.out.println("b- Suco (R$6)");
		System.out.println("c- Sanduíche (R$10)");
		System.out.println("ESCOLHA A OPÇÃO");
		option = receba.next().charAt(0);
		System.out.println("Quantos você vai querer?");
		quantidade = receba.nextInt();
		
		switch(option) {
		case 'a':
			preço= 4* quantidade;
			break;
		case 'b':
			preço= 6* quantidade;
			break;
		case 'c':
			preço= 10* quantidade;
			break;
		default:
			System.out.println("Opção negada");
		}
		System.out.println("TOTAL DA COMPRA É DE " +preço);
		receba.nextLine();
		receba.close();
		
	}

}
