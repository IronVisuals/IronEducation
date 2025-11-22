import java.util.ArrayList;
import java.util.List;

public class PeriodosBanco {
    private static final List<Periodos> dados = new ArrayList<>();
    private static int nextCodigo = 1; // gerador automático de códigos

    public boolean adicionar(Periodos p) {
        if (p == null) {
            System.out.println("Período inválido.");
            return false;
        }
        // Atribui código automático caso não tenha sido informado
        if (p.getCodigo() <= 0) {
            p.setCodigo(nextCodigo++);
        }
        // Validações adicionais para garantir que nome e sigla sejam válidos
        if (p.getNome() == null || p.getNome().trim().length() < 3) {
            System.out.println("Nome do período inválido. Deve ter pelo menos 3 caracteres.");
            return false;
        }
        if (p.getSigla() == null || p.getSigla().trim().length() < 3) {
            System.out.println("Sigla do período inválida. Deve ter pelo menos 3 caracteres.");
            return false;
        }
        if (buscarPorCodigo(p.getCodigo()) != null) {
            System.out.println("Já existe período com esse código.");
            return false;
        }
        return dados.add(p);
    }

    public boolean alterar(Periodos p) {
        if (p == null) return false;
        if (p.getCodigo() <= 0) {
            System.out.println("Código inválido para alteração.");
            return false;
        }
        if (p.getNome() == null || p.getNome().trim().length() < 3) {
            System.out.println("Nome do período inválido. Deve ter pelo menos 3 caracteres.");
            return false;
        }
        if (p.getSigla() == null || p.getSigla().trim().length() < 3) {
            System.out.println("Sigla do período inválida. Deve ter pelo menos 3 caracteres.");
            return false;
        }
        for (int i = 0; i < dados.size(); i++) {
            if (dados.get(i).getCodigo() == p.getCodigo()) {
                dados.set(i, p);
                return true;
            }
        }
        System.out.println("Período não encontrado para alterar.");
        return false;
    }

    public boolean remover(int codigo) {
        return dados.removeIf(x -> x.getCodigo() == codigo);
    }

    public Periodos buscarPorCodigo(int codigo) {
        for (Periodos x : dados) {
            if (x.getCodigo() == codigo) return x;
        }
        return null;
    }

    public List<Periodos> listar() {
        return new ArrayList<>(dados);
    }

    public int getQuantidade() {
        return dados.size();
    }
}

