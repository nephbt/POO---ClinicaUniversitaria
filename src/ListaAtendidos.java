import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ListaAtendidos {
    public List<Paciente> listaPaciente = new ArrayList<>();

    public void Cadastrar(Paciente paciente){
        listaPaciente.add(paciente);
    }

    public List<Paciente> ListarTodos(){
        return listaPaciente;
    }

    public Paciente Pesquisar(String nome){
        for (Paciente p : listaPaciente) {
            if (p.getNome().equalsIgnoreCase(nome)){
                return p;
            }
        }

        System.out.println("Paciente não foi atendido!.");
        return null;
    }

    public void Remover(int idade){
        for (int i = 0; i < listaPaciente.size(); i++) {
            if (listaPaciente.get(i).getIdade() == idade) {
                listaPaciente.remove(i);
                System.out.println("Paciente removido!");
                return;
            }
        }
        System.out.println("Paciente não existe.");
    }

    public void gerarRelatorio(){
        if (listaPaciente.isEmpty()){
            System.out.println("Nenhum paciente foi atendido hoje...");
            return;
        }
        int quantidade = listaPaciente.size();
        int somaIdades = 0;
        Paciente maisVelho = listaPaciente.get(0);

        for (Paciente p : listaPaciente){
            somaIdades += p.getIdade();
            if (p.getIdade() > maisVelho.getIdade()){
                maisVelho = p;
            }
        }

        double mediaIdades = (double) somaIdades / quantidade;

        String relatorio = "=== RELATORIO DE PACIENTES ATENDIDOS ===\n" +
                "Quantidade de pacientes atendidos: " + quantidade + "\n" +
                "Média da idade dos pacientes atendidos: " + mediaIdades + "\n" +
                "Paciente mais velho: " +maisVelho + "\n";

        System.out.println(relatorio);

        try (FileWriter writer = new FileWriter("relatorio.txt")) {
            writer.write(relatorio);
            System.out.println("Relatorio exportado para 'relatorio.txt' ");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}