Abaixo descrevo o que foi implementado no projeto para atender às anotações e onde procurar cada ponto:

- Separação de entidades:
  - Cada entidade tem sua própria classe: `Periodos`, `Cursos`, `Disciplinas`.

- Herança (inheritance):
  - `EntidadeBase.java` (classe abstrata) criada. `Periodos` estende `EntidadeBase`.

- Encapsulamento:
  - Propriedades são privadas/protected e acessadas por getters/setters (ex.: `nome`, `sigla`, `codigo`).

- Polimorfismo:
  - `EntidadeBase` declara `imprimir()` abstrato; `Periodos` implementa (override). O menu usa `p.imprimir()` demonstrando polimorfismo.

- Sobrecarga (overloading):
  - `Periodos` tem múltiplos construtores (nenhum, com código, com código+nome+sigla) e `imprimir()` overload `imprimir(boolean detalhado)`.

- Classes estáticas (static):
  - `Validacao.java`: classe utilitária final com método estático `validarTextoMinimo`.

- Classes abstratas e sobrescrita (override):
  - `EntidadeBase` é abstrata; `Periodos.imprimir()` usa `@Override`.

Comentários no código foram adicionados próximo às implementações para facilitar a leitura.

Próximos passos sugeridos (opcionais):
- Transformar os setters para retornarem boolean ou lançarem exceções quando inválidos (atualmente imprimem mensagens) para sinalizar falhas programaticamente.
- Implementar menus e bancos para `Cursos` e `Disciplinas` usando o mesmo padrão para entregar múltiplos CRUDs.
- Adicionar persistência em arquivo para manter os dados entre execuções.

Como testar rapidamente:
1. Compile todos os arquivos: `javac *.java`
2. Execute: `java IronEducation`
3. No menu principal, escolha 3 (Períodos) e teste as opções: cadastrar, listar, alterar, remover, pesquisar, exibir quantidade.

Arquivos principais alterados/criados:
- `EntidadeBase.java` (nova)
- `Validacao.java` (nova)
- `Periodos.java` (atualizada)
- `PeriodosMenu.java` (atualizada)
- `PeriodosBanco.java` (atualizada anteriormente)


