/*
 * Validacao - utilitário estático para validações simples
 * - Método `validarTextoMinimo` verifica se um texto não é nulo e possui tamanho mínimo
 * - Classe final, sem instância, apenas métodos utilitários estáticos
 */
public final class Validacao {
    private Validacao() { }

    // Verifica se texto não é nulo e tem pelo menos 'min' caracteres após trim
    public static boolean validarTextoMinimo(String texto, int min) {
        if (texto == null) return false;
        String t = texto.trim();
        return t.length() >= min;
    }
}
