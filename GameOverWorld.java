import greenfoot.*;

public class GameOverWorld extends World
{
    public GameOverWorld()
    {    
        super(1200, 800, 1);
        prepararEcra();
    }

    private void prepararEcra()
    {
        // Carrega a imagem e ajusta-a ao tamanho do mundo.
        GreenfootImage fundo = new GreenfootImage("fundoperder.png");
        fundo.scale(getWidth(), getHeight());
        setBackground(fundo);

        showText("GAME OVER", 600, 350);
        showText("A missão falhou! Os espiões foram capturados.", 600, 420);
        showText("Pressiona [R] para Reiniciar o Nível", 600, 520);
    }

    public void act()
    {
        if (Greenfoot.isKeyDown("r"))
        {
            Greenfoot.setWorld(new MyWorld());
        }
    }
}
