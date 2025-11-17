import java.util.Scanner;

// Scanner compartilhado para evitar múltiplas instâncias sobre System.in
public final class Entrada {
    public static final Scanner TECLADO = new Scanner(System.in);
    private Entrada() {}
}
