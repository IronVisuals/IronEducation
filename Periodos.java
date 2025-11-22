// ATRIBUTOS: ID (codigo), NOME, SIGLA

/*
 * Periodos - entidade que representa um período acadêmico
 * - Estende EntidadeBase para reutilizar o campo 'codigo'
 * - Possui 'nome' e 'sigla' com validações simples
 * - Implementa imprimir() para exibir seus campos (polimorfismo)
 */
public class Periodos extends EntidadeBase {
    //  ATRIBUTOS específicos de Periodos
    private String nome;
    private String sigla;

    // Construtores (sobrecarga de construtores para demonstrar sobrecarga)
    public Periodos() { }

    public Periodos(int codigo) {
        this.setCodigo(codigo);
    }

    public Periodos(int codigo, String nome, String sigla) {
        this.setCodigo(codigo);
        this.setNome(nome);
        this.setSigla(sigla);
    }

    // Nome e Sigla com validação usando utilitário estático Validacao
    // Define o nome do período (mínimo 3 caracteres)
    public void setNome(String nome) {
        if (!Validacao.validarTextoMinimo(nome, 3)) {
            System.out.println("Nome deve ter pelo menos 3 caracteres.");
            return;
        }
        this.nome = nome.trim();
    }

    public String getNome() {
        return this.nome;
    }

    // Define a sigla do período (mínimo 3 caracteres)
    public void setSigla(String sigla) {
        if (!Validacao.validarTextoMinimo(sigla, 3)) {
            System.out.println("Sigla deve ter pelo menos 3 caracteres.");
            return;
        }
        this.sigla = sigla.trim();
    }

    public String getSigla() {
        return this.sigla;
    }

    // Implementação do método abstrato da superclasse: demonstra sobrescrita (override)
    @Override
    public void imprimir() {
        System.out.println("Código: " + getCodigo() + " | Nome: " + getNome() + " | Sigla: " + getSigla());
    }

    // Sobrecarga do método imprimir para demonstrar sobrecarga
    public void imprimir(boolean detalhado) {
        if (detalhado) {
            System.out.println("--- Detalhes do Período ---");
            System.out.println("Código: " + getCodigo());
            System.out.println("Nome: " + getNome());
            System.out.println("Sigla: " + getSigla());
            System.out.println("---------------------------");
        } else {
            imprimir();
        }
    }
}