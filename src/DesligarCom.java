import java.util.ArrayList;
import java.util.List;

public class DesligarCom implements Comando {

    private ElementoCasa elemento;

    private List<Dispositivo> dispositivos;
    private List<Boolean> estadosAnteriores;

    public DesligarCom(ElementoCasa elemento) {
        this.elemento = elemento;
        dispositivos = new ArrayList<Dispositivo>();
        estadosAnteriores = new ArrayList<Boolean>();
    }

    @Override
    public void executar() {

        dispositivos = elemento.listarDispositivos();
        estadosAnteriores.clear();

        for (Dispositivo dispositivo : dispositivos) {
            estadosAnteriores.add(dispositivo.estaLigado());
        }

        elemento.desligar();
    }

    @Override
    public void desfazer() {

        for (int i = 0; i < dispositivos.size(); i++) {

            if (estadosAnteriores.get(i)) {
                dispositivos.get(i).ligar();
            } else {
                dispositivos.get(i).desligar();
            }
        }
    }

    @Override
    public String descricao() {
        return "Desligar " + elemento.nome();
    }
}