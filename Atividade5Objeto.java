package Atividades;

public class Atividade5Objeto {
	public static void main(String[] args) {
		
		Atividade5 pessoa1 = new Atividade5();
		Atividade5 pessoa2 = new Atividade5();
		
		//OBJETO 1
		pessoa1.setNome("Mariana Souza Lima");
		pessoa1.setId(128);
		pessoa1.setIdade(29);
		pessoa1.setTelefone("(11) 98345-6721");
		pessoa1.setEndereco("Rua das Palmeiras, 128 – Jardim Aurora – São Paulo/SP");
		pessoa1.setEstadoCivil("Solteira");
		pessoa1.setProfissao("Engenheira Civil");
		pessoa1.setCpf("321.654.978-00");
		pessoa1.setRg("28.456.789-5");
		
		//OBJETO 2
		pessoa2.setNome("Carlos Eduardo Nogueira");
		pessoa2.setId(548);
		pessoa2.setIdade(42);
		pessoa2.setTelefone("(41) 98456-2398");
		pessoa2.setEndereco("Av. Central, 905 – Centro – Curitiba/PR");
		pessoa2.setEstadoCivil("Casado");
		pessoa2.setProfissao("Analista de Sistemas");
		pessoa2.setCpf("654.321.987-77");
		pessoa2.setRg("12.987.654-3");
		
		System.out.println("Pessoa 1: ");
		
		//MOSTRA AS INFORMAÇÕES DO OBJETO 1
		System.out.println("Nome: " + pessoa1.getNome());
		System.out.println("Id: " + pessoa1.getId());
		System.out.println("Idade: " + pessoa1.getIdade() + " anos");
		System.out.println("Telefone: " + pessoa1.getTelefone());
		System.out.println("Endereço: " + pessoa1.getEndereco());
		System.out.println("Estado Civil: " + pessoa1.getEstadoCivil());
		System.out.println("Profissão: " + pessoa1.getProfissao());
		System.out.println("CPF: " + pessoa1.getCpf());
		System.out.println("RG: " + pessoa1.getRg());
		
		System.out.println(" ");
		System.out.println("Pessoa 2: ");
		
		//MOSTRA AS INFORMAÇÕES DO OBJETO 2
		System.out.println("Nome: " + pessoa2.getNome());
		System.out.println("Id: " + pessoa2.getId());
		System.out.println("Idade: " + pessoa2.getIdade() + " anos");
		System.out.println("Telefone: " + pessoa2.getTelefone());
		System.out.println("Endereço: " + pessoa2.getEndereco());
		System.out.println("Estado Civil: " + pessoa2.getEstadoCivil());
		System.out.println("Profissão: " + pessoa2.getProfissao());
		System.out.println("CPF: " + pessoa2.getCpf());
		System.out.println("RG: " + pessoa2.getRg());
	}

}
