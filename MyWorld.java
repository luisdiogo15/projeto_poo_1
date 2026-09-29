import greenfoot.*;

public class MyWorld extends World
{
    public MyWorld()
    {    
        super(1200, 800, 1);
        prepararMundo();
    }

    private void prepararMundo()
    {
        // Fundo do Mundo
        GreenfootImage fundo = new GreenfootImage("fundo.png");
        fundo.scale(1200, 800);
        setBackground(fundo);

        // Agentes
        ZIG zig = new ZIG();
        ZAG zag = new ZAG();

        // Adicionar ao Mundo
        addObject(zig, 250, 600);
        addObject(zag, 450, 600);
    }
}