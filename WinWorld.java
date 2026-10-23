import greenfoot.*;

/**
 * Mostra o resultado do nível e permite avançar ou regressar ao menu.
 * Revisão com apoio de Codex (IA); conversa a incluir no anexo do relatório.
 */
public class WinWorld extends World
{
    private int nivelConcluido;
    private int pontuacao;
    private int pensRecolhidas;
    private GreenfootSound somVitoria;
    private boolean somReproduzido;

    // Prepara a conclusão do nível 1, com zero pontos e zero pens.
    public WinWorld()
    {
        this(1, 0, 0);
    }

    // Guarda o resultado e prepara o ecrã de conclusão do nível indicado.
    public WinWorld(int nivel, int pontos, int pens)
    {
        super(1200, 800, 1);
        nivelConcluido = nivel;
        pontuacao = pontos;
        pensRecolhidas = pens;
        somVitoria = new GreenfootSound("vitoria_final.mp3");
        somReproduzido = false;
        if (nivelConcluido == 3)
        {
            MusicaFundo.getInstancia().parar(); // Dá lugar à vitória final.
        }
        prepararEcra();
    }

    // Escolhe o fundo e apresenta o resultado e a próxima ação.
    private void prepararEcra()
    {
        GreenfootImage fundo;

        if (nivelConcluido == 1)
        {
            fundo = new GreenfootImage("background1conc.png");
        }
        else if (nivelConcluido == 2)
        {
            fundo = new GreenfootImage("nivel2_concluido.png");
        }
        else
        {
            fundo = new GreenfootImage("background_nivel3_final.png");
        }

        fundo.scale(getWidth(), getHeight());
        fundo.setColor(new Color(0, 0, 0, 200));
        fundo.fillRect(140, 25, 920, 245);
        fundo.fillRect(140, 695, 920, 80);
        setBackground(fundo);

        if (nivelConcluido < 3)
        {
            showText("NÍVEL " + nivelConcluido + " CONCLUÍDO!", 600, 65);
        }
        else
        {
            showText("MISSÃO CONCLUÍDA!", 600, 65);
        }
        showText("Pontuação: " + pontuacao, 600, 110);

        if (nivelConcluido == 1)
        {
            showText("Pista 1: O país está prestes a ser destruído.", 600, 175);
            showText("Pista 2: Coleta as pens!", 600, 215);
            showText("Pressiona ENTER para avançar para o Nível 2", 600, 735);
        }
        else if (nivelConcluido == 2)
        {
            showText("Pens recuperadas: " + pensRecolhidas + "/2", 600, 175);
            showText("Os códigos de acesso estão prontos para o nível 3.", 600, 215);
            showText("Pressiona ENTER para avançar para o Nível 3", 600, 735);
        }
        else
        {
            showText("O ataque foi desativado pelos dois agentes!", 600, 175);
            showText("Pressiona ENTER para voltar ao menu", 600, 735);
        }
    }

    // Controla os sons e permite avançar de nível ou voltar ao menu com ENTER.
    @Override
    public void act()
    {
        if (nivelConcluido < 3)
        {
            MusicaFundo.getInstancia().tocar();
        }

        // Só a conclusão do nível 3 toca o som de vitória final.
        if (nivelConcluido == 3 && !somReproduzido)
        {
            somVitoria.play();
            somReproduzido = true;
        }

        if (Greenfoot.isKeyDown("enter"))
        {
            somVitoria.stop();
            if (nivelConcluido == 1)
            {
                Greenfoot.setWorld(new Nivel2World(pontuacao));
            }
            else if (nivelConcluido == 2)
            {
                Greenfoot.setWorld(new Nivel3World(pontuacao, pensRecolhidas));
            }
            else
            {
                Greenfoot.setWorld(new MenuWorld());
            }
        }
    }

    // Pausa a música de fundo e interrompe o som de vitória.
    @Override
    public void stopped()
    {
        if (nivelConcluido < 3)
        {
            MusicaFundo.getInstancia().pausar();
        }
        somVitoria.stop(); // Para também se carregarem em Pause.
    }
}
