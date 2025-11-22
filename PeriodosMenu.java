// CRUD : Create, Research, Update, Delete

import java.util.List;
import java.util.Scanner;

public class PeriodosMenu {
    private Scanner teclado;
    private PeriodosBanco banco;

    // METODO CONSTRUTOR
    public PeriodosMenu() {
        this.teclado = Entrada.TECLADO;
        this.banco = new PeriodosBanco();
        this.exibir();
    }

    private void exibir() {
        int opcao = 0;

        do {
            System.out.println("\nCADASTRO DE PERIODOS ::");
            System.out.println("11. Cadastrar");
            System.out.println("12. Remover");
            System.out.println("13. Alterar");
            System.out.println("14. Pesquisar");
            System.out.println("15. Listar Todos");
            System.out.println("16. Exibir Quantidade");
            System.out.println("19. Sair");
            // Ler opção com validação
            opcao = lerInt("Digite a opcao: ");

            switch (opcao) {
                case 11: cadastrar(); break;
                case 12: remover(); break;
                case 13: alterar(); break;
                case 14: pesquisar(); break;
                case 15: listarTodos(); break;
                case 16: exibirQuantidade(); break;
            }
        } while (opcao != 19);
    }

    private void cadastrar() {
        // Cria um novo período; o código será atribuído automaticamente pelo banco
        Periodos p = new Periodos();

        System.out.println("\nNovo Período:");
        System.out.println("(O código será gerado automaticamente)");

        System.out.print("Nome: ");
        p.setNome(teclado.nextLine());

        System.out.print("Sigla: ");
        p.setSigla(teclado.nextLine());

        // Tenta adicionar no banco; se bem sucedido, mostra o código gerado
        if (banco.adicionar(p)) {
            System.out.println("Período cadastrado com sucesso! Código gerado: " + p.getCodigo());
        }
    }

    private void remover() {
        System.out.print("\nDigite o código do período a remover: ");
        int codigo = lerInt("Código: ");

        if (banco.remover(codigo)) {
            System.out.println("Período removido com sucesso!");
        } else {
            System.out.println("Período não encontrado.");
        }
    }

    private void alterar() {
        System.out.print("\nDigite o código do período a alterar: ");
        int codigo = lerInt("Código: ");

        Periodos p = banco.buscarPorCodigo(codigo);
        if (p == null) {
            System.out.println("Período não encontrado.");
            return;
        }

        System.out.print("Novo nome (atual: " + p.getNome() + "): ");
        p.setNome(teclado.nextLine());

        System.out.print("Nova sigla (atual: " + p.getSigla() + "): ");
        p.setSigla(teclado.nextLine());

        if (banco.alterar(p)) {
            System.out.println("Período alterado com sucesso!");
        }
    }

    private void pesquisar() {
        System.out.print("\nDigite o código do período: ");
        int codigo = lerInt("Código: ");

        Periodos p = banco.buscarPorCodigo(codigo);
        if (p != null) {
            System.out.println("\nPeríodo encontrado:");
            System.out.println("Código: " + p.getCodigo());
            System.out.println("Nome: " + p.getNome());
            System.out.println("Sigla: " + p.getSigla());
        } else {
            System.out.println("Período não encontrado.");
        }
    }

    // Leitura segura de inteiros a partir do teclado: repete até o usuário digitar um inteiro válido
    private int lerInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String linha = teclado.nextLine();
            try {
                return Integer.parseInt(linha.trim());
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Digite um número inteiro.");
            }
        }
    }

    private void listarTodos() {
        List<Periodos> lista = banco.listar();
        if (lista.isEmpty()) {
            System.out.println("\nNenhum período cadastrado.");
            return;
        }

        System.out.println("\nLista de Períodos:");
        // Demonstração de polimorfismo: chamamos o método imprimir() definido na superclasse
        // e sobrescrito (override) em Periodos. Se tivermos outras entidades, elas podem
        // implementar seu próprio imprimir().
        for (Periodos p : lista) {
            p.imprimir();
        }
    }

    private void exibirQuantidade() {
        System.out.println("\nQuantidade de períodos cadastrados: " + banco.getQuantidade());
    }
}
