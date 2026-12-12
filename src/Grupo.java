import java.util.ArrayList;
import java.util.List;

public class Grupo implements ElementoCasa {

    private String nome;

    private List<ElementoCasa> elementos;

    public Grupo(String nome) {
        this.nome = nome;
        elementos = new ArrayList<>();
    }

    @Override
    public String nome() {
        return nome;
    }

    public void adicionar(ElementoCasa elemento) {

        if (elemento == this) {
            throw new IllegalArgumentException(
                    "Um grupo não pode ser adicionado dentro dele mesmo!!!"
            );
        }

        elementos.add(elemento);
    }

    public void remover(ElementoCasa elemento) {
        elementos.remove(elemento);
    }

    @Override
    public void ligar() {

        for (ElementoCasa elemento : elementos) {
            elemento.ligar();
        }
    }

    @Override
    public void desligar() {

        for (ElementoCasa elemento : elementos) {
            elemento.desligar();
        }
    }

    @Override
    public double consumoWatts() {

        double total = 0;

        for (ElementoCasa elemento : elementos) {
            total += elemento.consumoWatts();
        }

        return total;
    }

    @Override
    public void exibir(int nivel) {

        String recuo = "";

        for (int i = 0; i < nivel; i++) {
            recuo += " ";
        }

        System.out.println(
                recuo + nome + " (" + consumoWatts() + " W)"
        );

        for (ElementoCasa elemento : elementos) {
            elemento.exibir(nivel + 1);
        }
    }

    @Override
    public void inscreverEmTodos(ObservadorCasa o) {
        for (ElementoCasa elemento : elementos) {
            elemento.inscreverEmTodos(o);
        }
    }

    @Override
    public List<Dispositivo> listarDispositivos() {

        List<Dispositivo> lista = new ArrayList<Dispositivo>();

        for (ElementoCasa elemento : elementos) {
            lista.addAll(elemento.listarDispositivos());
        }

        return lista;
    }
}