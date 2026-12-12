import java.util.ArrayList;
import java.util.List;

public class MacroCom implements Comando {

    private String nome;
    private List<Comando> comandos;

    public MacroCom(String nome, List<Comando> comandos) {
        this.nome = nome;
        this.comandos = new ArrayList<Comando>(comandos);
    }

    @Override
    public void executar() {

        for (Comando comando : comandos) {
            comando.executar();
        }
    }

    @Override
    public void desfazer() {

        for (int i = comandos.size() - 1; i >= 0; i--) {
            comandos.get(i).desfazer();
        }
    }

    @Override
    public String descricao() {
        return nome;
    }
}