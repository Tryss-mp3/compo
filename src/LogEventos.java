import java.util.ArrayList;
import java.util.List;

public class LogEventos implements ObservadorCasa {

    private List<String> eventos = new ArrayList<String>();

    @Override
    public void dispositivoMudou(Dispositivo d) {

        String estado;

        if(d.estaLigado()) {
            estado = "ligado";
        } else {
            estado = "desligado";
        }
        eventos.add(d.nome() + ": " + estado);
    }

    public void imprimir() {
        System.out.println("\n-=- Log de eventos -=-");

        for (String evento : eventos) {
            System.out.println(evento);
        }
    }
}
