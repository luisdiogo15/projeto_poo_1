import greenfoot.*;

/**
 * Mostra a derrota e permite reiniciar o nível com os dados de entrada.
 * Revisão com apoio de Codex (IA); conversa a incluir no anexo do relatório.
 */
public class GameOverWorld extends World
{
    private int nivel;
    private int pontuacaoInicial;
    private int pensIniciais;

    public GameOverWorld()
    {
        this(1, 0, 0);
    }

    public GameOverWorld(int nivel, int pontosIniciais)
    {
        this(nivel, pontosIniciais, 0);
    }

    public GameOverWorld(int nivel, int pontosIniciais, int pensDeEntrada)
    {
        super(1200, 800, 1);
        pensIniciais = pensDeEntrada;
        this.nivel = nivel;
        pontuacaoInicial = pontosIniciais;
        prepararEcra();
    }

    private void prepararEcra()
    {
        GreenfootImage fundo = new GreenfootImage("fundoperder.png");
        fundo.scale(getWidth(), getHeight());
        setBackground(fundo);

        showText("GAME OVER", 600, 350);
        showText("A missão falhou! Os espiões foram capturados.", 600, 420);
        showText("Pressiona R para reiniciar o Nível " + nivel, 600, 520);
    }

    @Override
    public void act()
    {
        if (Greenfoot.isKeyDown("r"))
        {
            // Recomeça o nível com os pontos que existiam à entrada.
            if (nivel == 1)
            {
                Greenfoot.setWorld(new Nivel1World(pontuacaoInicial));
            }
            else if (nivel == 2)
            {
                Greenfoot.setWorld(new Nivel2World(pontuacaoInicial));
            }
            else
            {
                Greenfoot.setWorld(new Nivel3World(pontuacaoInicial, pensIniciais));
            }
        }
    }
}
