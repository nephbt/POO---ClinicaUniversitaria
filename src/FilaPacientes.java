
// Implementação de uma Fila (FIFO - First In, First Out)
public class FilaPacientes  {
    private Paciente[] elementos; // Array para armazenar os Pacientes
    private int inicio; // Índice do primeiro elemento
    private int fim; // Índice da última posição válida
    private int tamanho; // Quantidade de elementos na fila

    public FilaPacientes(int capacidade) {
        this.elementos = new Paciente[capacidade];
        this.inicio = 0;
        this.fim = -1;
        this.tamanho = 0;
    }

    // Insere um novo valor no final da fila (enqueue)
    public void adicionar(Paciente paciente) {
        if (tamanho == elementos.length) {
            throw new RuntimeException("A fila está cheia!");
        }
        fim++;
        elementos[fim] = paciente;
        tamanho++;
    }

    // Remove o valor do início da fila e o retorna (dequeue)
    public Paciente remover() {
        if (estaVazia()) {
            throw new RuntimeException("A fila está vazia!");
        }
        Paciente paciente = elementos[inicio];
        // desloca os elementos para frente
        for (int i = 0; i < tamanho - 1; i++) {
            elementos[i] = elementos[i + 1];
        }
        fim--;
        tamanho--;
        return paciente;
    }

    // Retorna o tamanho atual da fila
    public int tamanho() {
        return tamanho;
    }

    // Verifica se a fila está vazia
    public boolean estaVazia() {
        return tamanho == 0;
    }

    // Consulta o elemento na frente da fila sem removê-lo
    public Paciente peek() {
        if (estaVazia()) {
            System.out.println("A fila está vazia!");
        }
        return elementos[inicio];
    }
}