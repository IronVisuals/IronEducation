/*
 * Disciplinas - representa uma disciplina do curso
 * - Estende EntidadeBase para herdar o campo 'codigo'
 * - Define nome, sigla e observações, com validações simples
 */
public class Disciplinas extends EntidadeBase {
    private String nome;
    private String sigla;
    private String observacoes;

    public Disciplinas() { }

    // Construtor com parâmetros (sobrecarga)
    public Disciplinas(int codigo, String nome, String sigla) {
        setCodigo(codigo);
        if (Validacao.validarTextoMinimo(nome,3)) this.nome = nome.trim();
        if (Validacao.validarTextoMinimo(sigla,2)) this.sigla = sigla.trim();
    }

    // Define o nome (mínimo 3 caracteres)
    public void setNome(String nome){
        if (!Validacao.validarTextoMinimo(nome,3)){
            System.out.println("Nome inválido (mínimo 3 caracteres)");
            return;
        }
        this.nome = nome.trim();
    }
    public String getNome(){return this.nome;}

    // Define a sigla (mínimo 2 caracteres)
    public void setSigla(String sigla) {
        if (!Validacao.validarTextoMinimo(sigla, 2)){
            System.out.println("Sigla inválida (mínimo 2 caracteres)");
            return;
        }
        this.sigla = sigla.trim();
    } 

    /*Definindo a carga horaria (exemplo de possivel ajuste)

    private int cargaHoraria;

    public int getcargaHoraria() {
        return cargaHoraria;
    }

    public void setCargaHoraria(int cargaHoraria) {
        if (cargaHoraria <= 0) {
            System.out.println("Carga Horária deve ser maior que 0");
            return;
        }
        this.cargaHoraria = cargaHoraria;
    }
     */

    public String getSigla() {return this.sigla;}

    public void setObservacoes(String observacoes) {this.observacoes = observacoes;}
    public String getObservacoes() {return this.observacoes;}

    @Override
    public void imprimir(){
        System.out.println("Código: " + getCodigo() + " | Nome: " + getNome() + " | Sigla: " + getSigla());
    }
}
