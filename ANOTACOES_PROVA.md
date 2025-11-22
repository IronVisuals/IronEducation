**ANOTAÇÕES PARA A PROVA — POSSÍVEIS MUDANÇAS E COMO ATENDÊ-LAS**

**Resumo**
- Objetivo: listar mudanças que the banca/professor pode solicitar durante a avaliação da entrega do projeto e indicar, de forma prática, os arquivos afetados e como implementar cada mudança rapidamente.

**Sugestões de Mudanças Possíveis (Prova)**
- **Validações**: padronizar regras (ex.: `sigla` mínimo 2 ou 3, `nome` mínimo 3, `codigo` > 0).
  - Por que podem pedir: exigência explícita no enunciado e inconsistência atual entre entidades.
  - Como atender rápido: ajustar `Validacao.validarTextoMinimo(...)` e revisar `setSigla`/`setNome` em `Periodos.java`, `Cursos.java`, `Disciplinas.java`.
  - Arquivos alvo: `Validacao.java`, `Periodos.java`, `Cursos.java`, `Disciplinas.java`, menus.

- **Persistência em disco (opcional)**: salvar/ler registros para sobreviver reinicializações.
  - Por que podem pedir: demonstrar persistência além de memória.
  - Como atender rápido: implementar métodos `salvar()`/`carregar()` em cada `*Banco` usando CSV simples ou `ObjectOutputStream`.
  - Arquivos alvo: `PeriodosBanco.java`, `CursosBanco.java`, `DisciplinasBanco.java` (+ util `PersistenceUtil.java`).

- **Tratamento de erros / remoção de prints em setters**: lançar exceções em vez de `System.out.println` nas validações.
  - Por que podem pedir: código mais profissional e testável.
  - Como atender rápido: criar `InvalidFieldException extends RuntimeException` e modificar setters para `throws` ou retornar boolean.
  - Arquivos alvo: `EntidadeBase.java`, entidades, menus (tratar exceção e imprimir mensagem amigável).

- **Refatoração da geração de IDs**: centralizar `nextCodigo` ou usar UUIDs.
  - Por que podem pedir: evitar duplicação e permitir reuso entre módulos.
  - Como atender rápido: criar `IdGenerator` estático ou usar `UUID.randomUUID()` e ajustar bancos para aceitar `String` ou adaptar para `int` com gerador central.
  - Arquivos alvo: todos os `*Banco.java`, possivelmente `EntidadeBase.java`.

- **Interface/DAO**: separar contrato `Banco<T>` (CRUD) e implementar para cada entidade.
  - Por que podem pedir: demonstrar uso de interfaces e programação orientada a contratos.
  - Como atender rápido: criar `interface Banco<T>` com métodos `adicionar`, `alterar`, `remover`, `buscarPorCodigo`, `listar`, `getQuantidade` e implementar nas classes existentes.
  - Arquivos alvo: novo `Banco.java`, `*Banco.java`.

- **Busca/filtros avançados**: pesquisar por nome, sigla, listar ordenado ou paginado.
  - Por que podem pedir: funcionalidades extras pedidas durante demonstração.
  - Como atender rápido: adicionar métodos `buscarPorNome(String)` e `listarOrdenadoPorNome()` nos bancos.
  - Arquivos alvo: `*Banco.java`, menus para chamar novas opções.

- **Import/Export CSV**: permitir exportar/ importar cadastros.
  - Por que podem pedir: prova de habilidade em I/O.
  - Como atender rápido: implementar `exportarCSV(String path)` e `importarCSV(String path)` nos bancos.

- **Integração com BD (JDBC)**: migrar bancos in-memory para persistência real (SQLite/MariaDB).
  - Por que podem pedir: avaliar conhecimento de persistência real.
  - Como atender rápido: criar scripts SQL simples e uma versão de `*Banco` que usa `Connection` e `PreparedStatement`.

- **Testes unitários**: adicionar testes simples para CRUD.
  - Por que podem pedir: comprovante de estabilidade.
  - Como atender rápido: criar testes JUnit para `*Banco` (adicionar/alterar/remover/buscar).

- **Internacionalização / Mensagens**: externalizar mensagens para facilitar tradução.
  - Por que podem pedir: boas práticas.
  - Como atender rápido: mover strings para `messages.properties` e ler via `ResourceBundle`.

- **Thread-safety / concorrência**: sincronizar acesso aos bancos se for o caso.
  - Por que podem pedir: avaliação de robustez sob concorrência.
  - Como atender rápido: tornar listas `Collections.synchronizedList(...)` ou usar `synchronized` nos métodos de `*Banco`.

- **Melhorias de UX do menu**: adicionar confirmação antes de excluir, limpar tela, mensagens de erro mais claras.
  - Por que podem pedir: demonstração interativa.
  - Como atender rápido: adicionar prompts de confirmação e pequenas melhorias nas mensagens.

- **Remover estado estático (se solicitado)**: transformar bancos em instâncias gerenciadas pelo `IronEducationMenu`.
  - Por que podem pedir: evitar dados globais entre módulos.
  - Como atender rápido: injetar instâncias no construtor dos menus e do main.

- **Documentação / Javadoc**: adicionar comentários Javadoc nas classes principais.
  - Por que podem pedir: exigência de entrega mais formal.
  - Como atender rápido: adicionar cabeçalhos nas classes públicas (`EntidadeBase`, `Validacao`, `*Banco`, `*Menu`).

**Comandos rápidos para compilar e executar (PowerShell)**

```powershell
cd "c:\Users\ironv\Desktop\Ciência da Computação\2º SEMESTRE\Trabalhos\POO\IronEducation"
javac *.java
java IronEducation
```

**Prioridades recomendadas antes da prova**
- **Alta**: padronizar validações (`sigla`), adicionar `.gitignore` com `*.class`, criar `README.md` com instruções de compilação/execução.
- **Média**: refatorar geração de IDs (centralizar) e mover mensagens para `Validacao`/util para facilitar mudanças.
- **Baixa**: implementar persistência em arquivo ou DB (apenas se pedirem explicitamente).

**Arquivos-chave para alterar rapidamente**
- `Validacao.java` — regras de texto mínimo
- `Periodos.java`, `Cursos.java`, `Disciplinas.java` — setters e mensagens
- `PeriodosBanco.java`, `CursosBanco.java`, `DisciplinasBanco.java` — salvar/carregar, ID
- `*Menu.java` — novas opções, confirmações e tratamento de exceções

**Próximos passos sugeridos (rápido)**
- Padronizar `sigla` em todas as entidades agora (2 ou 3). Eu posso aplicar isso automaticamente.
- Criar `.gitignore` com `*.class` e `bin/`.
- Criar `README.md` com instruções mínimas e critérios de avaliação atendidos.

---
Arquivo criado: `ANOTACOES_PROVA.md`
