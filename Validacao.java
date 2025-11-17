// Classe de utilitários estática para validações comuns
// - Demonstra uso de classe final com métodos estáticos

public final class Validacao {
    private Validacao() { }

    // Valida se o texto não é nulo e tem pelo menos 'min' caracteres (após trim)
    public static boolean validarTextoMinimo(String texto, int min) {
        if (texto == null) return false;
        String t = texto.trim();
        return t.length() >= min;
    }
}
