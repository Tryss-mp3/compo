public class Main {

    public static void main(String[] args) {

        Grupo casa = new Grupo("Casa");
        Grupo terreo = new Grupo("Térreo");
        Grupo andarSuperior = new Grupo("Andar superior");

        Grupo sala = new Grupo("Sala");
        Grupo cozinha = new Grupo("Cozinha");
        Grupo quarto = new Grupo("Quarto");

        Lampada lampadaSala = new Lampada("Lâmpada da sala");
        TV tvSala = new TV("TV da sala");

        Lampada lampadaCozinha = new Lampada("Lâmpada da cozinha");

        Lampada lampadaQuarto = new Lampada("Lâmpada do quarto");
        ArCondicionado arQuarto = new ArCondicionado("Ar do quarto");

        sala.adicionar(lampadaSala);
        sala.adicionar(tvSala);

        cozinha.adicionar(lampadaCozinha);

        quarto.adicionar(lampadaQuarto);
        quarto.adicionar(arQuarto);

        terreo.adicionar(sala);
        terreo.adicionar(cozinha);

        andarSuperior.adicionar(quarto);

        casa.adicionar(terreo);
        casa.adicionar(andarSuperior);

        PainelConsumo painel = new PainelConsumo(casa);
        LogEventos log = new LogEventos();
        Alerta alerta = new Alerta(casa, 1000);

        casa.inscreverEmTodos(painel);
        casa.inscreverEmTodos(log);
        casa.inscreverEmTodos(alerta);

        System.out.println("Consumo inicial: " + casa.consumoWatts() + " W");

        System.out.println("\nLigana sala:");
        sala.ligar();

        System.out.println("\nLigano quarto:");
        quarto.ligar();

        System.out.println("\nConsumo final: " + casa.consumoWatts() + " W");

        log.imprimir();
    }
}