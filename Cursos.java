// ATRIBUTOS: ID (CODIGO), NOME, SIGLA , OBSERVACOES

public class Cursos {
    
        //  ATRIBUTOS

        private int codigo;
        private String nome;
        private String sigla;
        private String observacoes;



        // PROPRIEDADES

        public void setCodigo(int codigo){
            if (codigo <= 0) {
                System.out.println("Código inválido!");
            } else {
                this.codigo = codigo;
            }
        }
        public int getCodigo() {return this.codigo;}

        public void setNome(String nome){this.nome = nome;}
        public String getNome(){return this.nome;}

        public void setSigla(String sigla) {this.sigla = sigla;} 
        public String getSigla() {return this.sigla;}

        public void setObservacoes(String observacoes) {this.observacoes = observacoes;}
        public String getObservacoes() {return this.observacoes;}

    }