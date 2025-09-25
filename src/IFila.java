public interface IFila {
    void adicionar(Paciente paciente);
    Paciente remover();
    Paciente peek();
    boolean estaVazia();
    int tamanho();
}
