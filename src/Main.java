import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        FilaPacientes filaPacientes = new FilaPacientes(5);
        ListaAtendidos listaAtendidos = new ListaAtendidos();
        boolean rodando = true;
        Scanner sc = new Scanner(System.in);

        while (rodando) {
            System.out.println("\nFILA DA CLINICA UNIVERSITARIA");
            System.out.println("1 - Inserir paciente na fila");
            System.out.println("2 - Atender paciente");
            System.out.println("3 - Exibir próximo paciente");
            System.out.println("4 - Listar pacientes atendidos");
            System.out.println("5 - Pesquisar entre pacientes atendidos");
            System.out.println("0 - SAIR");
            int opcao = sc.nextInt();

            switch (opcao){
                case (1):
                    System.out.println("Adicionando paciente a fila. Informe o que se pede.");
                    System.out.println("Nome: ");
                    String nome = sc.next();
                    System.out.println("Idade: ");
                    int idade = sc.nextInt();

                    Paciente paciente = new Paciente(nome, idade);
                    filaPacientes.adicionar(paciente);
                    System.out.println("Paciente adicionado a fila: " +paciente);
                    break;
                case (2):
                    Paciente atendido;
                    atendido = filaPacientes.remover();
                    listaAtendidos.Cadastrar(atendido);
                    System.out.println("Paciente atendido!");
                    break;
                case (3):
                    System.out.println("Proximo paciente: " + filaPacientes.peek());
                    break;
                case (4):
                    System.out.println("Pacientes atendidos: " + listaAtendidos.ListarTodos());
                    break;
                case (5):
                    System.out.println("Insira o nome para pesquisar: ");
                    String pesquisarNome = sc.next();
                    System.out.println(listaAtendidos.Pesquisar(pesquisarNome));
                    break;
                case(0):
                    System.out.println("Saindo... ");
                    listaAtendidos.gerarRelatorio();
                    rodando = false;
                    break;
                default:
                    System.out.println("Erro, selecione uma opção válida");
            }

        }
    }
}