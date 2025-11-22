import java.util.ArrayList;
import java.util.List;

public class CursosBanco {
    // Armazena cursos em memória; lista é estática para persistir durante a execução
    private static final List<Cursos> dados = new ArrayList<>();
    private static int nextCodigo = 1; // gerador automático de códigos

    // Tenta adicionar um curso; atribui código automaticamente se necessário
    public boolean adicionar(Cursos c) {
        if (c == null) {
            System.out.println("Curso inválido.");
            return false;
        }
        if (c.getCodigo() <= 0) {
            c.setCodigo(nextCodigo++);
        }
        if (!Validacao.validarTextoMinimo(c.getNome(),3)){
            System.out.println("Nome do curso inválido. Deve ter pelo menos 3 caracteres.");
            return false;
        }
        if (!Validacao.validarTextoMinimo(c.getSigla(),2)){
            System.out.println("Sigla do curso inválida. Deve ter pelo menos 2 caracteres.");
            return false;
        }
        if (buscarPorCodigo(c.getCodigo()) != null) {
            System.out.println("Já existe curso com esse código.");
            return false;
        }
        return dados.add(c);
    }

    public boolean alterar(Cursos c) {
        if (c == null) return false;
        if (c.getCodigo() <= 0) return false;
        if (!Validacao.validarTextoMinimo(c.getNome(),3)) return false;
        if (!Validacao.validarTextoMinimo(c.getSigla(),2)) return false;
        for (int i = 0; i < dados.size(); i++) {
            if (dados.get(i).getCodigo() == c.getCodigo()) {
                dados.set(i, c);
                return true;
            }
        }
        System.out.println("Curso não encontrado para alterar.");
        return false;
    }

    public boolean remover(int codigo) {
        return dados.removeIf(x -> x.getCodigo() == codigo);
    }

    public Cursos buscarPorCodigo(int codigo) {
        for (Cursos x : dados) {
            if (x.getCodigo() == codigo) return x;
        }
        return null;
    }

    public List<Cursos> listar() {
        return new ArrayList<>(dados);
    }

    public int getQuantidade() {
        return dados.size();
    }
}
