import java.util.List;
import java.util.Scanner;

public class ProfessoresMenu {

    private final ProfessoresBanco banco = new ProfessoresBanco();
    private final Scanner teclado = Entrada.TECLADO;

    // Construtor: inicia a exibição do menu ao criar a instância (consistente com outros menus)
    public ProfessoresMenu() {
        this.exibirMenu();
    }

    public void exibirMenu() {
        int opcao = 0;

        do { 

            System.out.println("\n=== MENU PROFESSORES ===");
            System.out.println("41 - Cadastrar");
            System.out.println("42 - Remover");
            System.out.println("43 - Alterar");
            System.out.println("44 - Pesquisar por Código");
            System.out.println("45 - Listar Todos");
            System.out.println("46 - Exibir Quantidade");
            System.out.println("0  - Voltar ao menu principal");
            System.out.print("Opção: ");

            try {
                opcao = Integer.parseInt(teclado.nextLine());
            } catch (NumberFormatException e) {
                opcao = -1;
            }
            
            switch (opcao) {
                case 41:
                    cadastrar();
                    break;
            
                case 42:
                    remover();
                    break;
                
                case 43:
                    alterar();
                    break;
                
                case 44:
                    pesquisarPorCodigo();
                    break;
                case 45:
                    listarTodos();
                    break;
                case 46:
                    exibirQuantidade();
                    break;
                case 0:
                    System.out.println("Retornando ao menu principal...");
                    break;
                default:
                    System.out.println("Opção inválida.");
                }
            } while (opcao != 0);
        }

        private void cadastrar() {
            System.out.println("\n=== Cadastro de Professor ===");
            Professores p = new Professores();

            System.out.println("(O código será gerado automaticamente)");

            System.out.print("Nome: ");
            p.setNome(teclado.nextLine());

            System.out.print("E-mail: ");
            p.setEmail(teclado.nextLine());

            System.out.print("Titulação (ex.: Graduado, Mestre, Doutor): ");
            p.setTitulacao(teclado.nextLine());

            if (banco.adicionar(p)) {
                System.out.println("Professor cadastrado com sucesso! Código gerado: " + p.getCodigo());
            } else {
                System.out.println("Falha ao cadastrar professor.");
            }
        }

        private void remover() {
            System.out.println("\n=== Remover Professor ===");
            System.out.print("Informe o código do professor: ");
            int codigo = Integer.parseInt(teclado.nextLine());

            if (banco.remover(codigo)) {
                System.out.println("Professor removido com sucesso.");
            } else {
                System.out.println("Professor não encontrado.");
            }
        }

        private void alterar() {
            System.out.println("\n=== Alterar Professor ===");
            System.out.print("Informe o código do professor: ");
            int codigo = Integer.parseInt(teclado.nextLine());

            Professores existente = banco.buscarPorCodigo(codigo);
            if (existente == null) {
                System.out.println("Professor não encontrado.");
                return;
            }

            System.out.println("Deixe em branco para manter o valor atual.");

            System.out.println("Nome atual: " + existente.getNome());
            System.out.print("Novo nome: ");
            String novoNome = teclado.nextLine();
            if (!novoNome.trim().isEmpty()) {
                existente.setNome(novoNome);
            }

            System.out.println("E-mail atual: " + existente.getEmail());
            System.out.print("Novo e-mail: ");
            String novoEmail = teclado.nextLine();
            if (!novoEmail.trim().isEmpty()) {
                existente.setEmail(novoEmail);
            }

            System.out.println("Titulação atual: " + existente.getTitulacao());
            System.out.print("Nova titulação: ");
            String novaTitulacao = teclado.nextLine();
            if (!novaTitulacao.trim().isEmpty()) {
                existente.setTitulacao(novaTitulacao);
            }

            if (banco.alterar(existente)) {
                System.out.println("Professor alterado com sucesso.");
            } else {
                System.out.println("Falha ao alterar professor.");
            }
        }

        private void pesquisarPorCodigo() {
            System.out.println("\n=== Pesquisar Professor por Código ===");
            System.out.print("Informe o código: ");
            int codigo = Integer.parseInt(teclado.nextLine());

            Professores p = banco.buscarPorCodigo(codigo);
            if (p == null) {
                System.out.println("Professor não encontrado.");
            } else {
                p.imprimir();
            }
        }

        private void listarTodos() {
            System.out.println("\n=== Lista de Professores ===");
            List<Professores> lista = banco.listar();

            if (lista.isEmpty()) {
                System.out.println("Nenhum professor cadastrado.");
                return;
            }

            for (Professores p : lista) {
                p.imprimir();
            }
        }

        private void exibirQuantidade() {
            System.out.println("\nQuantidade de professores cadastrados: " + banco.getQuantidade());
        }
    }

