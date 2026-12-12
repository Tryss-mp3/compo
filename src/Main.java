import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        System.out.println("-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-");
        System.out.println("       EM BUSCA DA CASA AUTOMÁTICA      ");
        System.out.println("-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-");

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
        ArCondicionado ar = new ArCondicionado("Ar do quarto");

        sala.adicionar(lampadaSala);
        sala.adicionar(tvSala);

        cozinha.adicionar(lampadaCozinha);

        quarto.adicionar(lampadaQuarto);
        quarto.adicionar(ar);

        terreo.adicionar(sala);
        terreo.adicionar(cozinha);

        andarSuperior.adicionar(quarto);

        casa.adicionar(terreo);
        casa.adicionar(andarSuperior);

        System.out.println("\n1. ESTRUTURA DA CASA\n");

        casa.exibir(0);

        System.out.println("\nConsumo inicial: " + casa.consumoWatts() + " W");

        System.out.println("\n2. Teste do COMPOSITE");

        System.out.println("\nLigando a casa inteira...");
        casa.ligar();

        System.out.println("Consumo com tudo ligado: " + casa.consumoWatts() + " W");

        System.out.println("\nDesligando a sala...");
        sala.desligar();

        System.out.println("Consumo depois de desligar a sala: "
                + casa.consumoWatts() + " W");

        System.out.println("\nDesligando a casa inteira...");
        casa.desligar();

        System.out.println("Consumo depois de desligar tudo: "
                + casa.consumoWatts() + " W");

        System.out.println("\n3. Teste do OBSERVER");

        PainelConsumo painel = new PainelConsumo(casa);
        LogEventos log = new LogEventos();
        Alerta alerta = new Alerta(casa, 1000);

        casa.inscreverEmTodos(painel);
        casa.inscreverEmTodos(log);
        casa.inscreverEmTodos(alerta);

        System.out.println("\nLigando a sala...");
        sala.ligar();

        System.out.println("\nLigando o quarto...");
        quarto.ligar();

        System.out.println("\nDesligando o quarto...");
        quarto.desligar();

        System.out.println("\nConsumo atual: " + casa.consumoWatts() + " W");

        System.out.println("\n4. Teste do COMMAND");

        Controle controle = new Controle();

        controle.definirBotao(0, new LigarCom(sala));
        controle.definirBotao(1, new LigarCom(lampadaCozinha));
        controle.definirBotao(3, new AjustarTCom(ar, 18));

        List<Comando> comandosBoaNoite = new ArrayList<Comando>();

        comandosBoaNoite.add(new DesligarCom(terreo));
        comandosBoaNoite.add(new DesligarCom(lampadaQuarto));
        comandosBoaNoite.add(new AjustarTCom(ar, 22));
        comandosBoaNoite.add(new LigarCom(ar));

        MacroCom boaNoite = new MacroCom("Boa noite", comandosBoaNoite);

        controle.definirBotao(2, boaNoite);

        System.out.println("\nDesligando tudo antes dos testes...");
        casa.desligar();

        System.out.println("Consumo atual: " + casa.consumoWatts() + " W");

        System.out.println("\nPressionando botão 0: Ligar sala");
        controle.pressionar(0);

        System.out.println("Consumo: " + casa.consumoWatts() + " W");

        System.out.println("\nPressionando botão 1: Ligar cozinha");
        controle.pressionar(1);

        System.out.println("Consumo: " + casa.consumoWatts() + " W");

        System.out.println("\nPressionando botão 2: Macro Boa noite");
        controle.pressionar(2);

        System.out.println("Consumo: " + casa.consumoWatts() + " W");
        System.out.println("Temperatura do ar: " + ar.getTemperatura() + " graus");

        System.out.println("\n5. Teste do DESFAZER");

        System.out.println("\nDesfazendo a macro...");
        controle.desfazer();

        System.out.println("Consumo: " + casa.consumoWatts() + " W");
        System.out.println("Temperatura do ar: " + ar.getTemperatura() + " graus");

        System.out.println("\n6. Teste do REFAZER");

        System.out.println("\nRefazendo a macro...");
        controle.refazer();

        System.out.println("Consumo: " + casa.consumoWatts() + " W");
        System.out.println("Temperatura do ar: " + ar.getTemperatura() + " graus");

        System.out.println("\n7. TESTE DE AJUSTE DE TEMPERATURA");

        System.out.println("\nPressionando botão 3: Ajustar ar para 18 graus");
        controle.pressionar(3);

        System.out.println("Temperatura do ar: " + ar.getTemperatura() + " graus");

        System.out.println("\nTentando refazer depois de um novo comando...");
        controle.refazer();

        System.out.println("\n8. DESFAZENDO OS COMANDOS");

        System.out.println("\nDesfazendo ajuste de temperatura...");
        controle.desfazer();

        System.out.println("Temperatura do ar: " + ar.getTemperatura() + " graus");

        System.out.println("\nDesfazendo macro...");
        controle.desfazer();

        System.out.println("Consumo: " + casa.consumoWatts() + " W");

        System.out.println("\nDesfazendo comando da cozinha...");
        controle.desfazer();

        System.out.println("Consumo: " + casa.consumoWatts() + " W");

        System.out.println("\nDesfazendo comando da sala...");
        controle.desfazer();

        System.out.println("Consumo: " + casa.consumoWatts() + " W");

        System.out.println("\nTentando desfazer sem comandos...");
        controle.desfazer();

        System.out.println("\n9. Teste das VERIFICAÇÕES");

        System.out.println("\nTentando pressionar um botão inválido...");
        controle.pressionar(8);

        System.out.println("\nTentando pressionar um botão vazio...");
        controle.pressionar(5);

        System.out.println("\n10. ESTADO FINAL DA CASA\n");

        casa.exibir(0);

        System.out.println("\nConsumo final: " + casa.consumoWatts() + " W");

        System.out.println("\nTemperatura do ar: " + ar.getTemperatura() + " graus");

        System.out.println("\n11. REGISTRO DE EVENTOS:");

        log.imprimir();

    }
}