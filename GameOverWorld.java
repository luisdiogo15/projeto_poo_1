import greenfoot.*;

public class GameOverWorld extends World
{
    private int nivel;
    private int pontuacaoInicial;

    public GameOverWorld()
    {
        this(1, 0);
    }

    public GameOverWorld(int nivel, int pontosIniciais)
    {
        super(1200, 800, 1);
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

    public void act()
    {
        if (Greenfoot.isKeyDown("r"))
        {
            // Recomeça o nível com os pontos que existiam à entrada.
            Greenfoot.setWorld(new MyWorld(nivel, pontuacaoInicial));
        }
    }
}
