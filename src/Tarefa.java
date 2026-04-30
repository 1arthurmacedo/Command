public class Tarefa {
    private String descricao;
    private boolean concluida = false;

    public Tarefa(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    public boolean isConcluida() {
        return concluida;
    }

    public void setConcluida() {
        concluida = true;
    }
    public void setDesfeita() {
        concluida = false;
    }

}
