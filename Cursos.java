// ATRIBUTOS: ID (CODIGO), NOME, SIGLA , OBSERVACOES

/*
 * Cursos - entidade que representa um curso
 * - Extende EntidadeBase para herdar o campo 'codigo'
 * - Contém nome, sigla e observações com validações simples
 */
public class Cursos extends EntidadeBase {
    private String nome;
    private String sigla;
    private String observacoes;

    public Cursos() { }

    public Cursos(int codigo, String nome, String sigla) {
        // Construtor com parâmetros (sobrecarga)
        this.setCodigo(codigo);
        this.setNome(nome);
        this.setSigla(sigla);
    }

    // Define o nome do curso (mínimo 3 caracteres)
    public void setNome(String nome){
        if (!Validacao.validarTextoMinimo(nome, 3)){
            System.out.println("Nome inválido (mínimo 3 caracteres)");
            return;
        }
        this.nome = nome.trim();
    }
    public String getNome(){return this.nome;}

    public void setSigla(String sigla) {
        if (!Validacao.validarTextoMinimo(sigla, 2)){
            System.out.println("Sigla inválida (mínimo 2 caracteres)");
            return;
        }
        this.sigla = sigla.trim();
    } 
    public String getSigla() {return this.sigla;}

    public void setObservacoes(String observacoes) {this.observacoes = observacoes;}
    public String getObservacoes() {return this.observacoes;}

    @Override
    public void imprimir(){
        System.out.println("Código: " + getCodigo() + " | Nome: " + getNome() + " | Sigla: " + getSigla());
    }
}