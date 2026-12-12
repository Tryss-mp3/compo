public class AjustarTCom implements Comando {

    private ArCondicionado ar;
    private int novaTemperatura;
    private int temperaturaAnterior;

    public AjustarTCom(ArCondicionado ar, int novaTemperatura) {
        this.ar = ar;
        this.novaTemperatura = novaTemperatura;
    }

    @Override
    public void executar() {

        temperaturaAnterior = ar.getTemperatura();

        ar.setTemperatura(novaTemperatura);
    }

    @Override
    public void desfazer() {
        ar.setTemperatura(temperaturaAnterior);
    }

    @Override
    public String descricao() {
        return "Ajustar temperatura para " + novaTemperatura + " graus";
    }
}
