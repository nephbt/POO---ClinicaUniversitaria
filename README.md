Neste código aplicamos 3 tipos de filas: 
1. Fila Sequencial
* Usa um array fixo (Paciente[]);
* Quando um paciente é removido, todos os elementos seguintes são deslocados em direção o início;
* É fácil de aplicar, mas desperdiça processamento.

  1.1. Fila Prioritária
  * Fila do tipo sequencial, essa recebe os pacientes acima de 60 anos e/ou pacientes com casos urgentes.

2. Fila circular
* Também usa um array fixo;
* Em vez de deslocar elementos, usa aritmética modular para "dar a volta" no array;
* Inicio e fim andam em círculo dentro do array;
* Possui melhor proveito do array, mas ainda precisa ter um tamnho fixo.

3. Fila Encadeada
* Usa nós encadeados (linked list) em vez de array;
* Cada nó guarda um paciente e uma referência para o próximo;
* Inicio aponta para o primeiro elemento, fim aponta para o último;
* Possui tamanho dinâmico e não precisa declarar capacidade, mas consome bastante memória.

Extras:
> Ao final da execução, um relatório dos pacientes atentidos é impresso em um arquivo txt.
