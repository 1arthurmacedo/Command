import java.sql.SQLOutput;

public class RemoverUltimaTarefaCommand implements Command{
    private GerenciadorDeTarefas gerenciador;
    private Tarefa tarefa;

    public RemoverUltimaTarefaCommand(GerenciadorDeTarefas gerenciador) {
        this.gerenciador = gerenciador;
    }

    @Override
    public void execute() {
        if (!gerenciador.tarefas.isEmpty()) {
            tarefa = gerenciador.tarefas.get(gerenciador.tarefas.toArray().length - 1);
        }
        gerenciador.removerTarefa();
    }

    @Override
    public void undo() {
        if (tarefa != null) {
            gerenciador.adicionarTarefa(tarefa);
        }
    }
}
