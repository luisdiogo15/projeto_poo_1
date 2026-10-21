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
        GreenfootImage fundo = new GreenfootImage("background1conc.png");
        fundo.scale(getWidth(), getHeight());
        setBackground(fundo);
        
        
        showText("NÍVEL 1 CONCLUÍDO!", 600, 65);
        showText("Excelente trabalho, Agentes ZIG e ZAG!", 600, 110);

        // Resumo das duas pistas recolhidas neste nível.
        showText("Pista 1: O país está prestes a ser destruído.", 600, 175);
        showText("Pista 2: Não percas tempo, desativa o ataque nos computadores!", 600, 215);

        showText("Pressiona [ENTER] para avançar para o Nível 2", 600, 740);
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
