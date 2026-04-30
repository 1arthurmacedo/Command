public class Main {
    public static void main(String[] args) {

        GerenciadorDeTarefas gerenciador = new GerenciadorDeTarefas();

        AdicionarTarefaCommand adicionarTarefas1 = new AdicionarTarefaCommand(gerenciador, new Tarefa("Estudar Command"));
        AdicionarTarefaCommand adicionarTarefas2 = new AdicionarTarefaCommand(gerenciador, new Tarefa("Implementar exercício"));
        ConcluirTarefaCommand concluirTarefa1 = new ConcluirTarefaCommand(gerenciador, "Estudar Command");

        PainelControle painel = new PainelControle();

        painel.executarComando(adicionarTarefas1);
        painel.executarComando(adicionarTarefas2);
        painel.executarComando(concluirTarefa1);

        painel.desfazerUltimoComando();

        AdicionarTarefaCommand adicionarTarefas3 = new AdicionarTarefaCommand(gerenciador, new Tarefa("Revisar Observer"));
        AdicionarTarefaCommand adicionarTarefas4 = new AdicionarTarefaCommand(gerenciador, new Tarefa("Estudar Chain of Responsibility"));
        ConcluirTarefaCommand concluirTarefa2 = new ConcluirTarefaCommand(gerenciador, "Implementar exercício");

        painel.adicionarNaFila(adicionarTarefas3);
        painel.adicionarNaFila(adicionarTarefas4);
        painel.adicionarNaFila(concluirTarefa2);

        painel.processarFila();

        gerenciador.exibirTarefas();
    }
}