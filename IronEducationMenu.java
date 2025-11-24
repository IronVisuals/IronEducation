import java.util.Scanner;


public class IronEducationMenu {

    Scanner teclado = Entrada.TECLADO;

    public void exibir() {
        int opcao = 0;

        do {
            System.out.println("");
            System.out.println(":: IronEducation System ::");
            System.out.println("1. Cursos");
            System.out.println("2. Disciplinas");
            System.out.println("3. Periodos");
            System.out.println("4. Professores");
            System.out.println("9. Sair");
            opcao = lerInt("Digite a opção: ");

            switch (opcao) {
                case 1:
                    new CursosMenu();
                    break;
                case 2:
                    new DisciplinasMenu();
                    break;
                case 3:
                    new PeriodosMenu();
                    break;

                case 4:
                    new ProfessoresMenu();
                    break;
            }

        } while (opcao != 9);

    }

    // Leitura segura de inteiros, compatível com os outros menus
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

}
