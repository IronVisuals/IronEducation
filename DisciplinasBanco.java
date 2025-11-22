import java.util.ArrayList;
import java.util.List;

public class DisciplinasBanco {
    private static final List<Disciplinas> dados = new ArrayList<>();
    private static int nextCodigo = 1;

    public boolean adicionar(Disciplinas d) {
        if (d == null) {
            System.out.println("Disciplina inválida.");
            return false;
        }
        if (d.getCodigo() <= 0) {
            d.setCodigo(nextCodigo++);
        }
        if (!Validacao.validarTextoMinimo(d.getNome(),3)){
            System.out.println("Nome da disciplina inválido. Deve ter pelo menos 3 caracteres.");
            return false;
        }
        if (!Validacao.validarTextoMinimo(d.getSigla(),2)){
            System.out.println("Sigla da disciplina inválida. Deve ter pelo menos 2 caracteres.");
            return false;
        }
        if (buscarPorCodigo(d.getCodigo()) != null) {
            System.out.println("Já existe disciplina com esse código.");
            return false;
        }
        return dados.add(d);
    }

    public boolean alterar(Disciplinas d) {
        if (d == null) return false;
        if (d.getCodigo() <= 0) return false;
        if (!Validacao.validarTextoMinimo(d.getNome(),3)) return false;
        if (!Validacao.validarTextoMinimo(d.getSigla(),2)) return false;
        for (int i = 0; i < dados.size(); i++) {
            if (dados.get(i).getCodigo() == d.getCodigo()) {
                dados.set(i, d);
                return true;
            }
        }
        System.out.println("Disciplina não encontrada para alterar.");
        return false;
    }

    public boolean remover(int codigo) {
        return dados.removeIf(x -> x.getCodigo() == codigo);
    }

    public Disciplinas buscarPorCodigo(int codigo) {
        for (Disciplinas x : dados) {
            if (x.getCodigo() == codigo) return x;
        }
        return null;
    }

    public List<Disciplinas> listar() {
        return new ArrayList<>(dados);
    }

    public int getQuantidade() {
        return dados.size();
    }
}
