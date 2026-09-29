import greenfoot.*;

public class WinWorld extends World
{
    public WinWorld()
    {    
        super(1200, 800, 1);
        prepararEcra();
    }

    private void prepararEcra()
    {
        showText("NÍVEL 1 CONCLUÍDO!", 600, 350);
        showText("Excelente trabalho, Agentes ZIG e ZAG!", 600, 420);
        showText("Pressiona [ENTER] para Avançar para o Nível 2", 600, 520);
    }

    public void act()
    {
        if (Greenfoot.isKeyDown("enter"))
        {
            // Quando criarem a classe do Nível 2, mudem para:
            // Greenfoot.setWorld(new Nivel2World());
            Greenfoot.setWorld(new MyWorld());
        }
    }
}
