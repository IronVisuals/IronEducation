import java.util.List;
import java.util.Scanner;

public class CursosMenu {
	private Scanner teclado;
	private CursosBanco banco;

	public CursosMenu(){
		this.teclado = Entrada.TECLADO;
		this.banco = new CursosBanco();
		this.exibir();
	}

	private void exibir(){
		int opcao = 0;
		do{
			System.out.println("\nCADASTRO DE CURSOS ::");
			System.out.println("21. Cadastrar");
			System.out.println("22. Remover");
			System.out.println("23. Alterar");
			System.out.println("24. Pesquisar");
			System.out.println("25. Listar Todos");
			System.out.println("26. Exibir Quantidade");
			System.out.println("29. Sair");
			opcao = lerInt("Digite a opcao: ");
			switch(opcao){
				case 21: cadastrar(); break;
				case 22: remover(); break;
				case 23: alterar(); break;
				case 24: pesquisar(); break;
				case 25: listarTodos(); break;
				case 26: exibirQuantidade(); break;
			}
		} while(opcao != 29);
	}

	private void cadastrar(){
		// Cria um curso sem solicitar código (o banco gera automaticamente)
		Cursos c = new Cursos();
		System.out.println("(O código será gerado automaticamente)");
		System.out.print("Nome: ");
		c.setNome(teclado.nextLine());
		System.out.print("Sigla: ");
		c.setSigla(teclado.nextLine());
		System.out.print("Observações: ");
		c.setObservacoes(teclado.nextLine());
		if (banco.adicionar(c)) System.out.println("Curso cadastrado com sucesso! Código gerado: " + c.getCodigo());
	}

	private void remover(){
		int codigo = lerInt("Código do curso a remover: ");
		if (banco.remover(codigo)) System.out.println("Curso removido com sucesso!");
		else System.out.println("Curso não encontrado.");
	}

	private void alterar(){
		int codigo = lerInt("Código do curso a alterar: ");
		Cursos c = banco.buscarPorCodigo(codigo);
		if (c == null){ System.out.println("Curso não encontrado."); return; }
		System.out.print("Novo nome (atual: " + c.getNome() + "): ");
		c.setNome(teclado.nextLine());
		System.out.print("Nova sigla (atual: " + c.getSigla() + "): ");
		c.setSigla(teclado.nextLine());
		System.out.print("Novas observações: ");
		c.setObservacoes(teclado.nextLine());
		if (banco.alterar(c)) System.out.println("Curso alterado com sucesso!");
	}

	private void pesquisar(){
		int codigo = lerInt("Código do curso: ");
		Cursos c = banco.buscarPorCodigo(codigo);
		if (c != null) c.imprimir(); else System.out.println("Curso não encontrado.");
	}

	private void listarTodos(){
		List<Cursos> lista = banco.listar();
		if (lista.isEmpty()){ System.out.println("Nenhum curso cadastrado."); return; }
		for (Cursos c : lista) c.imprimir();
	}

	private void exibirQuantidade(){
		System.out.println("Quantidade de cursos: " + banco.getQuantidade());
	}

	private int lerInt(String prompt){
		while(true){
			System.out.print(prompt);
			String linha = teclado.nextLine();
			try{ return Integer.parseInt(linha.trim()); } catch(NumberFormatException e){ System.out.println("Entrada inválida. Digite um número inteiro."); }
		}
	}
}
