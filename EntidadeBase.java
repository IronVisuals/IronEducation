// EntidadeBase: demonstração de classe abstrata, encapsulamento e validação básica
// - Classe abstrata (abstract)
// - Contém a propriedade 'codigo' (encapsulada como protected) e validação no setter
// - Declara método abstrato 'imprimir' que deve ser sobrescrito (override) nas subclasses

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
