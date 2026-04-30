public class ConcluirTarefaCommand implements Command{
    private GerenciadorDeTarefas gerenciador;
    private String descricao;

    public ConcluirTarefaCommand(GerenciadorDeTarefas gerenciador, String descricao) {
        this.gerenciador = gerenciador;
        this.descricao = descricao;
    }

    @Override
    public void execute() {
        gerenciador.concluirTarefa(descricao);
    }

    @Override
    public void undo() {
        gerenciador.desfazerTarefa(descricao);
    }
}
