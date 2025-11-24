/*
Possivel Alteração solicitada na prova:
Implemente um novo módulo para gerenciar Professores no sistema IronEducation, contendo:

Uma nova entidade Professores, que deve herdar de EntidadeBase;

Uma classe de “banco” ProfessoresBanco, com um CRUD completo (inserir, alterar, excluir, pesquisar por código, listar todos e obter quantidade);

Um menu interativo ProfessoresMenu com as opções de CRUD + contador de registros;

Integração do novo módulo no menu principal, permitindo acessar o menu de Professores.

Regras:

O código do professor deve ser gerado automaticamente pelo sistema (usuário não digita);

Não deve ser permitido cadastrar professor com nome menor que 3 caracteres ou e-mail vazio/nulo;

O método imprimir() deve exibir pelo menos: código, nome, e-mail e titulação.
 */


public class Professores extends EntidadeBase {

    private String nome;
    private String email;
    private String titulacao;

    public Professores() {
        //construtor padrão
    }

    public Professores(int codigo) {
        setCodigo(codigo);
    }

    public Professores(int codigo, String nome, String email, String titulacao) {
        setCodigo(codigo);
        setNome(nome);
        setEmail(email);
        setTitulacao(titulacao);
    }
    
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (!Validacao.validarTextoMinimo(nome, 3)) {
            System.out.println("Nome inválido! Deve ter pelo menos 3 caracteres!");
            return;
        }
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            System.out.println("Email não pode ser vazio");
            return;
        }

        this.email = email.trim();
    }

    public String getTitulacao() {
        return titulacao;
    }

    public void setTitulacao(String titulacao) {
        if(!Validacao.validarTextoMinimo(titulacao, 2)) {
            System.out.println("Titulação Inválida");
            return;
        }
        this.titulacao = titulacao;
    }

    @Override
    public void imprimir() {
        System.out.println(
            "Código: " + getCodigo() +
            " | Nome: " + nome +
            " | E-mail: " + email +
            " | Titulação: " + titulacao
        );
    }

    //SOBRECARGA

    public void imprimir(boolean detalhado) {
        if (detalhado) {
            System.out.println("=== Professor ===");
            System.out.println("Código   : " + getCodigo());
            System.out.println("Nome     : " + nome);
            System.out.println("E-mail   : " + email);
            System.out.println("Titulação: " + titulacao);
        } else {
            imprimir();
        }
    }

}
