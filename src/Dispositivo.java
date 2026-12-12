import java.util.ArrayList;
import java.util.List;

public abstract class Dispositivo implements ElementoCasa {

    protected String nome;
    protected double potencia;
    protected boolean ligado;

    private List<ObservadorCasa> observadores = new ArrayList<ObservadorCasa>();

    public boolean estaLigado() {
        return ligado;
    }

    public void inscrever(ObservadorCasa o) {
        observadores.add(o);
    }

    public void cancelar(ObservadorCasa o) {
        observadores.remove(o);
    }

    public void inscreverEmTodos(ObservadorCasa o) {
        inscrever(o);
    }

    private void notificar() {
        for (ObservadorCasa o : observadores) {
            o.dispositivoMudou(this);
        }
    }

    public Dispositivo(String nome, double potencia) {
        this.nome = nome;
        this.potencia = potencia;
        this.ligado = false;
    }

    @Override
    public String nome() {
        return nome;
    }

    @Override
    public void ligar() {
        if (!ligado) {
            ligado = true;
            notificar();
        }
    }

    @Override
    public void desligar() {
        if (ligado) {
            ligado = false;
            notificar();
        }
    }

    @Override
    public double consumoWatts() {
        if (ligado) {
            return potencia;
        }

        return 0;
    }

    @Override
    public void exibir(int nivel) {

        String recuo = "";

        for (int i = 0; i < nivel; i++) {
            recuo += "  ";
        }

        String estado;

        if (ligado) {
            estado = "ligado";
        } else {
            estado = "desligado";
        }

        System.out.println(
                recuo + nome + " [" + estado + "]"
        );
    }

    @Override
    public List<Dispositivo> listarDispositivos() {
        List<Dispositivo> lista = new ArrayList<Dispositivo>();
        lista.add(this);

        return lista;
    }
}