public class AdicionarTarefaCommand implements Command{
    private GerenciadorDeTarefas gerenciador;
    private Tarefa tarefa;

    public AdicionarTarefaCommand(GerenciadorDeTarefas gerenciador, Tarefa tarefa) {
        this.gerenciador = gerenciador;
        this.tarefa = tarefa;
    }

    @Override
    public void execute() {
        gerenciador.adicionarTarefa(tarefa);
    }

    @Override
    public void undo() {
        gerenciador.tarefas.remove(tarefa);
    }
}
