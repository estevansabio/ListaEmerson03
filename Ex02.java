package pctEx02;

import java.util.Scanner;

public class Ex02{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      
		Scanner receba = new Scanner(System.in);
		int option;
		double preço= 0;
		int quantidade;
		
		System.out.println("MENU LANCHONETE");
		System.out.println("1- Hamburguer (R$15)");
		System.out.println("2- Pizza (R$20)");
		System.out.println("3- Refrigerante (R$5)");
		System.out.println("ESCOLHA A OPÇÃO (3 ou mais unidades ganha desconto de 10% !!!!)");
		option = receba.nextInt();
		System.out.println("Quantos você vai querer?");
		quantidade = receba.nextInt();
		if(quantidade>=3) {
		switch(option) {
		case 1:
			preço= 15* quantidade * 0.9;
			break;
		case 2:
			preço= 20* quantidade * 0.9;
			break;
		case 3:
			preço= 5* quantidade * 0.9;
			break;
		default:
			System.out.println("Opção negada");
		}
		System.out.println("TOTAL DA COMPRA É DE " +preço);
		receba.close();
		
		}else {
			switch(option) {
		case 1:
			preço= 15* quantidade;
			break;
		case 2:
			preço= 20* quantidade;
			break;
		case 3:
			preço= 5* quantidade;
			break;
		default:
			System.out.println("Opção negada");
		}	
	System.out.println("TOTAL DA COMPRA É DE " +preço);
	receba.nextLine();
	receba.close();
	
		}
	}
	}
		