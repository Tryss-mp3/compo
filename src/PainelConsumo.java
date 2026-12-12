public class PainelConsumo implements ObservadorCasa {

    private ElementoCasa casa;

    public PainelConsumo(ElementoCasa casa) {
        this.casa = casa;
    }

    @Override
    public void dispositivoMudou(Dispositivo dispositivo) {
        System.out.println(
                "Painel: consumo total = " + casa.consumoWatts() + " W"
        );
    }
}