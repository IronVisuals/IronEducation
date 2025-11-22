import java.util.List;
import java.util.Scanner;

public class DisciplinasMenu {
	private Scanner teclado;
	private DisciplinasBanco banco;

	public DisciplinasMenu(){
		this.teclado = Entrada.TECLADO;
		this.banco = new DisciplinasBanco();
		this.exibir();
	}

	private void exibir(){
		int opcao = 0;
		do{
			System.out.println("\nCADASTRO DE DISCIPLINAS ::");
			System.out.println("31. Cadastrar");
			System.out.println("32. Remover");
			System.out.println("33. Alterar");
			System.out.println("34. Pesquisar");
			System.out.println("35. Listar Todos");
			System.out.println("36. Exibir Quantidade");
			System.out.println("39. Sair");
			opcao = lerInt("Digite a opcao: ");
			switch(opcao){
				case 31: cadastrar(); break;
				case 32: remover(); break;
				case 33: alterar(); break;
				case 34: pesquisar(); break;
				case 35: listarTodos(); break;
				case 36: exibirQuantidade(); break;
			}
		} while(opcao != 39);
	}

	private void cadastrar(){
		Disciplinas d = new Disciplinas();
		System.out.println("(O código será gerado automaticamente)");
		System.out.print("Nome: ");
		d.setNome(teclado.nextLine());
		System.out.print("Sigla: ");
		d.setSigla(teclado.nextLine());
		System.out.print("Observações: ");
		d.setObservacoes(teclado.nextLine());
		if (banco.adicionar(d)) System.out.println("Disciplina cadastrada com sucesso! Código gerado: " + d.getCodigo());
	}

	private void remover(){
		int codigo = lerInt("Código da disciplina a remover: ");
		if (banco.remover(codigo)) System.out.println("Disciplina removida com sucesso!");
		else System.out.println("Disciplina não encontrada.");
	}

	private void alterar(){
		int codigo = lerInt("Código da disciplina a alterar: ");
		Disciplinas d = banco.buscarPorCodigo(codigo);
		if (d == null){ System.out.println("Disciplina não encontrada."); return; }
		System.out.print("Novo nome (atual: " + d.getNome() + "): ");
		d.setNome(teclado.nextLine());
		System.out.print("Nova sigla (atual: " + d.getSigla() + "): ");
		d.setSigla(teclado.nextLine());
		System.out.print("Novas observações: ");
		d.setObservacoes(teclado.nextLine());
		if (banco.alterar(d)) System.out.println("Disciplina alterada com sucesso!");
	}

	private void pesquisar(){
		int codigo = lerInt("Código da disciplina: ");
		Disciplinas d = banco.buscarPorCodigo(codigo);
		if (d != null) d.imprimir(); else System.out.println("Disciplina não encontrada.");
	}

	private void listarTodos(){
		List<Disciplinas> lista = banco.listar();
		if (lista.isEmpty()){ System.out.println("Nenhuma disciplina cadastrada."); return; }
		for (Disciplinas d : lista) d.imprimir();
	}

	private void exibirQuantidade(){
		System.out.println("Quantidade de disciplinas: " + banco.getQuantidade());
	}

	private int lerInt(String prompt){
		while(true){
			System.out.print(prompt);
			String linha = teclado.nextLine();
			try{ return Integer.parseInt(linha.trim()); } catch(NumberFormatException e){ System.out.println("Entrada inválida. Digite um número inteiro."); }
		}
	}
}
