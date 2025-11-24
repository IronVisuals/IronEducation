import java.util.ArrayList;
import java.util.List;

public class ProfessoresBanco {
    
    private static final List<Professores> dados = new ArrayList<>();
    private static int nextCodigo = 1;

    public boolean adicionar(Professores professor) {
        if (professor == null) {
            return false;
        }

        //GERAÇÃO AUTOMÁTICA DO CÓDIGO
        if (professor.getCodigo() <= 0) {
            professor.setCodigo(nextCodigo++);

        }

        dados.add(professor);
        return true;
    }

    public boolean alterar(Professores professorAlterado) {
        if (professorAlterado == null) {
            return false;

        }

        for (int i = 0; i < dados.size(); i++) {
            Professores atual = dados.get(i);
            if (atual.getCodigo() == professorAlterado.getCodigo()) {
                dados.set(i, professorAlterado);
                return true;
            }
        }
        return false;
    }


        public boolean remover(int codigo) {
        Professores encontrado = buscarPorCodigo(codigo);
        if (encontrado != null) {
            dados.remove(encontrado);
            return true;
        }
        return false;
    }

        public Professores buscarPorCodigo(int codigo) {
        for (Professores p : dados) {
            if (p.getCodigo() == codigo) {
                return p;
            }
        }
        return null;
    }

    public List<Professores> listar() {
        return new ArrayList<>(dados); // devolve cópia pra não expor a lista interna
    }

    public int getQuantidade() {
        return dados.size();
    }
}