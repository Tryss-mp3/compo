import java.util.Stack;

public class Controle {

    private Comando[] botoes;
    private Stack<Comando> desfazer;
    private Stack<Comando> refazer;

    public Controle() {
        botoes = new Comando[6];
        desfazer = new Stack<Comando>();
        refazer = new Stack<Comando>();
    }

    public void definirBotao(int numero, Comando comando) {

        if (numero >= 0 && numero < botoes.length) {
            botoes[numero] = comando;
        }
    }

    public void pressionar(int numero) {

        if (numero < 0 || numero >= botoes.length) {
            System.out.println("Botão inválido!");
            return;
        }

        if (botoes[numero] == null) {
            System.out.println("Botão vazio!");
            return;
        }

        botoes[numero].executar();

        desfazer.push(botoes[numero]);

        refazer.clear();

        System.out.println("Executado: " + botoes[numero].descricao());
    }

    public void desfazer() {

        if (desfazer.empty()) {
            System.out.println("Não tem comandos para desfazer!!!!");
            return;
        }

        Comando comando = desfazer.pop();

        comando.desfazer();

        refazer.push(comando);

        System.out.println("Desfeito: " + comando.descricao());
    }

    public void refazer() {

        if (refazer.empty()) {
            System.out.println("Não tem comandos para refazer!!!!!");
            return;
        }

        Comando comando = refazer.pop();

        comando.executar();

        desfazer.push(comando);

        System.out.println("Refeito: " + comando.descricao());
    }
}
