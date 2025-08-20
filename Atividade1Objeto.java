package Atividades;

import java.util.Scanner;

public class Atividade1Objeto {
	
	public static void main(String[] args) {
		
		Atividade1 pessoa1 = new Atividade1();
		Atividade1 pessoa2 = new Atividade1();
		
		//OBJETO 1
		
		Scanner ler = new Scanner(System.in);
				
		System.out.println("Digite um nome: ");
		pessoa1.setNome(ler.next());
				
		System.out.println("Digite uma idade: ");
		pessoa1.setIdade(ler.nextInt());
				
		System.out.println("Digite um endereço: ");
		pessoa1.setEndereco(ler.next());
				
		System.out.println("Digite uma profissão: ");
		pessoa1.setProfissao(ler.next());
				
		System.out.println("Digite um CPF: ");
		pessoa1.setCpf(ler.next());
		
		System.out.println("Digite um RG: ");
		pessoa1.setRg(ler.next());
		
		//OBJETO 2
		System.out.println("Digite um nome: ");
		pessoa2.setNome(ler.next());
				
		System.out.println("Digite uma idade: ");
		pessoa2.setIdade(ler.nextInt());
				
		System.out.println("Digite um endereço: ");
		pessoa2.setEndereco(ler.next());
				
		System.out.println("Digite uma profissão: ");
		pessoa2.setProfissao(ler.next());
		
		System.out.println("Digite um CPF: ");
		pessoa2.setCpf(ler.next());
		
		System.out.println("Digite um RG: ");
		pessoa2.setRg(ler.next());
				
		ler.close();
				
		System.out.println("Pessoa 1: ");
				
		//MOSTRA AS INFORMAÇÕES DO OBJETO 1
		System.out.println("Nome: " + pessoa1.getNome());
		System.out.println("Idade: " + pessoa1.getIdade() + " anos");
		System.out.println("Endereço: " + pessoa1.getEndereco());
		System.out.println("Profissão: " + pessoa1.getProfissao());
		System.out.println("CPF: " + pessoa1.getProfissao());
		System.out.println("RG: " + pessoa1.getProfissao());
				
		System.out.println(" ");
		System.out.println("Pessoa 2: ");
				
		//MOSTRA AS INFORMAÇÕES DO OBJETO 2
		System.out.println("Nome: " + pessoa2.getNome());
		System.out.println("Idade: " + pessoa2.getIdade() + " anos");
		System.out.println("Endereço: " + pessoa2.getEndereco());
		System.out.println("Profissão: " + pessoa2.getProfissao());
		System.out.println("CPF: " + pessoa2.getProfissao());
		System.out.println("RG: " + pessoa2.getProfissao());
		
	}

}
