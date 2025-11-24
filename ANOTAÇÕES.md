O QUE DEVE CONTER NO PROJETO

SEPARAÇÃO DE ENTIDADES -> CADA ENTIDADE TEM SUA RESPONSABILIDADE
HERANÇA 
ENCAPSULAMENTO
POLIMORFISMO
SOBRECARGA
CLASSES ESTÁTICAS
CLASSES ABSTRATAS

NOVOS REQUISITOS 22.11
MAR�AL

CONTE�DO
- Suporte aos alunos no desenvolvimento dos projetos.

- Altera��o prova: No dia da prova ser� solicitado uma altera��o no projeto, esta altera��o dever� ser implementada antes da entrega do mesmo, sem esta altera��o a prova do aluno no que diz respeito ao Projeto n�o ser� corrigida.

- Descri��o min�ma do conte�do POO que deve conter no projeto:
	- Separa��o clara das entidades/classes de acordo com as responsabilidades;
	- Dever� haver ao menos 3 CRUDs completos (um para cada m�dulo do projeto);
	- Classe base;
	- Heran�a;
	- Encapsulamento;
	- Sobrecarga de m�todos;
	- Classes est�ticas;
	- Classes abstratas;
	- Sobrescri��o de m�todos (Override).
	
- Regras que devem conter no projeto (al�m das regras que voc� j� deve ter definido para seu projeto):
	- GERA��O AUTOM�TICA DE C�DIGO - O campo C�DIGO de cada entidade dever� ser gerado autom�tico, ou seja, o usu�rio n�o dever� informa-lo.
	- CONTADOR DE REGISTROS - No menu de op��es de cada m�dulo, dever� conter uma op��o que demontre quantos registros est�o gravados de cada m�dulo, para o desenvolvimento deste contator, os m�todos de ADICIONAR/REMOVER devem interagir com o mesmo.
	- IMPRIMIR TODOS REGISTROS - Cada menu de intera��o dever� conter uma op��o que possibilite imprimir todos os registros cadastrados no banco.

Possiveis alterações:

🔹 1) Adicionar um novo atributo com validação

Enunciado possível:

Adicione o campo cargaHoraria (inteiro, em horas) na entidade Disciplinas, garantindo que não seja menor ou igual a zero. O campo deve ser exibido no método imprimir e configurado no menu de cadastro/alteração.

Você teria que mexer em:

Disciplinas

Atributo private int cargaHoraria;

getCargaHoraria() / setCargaHoraria(int ch) com validação ch > 0

Ajustar imprimir() para mostrar a carga horária

DisciplinasMenu

No cadastrar() e alterar(), pedir a carga horária e chamar setCargaHoraria.