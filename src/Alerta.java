public class Alerta implements ObservadorCasa {

    private ElementoCasa casa;
    private double limite;
    private boolean acimaLimite = false;

    public Alerta(ElementoCasa casa, double limite) {
        this.casa = casa;
        this.limite = limite;
    }

    @Override
    public void dispositivoMudou(Dispositivo d) {

        double consumo = casa.consumoWatts();

        if (consumo > limite && !acimaLimite) {
            System.out.println(
                    "ALERTA: consumo acima de " + limite + "W!!!"
            );

            acimaLimite = true;
        }

        if (consumo <= limite) {
            acimaLimite = false;
        }
    }
}
