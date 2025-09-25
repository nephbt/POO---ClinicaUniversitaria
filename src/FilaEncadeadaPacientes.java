public class FilaEncadeadaPacientes {
    private static class No {
        Paciente paciente;
        No proximo;
        No(Paciente paciente) {
            this.paciente = paciente;
            this.proximo = null;
        }
    }
    private No inicio;
    private No fim;
    private int tamanho;
    public FilaEncadeadaPacientes() {
        this.inicio = null;
        this.fim = null;
        this.tamanho = 0;
    }
    public void adicionar(Paciente paciente) {
        No novo = new No(paciente);
        if (estaVazia()) {
            inicio = fim = novo;
        } else {
            fim.proximo = novo;
            fim = novo;
        }
        tamanho++;
    }
    public Paciente remover() {
        if (estaVazia()) {
            throw new RuntimeException("A fila está vazia!");
        }
        Paciente paciente = inicio.paciente;
        inicio = inicio.proximo;
        if (inicio == null) {
            fim = null;
        }
        tamanho--;
        return paciente;
    }
    public boolean estaVazia() {
        return inicio == null;
    }
    public int tamanho() {
        return tamanho;
    }
    public Paciente peek() {
        if (estaVazia()) {
            throw new RuntimeException("A fila está vazia!");
        }
        return inicio.paciente;
    }
}