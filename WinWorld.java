import greenfoot.*;

public class WinWorld extends World
{
    private int nivelConcluido;
    private int pontuacao;
    private int pensRecolhidas;

    public WinWorld()
    {
        this(1, 0, 0);
    }

    public WinWorld(int nivel, int pontos, int pens)
    {
        super(1200, 800, 1);
        nivelConcluido = nivel;
        pontuacao = pontos;
        pensRecolhidas = pens;
        prepararEcra();
    }

    private void prepararEcra()
    {
        GreenfootImage fundo;

        if (nivelConcluido == 1)
        {
            fundo = new GreenfootImage("background1conc.png");
        }
        else
        {
            fundo = new GreenfootImage("fundo_nivel2.png");
        }

        fundo.scale(getWidth(), getHeight());
        fundo.setColor(new Color(0, 0, 0, 200));
        fundo.fillRect(140, 25, 920, 245);
        fundo.fillRect(140, 695, 920, 80);
        setBackground(fundo);

        showText("NÍVEL " + nivelConcluido + " CONCLUÍDO!", 600, 65);
        showText("Pontuação: " + pontuacao, 600, 110);

        if (nivelConcluido == 1)
        {
            showText("Pista 1: O país está prestes a ser destruído.", 600, 175);
            showText("Pista 2: Coleta as pens!", 600, 215);
            showText("Pressiona ENTER para avançar para o Nível 2", 600, 735);
        }
        else
        {
            showText("Pens recuperadas: " + pensRecolhidas + "/2", 600, 175);
            showText("Os códigos de acesso estão prontos para o nível 3.", 600, 215);
            showText("O nível 3 será acrescentado na próxima etapa.", 600, 720);
            showText("Pressiona M para voltar ao menu", 600, 752);
        }
    }

    public void act()
    {
        if (nivelConcluido == 1 && Greenfoot.isKeyDown("enter"))
        {
            Greenfoot.setWorld(new MyWorld(2, pontuacao));
        }
        else if (nivelConcluido == 2 && Greenfoot.isKeyDown("m"))
        {
            Greenfoot.setWorld(new MenuWorld());
        }
    }
}
