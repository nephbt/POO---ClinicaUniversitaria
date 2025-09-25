import java.util.Scanner;

public class MainFilaEncadeada {
    public static void main(String[] args) {
        FilaEncadeadaPacientes filaPacientes = new FilaEncadeadaPacientes();
        ListaAtendidos listaAtendidos = new ListaAtendidos();
        boolean rodando = true;
        Scanner sc = new Scanner(System.in);

        while (rodando) {
            System.out.println("\n=== FILA ENCADEADA DA CLÍNICA ===");
            System.out.println("1 - Inserir paciente na fila");
            System.out.println("2 - Atender paciente");
            System.out.println("3 - Exibir próximo paciente");
            System.out.println("4 - Listar pacientes atendidos");
            System.out.println("5 - Pesquisar entre pacientes atendidos");
            System.out.println("0 - SAIR");
            int opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("Nome: ");
                    String nome = sc.next();
                    System.out.println("Idade: ");
                    int idade = sc.nextInt();
                    Paciente paciente = new Paciente(nome, idade);
                    filaPacientes.adicionar(paciente);
                    System.out.println("Paciente adicionado: " + paciente);
                    break;

                case 2:
                    Paciente atendido = filaPacientes.remover();
                    listaAtendidos.Cadastrar(atendido);
                    System.out.println("Paciente atendido: " + atendido);
                    break;

                case 3:
                    System.out.println("Próximo paciente: " + filaPacientes.peek());
                    break;

                case 4:
                    System.out.println("Pacientes atendidos: " + listaAtendidos.ListarTodos());
                    break;

                case 5:
                    System.out.println("Digite o nome para pesquisa: ");
                    String pesquisa = sc.next();
                    System.out.println(listaAtendidos.Pesquisar(pesquisa));
                    break;

                case 0:
                    rodando = false;
                    System.out.println("Encerrando sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        }
        sc.close();
    }
}