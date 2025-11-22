import java.util.Scanner;

/*
 * Entrada - fornece um Scanner único e compartilhado para ler do System.in
 * Isso evita problemas ao criar múltiplos Scanner(System.in) em diferentes classes
 */
public final class Entrada {
    public static final Scanner TECLADO = new Scanner(System.in);
    private Entrada() {}
}
