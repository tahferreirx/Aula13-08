package Atividades;

import java.util.Scanner;

public class Atividade2Objeto {
	public static void main(String[] args) {
		
		Atividade2 carro1 = new Atividade2();
		Atividade2 carro2 = new Atividade2();
		Atividade2 carro3 = new Atividade2();
		Atividade2 carro4 = new Atividade2();
		
		Scanner ler = new Scanner(System.in);
		
		//OBJETO 1
		System.out.println("Digite uma marca de carro: ");
		carro1.setMarca(ler.next());
		
		System.out.println("Digite um modelo de carro: ");
		carro1.setModelo(ler.next());
		
		System.out.println("Digite uma cor de carro: ");
		carro1.setCor(ler.next());
		
		System.out.println("Digite um ano: ");
		carro1.setAno(ler.nextInt());
		
		//OBJETO 2
		System.out.println("Digite uma marca de carro: ");
		carro2.setMarca(ler.next());
		
		System.out.println("Digite um modelo de carro: ");
		carro2.setModelo(ler.next());
		
		System.out.println("Digite uma cor de carro: ");
		carro2.setCor(ler.next());
		
		System.out.println("Digite um ano: ");
		carro2.setAno(ler.nextInt());
		
		//OBJETO 3
		System.out.println("Digite uma marca de carro: ");
		carro3.setMarca(ler.next());
		
		System.out.println("Digite um modelo de carro: ");
		carro3.setModelo(ler.next());
		
		System.out.println("Digite uma cor de carro: ");
		carro3.setCor(ler.next());
		
		System.out.println("Digite um ano: ");
		carro3.setAno(ler.nextInt());
		
		//OBJETO 4
		System.out.println("Digite uma marca de carro: ");
		carro4.setMarca(ler.next());
		
		System.out.println("Digite um modelo de carro: ");
		carro4.setModelo(ler.next());
		
		System.out.println("Digite uma cor de carro: ");
		carro4.setCor(ler.next());
		
		System.out.println("Digite um ano: ");
		carro4.setAno(ler.nextInt());
		
		ler.close();
		
		//MOSTRA AS INFORMAÇÕES DO OBJETO 1
		System.out.println(carro1.getMarca());
		System.out.println(carro1.getModelo());
		System.out.println(carro1.getCor());
		System.out.println(carro1.getAno());
		
		//MOSTRA AS INFORMAÇÕES DO OBJETO 2
		System.out.println(carro2.getMarca());
		System.out.println(carro2.getModelo());
		System.out.println(carro2.getCor());
		System.out.println(carro2.getAno());
		
		//MOSTRA AS INFORMAÇÕES DO OBJETO 3
		System.out.println(carro3.getMarca());
		System.out.println(carro3.getModelo());
		System.out.println(carro3.getCor());
		System.out.println(carro3.getAno());
		
		//MOSTRA AS INFORMAÇÕES DO OBJETO 4
		System.out.println(carro4.getMarca());
		System.out.println(carro4.getModelo());
		System.out.println(carro4.getCor());
		System.out.println(carro4.getAno());
		
	}

}
