import java.util.Scanner;


public class IronEducationMenu {

    Scanner teclado = new Scanner(System.in);

    public void exibir() {
        int opcao = 0;

    do {    
        System.out.println("");
        System.out.println(":: IronEducation System ::");
        System.out.println("1. Cursos");
        System.out.println("2. Disciplinas");
        System.out.println("3. Periodos");
        System.out.println("9. Sair");
        System.out.println("Digite a opção: ");
        opcao = teclado.nextInt();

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
        }

    } while (opcao != 9);
    
}

}
