public class FilaCircularPacientes implements IFila {
    private Paciente[] elementos;
    private int inicio;
    private int fim;
    private int tamanho;

    public FilaCircularPacientes(int capacidade) {
        elementos = new Paciente[capacidade];
        inicio = 0;
        fim = -1;
        tamanho = 0;
    }
    public void adicionar(Paciente paciente) {
        if (tamanho == elementos.length) {
            throw new RuntimeException("A fila está cheia!");
        }
        fim = (fim + 1) % elementos.length; // volta ao início quando chega no final
        elementos[fim] = paciente;
        tamanho++;
    }
    public Paciente remover() {
        if (estaVazia()) {
            throw new RuntimeException("A fila está vazia!");
        }
        Paciente paciente = elementos[inicio];
        elementos[inicio] = null;
        inicio = (inicio + 1) % elementos.length;
        tamanho--;
        return paciente;
    }
    public boolean estaVazia() {
        return tamanho == 0;
    }
    public int tamanho() {
        return tamanho;
    }
    public Paciente peek() {
        if (estaVazia()) {
            throw new RuntimeException("A fila está vazia!");
        }
        return elementos[inicio];
    }
}