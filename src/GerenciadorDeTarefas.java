import java.util.ArrayList;
import java.util.List;

public class GerenciadorDeTarefas {
    List<Tarefa> tarefas = new ArrayList<>();

    public void adicionarTarefa(Tarefa tarefa) {
        tarefas.add(tarefa);
        System.out.println("Tarefa adicionada: " + tarefa.getDescricao());
    }
    public void removerTarefa() {
        if (!tarefas.isEmpty()) {
            System.out.println("Tarefa removida: " + tarefas.get(tarefas.toArray().length - 1).getDescricao());
            tarefas.remove(tarefas.toArray().length - 1);
        } else {
            System.out.println("Não há nada no histórico de tarefas.");
        }
    }
    public void concluirTarefa(String descricao) {
        for (Tarefa tarefa : tarefas) {
            if (tarefa.getDescricao().equals(descricao)) {
                tarefa.setConcluida();
                System.out.println("Tarefa concluída: " + tarefa.getDescricao());
            }
        }
    }
    public void desfazerTarefa(String descricao) {
        for (Tarefa tarefa : tarefas) {
            if (tarefa.getDescricao().equals(descricao)) {
                tarefa.setDesfeita();
                System.out.println("Tarefa voltou para pendente: " + tarefa.getDescricao());
            }
        }
    }
    public void exibirTarefas() {
        for (int i = 1 ; i <= tarefas.toArray().length; i++) {
            System.out.println(i + "º Tarefa");
            System.out.println(tarefas.get(i - 1).getDescricao());
            System.out.println("Concluída: " + tarefas.get(i - 1).isConcluida());
        }
    }




}
