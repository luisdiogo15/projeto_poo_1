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
        super(1200, 800, 1);

        nivelAtual = nivel;
        pontuacao = pontosIniciais;
        pontuacaoInicial = pontosIniciais;
        pistasRecolhidas = 0;
        totalPistas = 2;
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

<<<<<<< HEAD
    // Conta uma pen e atribui os pontos habituais, até ao limite do nível.
=======
    
    
    public boolean existeDistracao()
    {
        return nivelAtual == 1 && botaoGuardas.estaPressionado();
    }

    public boolean deveAbrandarDrone()
    {   
        return nivelAtual == 1 && botaoDrone.estaPressionado();
    }

    public boolean chamarPlataforma()
    {
        // Os dois botões inferiores ficam destinados à plataforma móvel.
        return nivelAtual == 1 && (botaoEsquerdo.estaPressionado()
                               || botaoDireito.estaPressionado());
    }

public void act()
    {
        atualizarHUD();
        atualizarSomPorta();

        if (nivelAtual == 2)
        {
            showText("Nível 2: recolham as duas pens e desçam à porta central.",
                     600, 65);
        }
        else if (nivelAtual == 1 && temTodasAsPistas())
        {
            // Mensagem que aparece no Nível 1 quando apanham as duas pistas
            showText("Pistas recolhidas! Foge pela porta superior esquerda!", 600, 65);
        }
        else if (existeDistracao())
        {
            showText("Distração ativa", 600, 65);
        }
        else
        {
            showText("", 600, 65);
        }

        verificarVitoria();
    }
       
    
    private boolean estaNaSaida(Agente agente)
    {
        if (nivelAtual == 1)
        {
            return Math.abs(agente.getX() - 110) <= 60
                && Math.abs(agente.getY() - 220) <= 5;
        }

        // Porta central no piso inferior do nível 2.
        return Math.abs(agente.getX() - 600) <= 60
            && Math.abs(agente.getY() - 673) <= 5;
    }

    private void verificarVitoria()
    {
        boolean objetivoCumprido;

        if (nivelAtual == 1)
        {
            objetivoCumprido = temTodasAsPistas();
        }
        else
        {
            objetivoCumprido = temTodasAsPens();
        }

        if (objetivoCumprido && estaNaSaida(zig) && estaNaSaida(zag))
        {
            pararSomPorta();
            Greenfoot.setWorld(new WinWorld(nivelAtual, pontuacao, pensRecolhidas));
        }
    }
    
    
    
    private void atualizarHUD()
    {
        if (zig != null && zag != null)
        {
            showText("Vidas ZIG: " + zig.getVidas(), 150, 30);
            showText("Vidas ZAG: " + zag.getVidas(), 1050, 30);
            showText("Pontuação: " + pontuacao, 600, 30);
        }

        if (nivelAtual == 1)
        {
            showText("Pistas: " + pistasRecolhidas + "/" + totalPistas, 600, 100);
        }
        else
        {
            showText("Pens: " + pensRecolhidas + "/" + totalPens, 600, 100);
        }
    }

>>>>>>> 10edc41470e46a35993a23f1bfc0d9ec0d655235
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
