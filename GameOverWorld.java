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
