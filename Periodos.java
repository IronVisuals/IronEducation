// ATRIBUTOS: ID (codigo), NOME, SIGLA

public class Periodos {
    
    //  ATRIBUTOS
    private int codigo;
    private String nome;
    private String sigla;

    //  PROPRIEDADES 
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

    public void setNome(String nome) {
        if (nome == null) {
            System.out.println("Nome não pode ser nulo.");
            return;
        }
        String n = nome.trim();
        if (n.isEmpty() || n.length() < 3) {
            System.out.println("Nome deve ter pelo menos 3 caracteres.");
            return;
        }
        this.nome = n;
    }

    public String getNome() {
        return this.nome;
    }

    public void setSigla(String sigla) {
        if (sigla == null) {
            System.out.println("Sigla não pode ser nula.");
            return;
        }
        String s = sigla.trim();
        if (s.isEmpty() || s.length() < 3) {
            System.out.println("Sigla deve ter pelo menos 3 caracteres.");
            return;
        }
        this.sigla = s;
    }

    public String getSigla() {
        return this.sigla;
    }
}