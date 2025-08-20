package Atividades;

import java.util.Scanner;

public class Atividade3Objeto {
	public static void main(String[] args) {
		
		Atividade3 aviao1 = new Atividade3();
		Atividade3 aviao2 = new Atividade3();
		Atividade3 aviao3 = new Atividade3();
		Atividade3 aviao4 = new Atividade3();
		
		Scanner ler = new Scanner(System.in);
		
		//OBJETO 1
		System.out.println("Digite uma companhia de aviação: ");
		aviao1.setCompanhia(ler.next());
		
		System.out.println("Digite um modelo de um avisão: ");
		aviao1.setModelo(ler.next());
		
		System.out.println("Digite uma cor de um avisão: ");
		aviao1.setCor(ler.next());
		
		System.out.println("Digite uma potência de um avião: ");
		aviao1.setPotência(ler.next());
		
		//OBJETO 2
		System.out.println("Digite uma companhia de aviação: ");
		aviao2.setCompanhia(ler.next());
		
		System.out.println("Digite um modelo de um avisão: ");
		aviao2.setModelo(ler.next());
		
		System.out.println("Digite uma cor de um avisão: ");
		aviao2.setCor(ler.next());
		
		System.out.println("Digite uma potência de um avião: ");
		aviao2.setPotência(ler.next());
		
		//OBJETO 3
		System.out.println("Digite uma companhia de aviação: ");
		aviao3.setCompanhia(ler.next());
		
		System.out.println("Digite um modelo de um avisão: ");
		aviao3.setModelo(ler.next());
		
		System.out.println("Digite uma cor de um avisão: ");
		aviao3.setCor(ler.next());
		
		System.out.println("Digite uma potência de um avião: ");
		aviao3.setPotência(ler.next());
		
		//OBJETO 4
		System.out.println("Digite uma companhia de aviação: ");
		aviao4.setCompanhia(ler.next());
		
		System.out.println("Digite um modelo de um avisão: ");
		aviao4.setModelo(ler.next());
		
		System.out.println("Digite uma cor de um avisão: ");
		aviao4.setCor(ler.next());
		
		System.out.println("Digite uma potência de um avião: ");
		aviao4.setPotência(ler.next());
		
		ler.close();
		
		//MOSTRA AS INFORMAÇÕES DO OBJETO 1
		System.out.println(aviao1.getCompanhia());
		System.out.println(aviao1.getModelo());
		System.out.println(aviao1.getCor());
		System.out.println(aviao1.getPotência());
		
		//MOSTRA AS INFORMAÇÕES DO OBJETO 2
		System.out.println(aviao2.getCompanhia());
		System.out.println(aviao2.getModelo());
		System.out.println(aviao2.getCor());
		System.out.println(aviao2.getPotência());
		
		//MOSTRA AS INFORMAÇÕES DO OBJETO 3
		System.out.println(aviao3.getCompanhia());
		System.out.println(aviao3.getModelo());
		System.out.println(aviao3.getCor());
		System.out.println(aviao3.getPotência());
		
		//MOSTRA AS INFORMAÇÕES DO OBJETO 4
		System.out.println(aviao4.getCompanhia());
		System.out.println(aviao4.getModelo());
		System.out.println(aviao4.getCor());
		System.out.println(aviao4.getPotência());
	}

}
