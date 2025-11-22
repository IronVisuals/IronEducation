/*
 * EntidadeBase - classe abstrata base para entidades do sistema
 * - Fornece o campo 'codigo' e seus getters/setters básicos
 * - Declara o método abstrato 'imprimir' que as subclasses implementam
 * Essa classe demonstra herança e encapsulamento.
 */
public abstract class EntidadeBase {
    protected int codigo; // protegido para permitir acesso controlado por subclasses

    public void setCodigo(int codigo) {
        if (codigo <= 0) {
            System.out.println("Código inválido (deve ser > 0).");
            return;
        }
        this.codigo = codigo;
    }

    public int getCodigo() {
        return this.codigo;
    }

    // Método abstrato para demonstrar sobrescrita (override) e polimorfismo
    public abstract void imprimir();
}
