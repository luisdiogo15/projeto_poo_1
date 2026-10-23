import greenfoot.*;

/**
 * Guarda os agentes, a pontuação e as operações comuns aos três níveis.
 * Revisão com apoio de Codex (IA); conversa a incluir no anexo do relatório.
 */
public class MyWorld extends World
{
    private ZIG zig;
    private ZAG zag;
    private int nivelAtual;
    private int pontuacao;
    private int pontuacaoInicial;
    private int pistasRecolhidas;
    private int totalPistas;
    private int pensRecolhidas;
    private int totalPens;
    private int pensIniciais;

    public MyWorld(int nivel, int pontosIniciais, int pensDeEntrada)
    {
        this(nivel, pontosIniciais, pensDeEntrada, 2);
    }

    // Cada nível pode indicar quantas pistas exige.
    public MyWorld(int nivel, int pontosIniciais, int pensDeEntrada, int numeroPistas)
    {
        super(1200, 800, 1);

        nivelAtual = nivel;
        pontuacao = pontosIniciais;
        pontuacaoInicial = pontosIniciais;
        pistasRecolhidas = 0;
        totalPistas = numeroPistas;
        pensRecolhidas = pensDeEntrada;
        pensIniciais = pensDeEntrada;
        totalPens = 2;
        zig = new ZIG();
        zag = new ZAG();

        setActOrder(Agente.class, Botao.class, PlataformaMovel.class);
    }

    @Override
    public void act()
    {
        MusicaFundo.getInstancia().tocar();
        atualizarHUD();
    }

    private void atualizarHUD()
    {
        showText("Vidas ZIG: " + zig.getVidas(), 150, 30);
        showText("Vidas ZAG: " + zag.getVidas(), 1050, 30);
        showText("Pontuação: " + pontuacao, 600, 30);
    }

    // Posiciona os dois jogadores no início do nível.
    public void colocarAgentes(int xZig, int yZig, int xZag, int yZag)
    {
        addObject(zig, xZig, yZig);
        addObject(zag, xZag, yZag);
    }

    // Exige que ambos os agentes estejam junto ao ponto indicado.
    public boolean agentesNaSaida(int x, int y)
    {
        return estaNaSaida(zig, x, y) && estaNaSaida(zag, x, y);
    }

    private boolean estaNaSaida(Agente agente, int x, int y)
    {
        return Math.abs(agente.getX() - x) <= 60
            && Math.abs(agente.getY() - y) <= 5;
    }

    // Passa ao ecrã de conclusão, conservando a pontuação e as pens.
    public void concluirNivel()
    {
        pararSomPorta();
        Greenfoot.setWorld(new WinWorld(nivelAtual, pontuacao, pensRecolhidas));
    }

    // Conta uma pista e atribui os pontos habituais, até ao limite do nível.
    public void recolherPista()
    {
        if (pistasRecolhidas < totalPistas)
        {
            pistasRecolhidas++;
            aumentarPontuacao();
        }
    }

    public boolean temTodasAsPistas()
    {
        return pistasRecolhidas >= totalPistas;
    }

    public void recolherPen()
    {
        if (pensRecolhidas < totalPens)
        {
            pensRecolhidas++;
            aumentarPontuacao();
        }
    }

    public boolean temTodasAsPens()
    {
        return pensRecolhidas >= totalPens;
    }

    // Overloading: a versão sem parâmetros acrescenta os 100 pontos habituais.
    public void aumentarPontuacao()
    {
        aumentarPontuacao(100);
    }

    // A versão com parâmetro permite indicar a quantidade de pontos.
    public void aumentarPontuacao(int pontos)
    {
        pontuacao += pontos;
    }

    // Os níveis podem reescrever estes métodos para ativar os seus mecanismos.
    public boolean existeDistracao()
    {
        return false;
    }

    public boolean deveAbrandarDrone()
    {
        return false;
    }

    public boolean chamarPlataforma()
    {
        return false;
    }

    public void pararSomPorta()
    {
        // Os níveis sem som de distração não precisam de executar uma ação.
    }

    @Override
    public void stopped()
    {
        MusicaFundo.getInstancia().pausar();
        pararSomPorta();
    }

    public int getPistasRecolhidas()
    {
        return pistasRecolhidas;
    }

    public int getTotalPistas()
    {
        return totalPistas;
    }

    public int getPensRecolhidas()
    {
        return pensRecolhidas;
    }

    public int getTotalPens()
    {
        return totalPens;
    }

    public int getPontuacao()
    {
        return pontuacao;
    }

    public int getNivelAtual()
    {
        return nivelAtual;
    }

    public int getPontuacaoInicial()
    {
        return pontuacaoInicial;
    }

    public int getPensIniciais()
    {
        return pensIniciais;
    }

    @Override
    public String toString()
    {
        return "Nível " + nivelAtual + ": " + pontuacao + " pontos";
    }
}
