import java.util.*;

public class PainelControle {

    private Stack<Command> historico = new Stack<>();
    private Queue<Command> comandos = new LinkedList<>();

    public void executarComando(Command command) {
        command.execute();
        historico.push(command);
    }
    public void desfazerUltimoComando() {
        System.out.println("Desfazendo último comando...");
        if (!historico.isEmpty()) {
            Command ultimo = historico.pop();
            ultimo.undo();
        }
    }
    public void adicionarNaFila(Command command) {
        comandos.add(command);
        System.out.println("Comando adicionado na fila.");
    }
    public void processarFila() {
        System.out.println("Processando fila...");
        while(!comandos.isEmpty()) {
            Command command = comandos.poll();
            command.execute();
            historico.push(command);
        }
    }

}
