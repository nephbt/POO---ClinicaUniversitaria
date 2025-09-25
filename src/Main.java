import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        FilaPacientes filaPacientes = new FilaPacientes(5);
        FilaPrioritaria filaPrioritaria = new FilaPrioritaria(5);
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
                    String urgente;
                    do {
                        System.out.println("Caso urgente? (s/n)");
                        urgente = sc.next().toLowerCase();
                    } while (!urgente.equals("s") && !urgente.equals("n"));

                    boolean isUrgente = urgente.equalsIgnoreCase("s");
                    Paciente paciente = new Paciente(nome, idade, isUrgente);

                    if (paciente.isPrioritario()) {
                        filaPrioritaria.adicionar(paciente);
                        System.out.println("Paciente prioritário: " +paciente);
                        break;
                    }

                    filaPacientes.adicionar(paciente);
                    System.out.println("Paciente adicionado a fila: " +paciente);
                    break;

                case (2):
                    Paciente atendido;
                    // Verificar se há pacientes na fila prioritária, então atender
                    if (!filaPrioritaria.estaVazia()){
                        atendido = filaPrioritaria.remover(); // Atende prioritário
                        System.out.println("Atendido prioritário!");
                    } else if (!filaPacientes.estaVazia()) {
                        atendido = filaPacientes.remover(); // Atende paciente comum pois não há prioritário
                        System.out.println("Atendido paciente comum!");
                    } else {
                        System.out.println("Não há pacientes na fila!");
                        break;
                    }
                    listaAtendidos.Cadastrar(atendido);
                    System.out.println("Paciente atendido: " + atendido);
                    break;

                case (3):
                    if (!filaPrioritaria.estaVazia()){
                        System.out.println("Próximo paciente: " + filaPrioritaria.peek());
                    } else if (!filaPacientes.estaVazia()) {
                        System.out.println("Proximo paciente: " + filaPacientes.peek());
                    } else {
                        System.out.println("Sem pacientes na fila!");
                        break;
                    }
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