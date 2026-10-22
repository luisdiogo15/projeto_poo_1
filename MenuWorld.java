import greenfoot.*;

public class MenuWorld extends World
{
    public MenuWorld()
    {    
        super(1200, 800, 1);
        prepararMenu();
    }

    private void prepararMenu()
    {
        // Fundo do Menu
        GreenfootImage fundo = new GreenfootImage("menuimage.png");
        fundo.scale(1200, 800);
        setBackground(fundo);

        // Título mais para cima e deslocado para a direita
        showText("ZIG & ZAG: OPERAÇÃO ESPIÃO", 680, 120);

        // Instruções alinhadas na zona central/direita
        showText("INSTRUÇÕES DE CONTROLO:", 680, 220);
        showText("ZIG: [A] Esquerda | [D] Direita | [W] Saltar", 680, 270);
        showText("ZAG: [Seta Esq] Esquerda | [Seta Dir] Direita | [Seta Cima] Saltar", 450, 310);
        // Pressiona ENTER bem posicionado no céu/centro para ficar limpo e visível
        showText("Coleta as pistas e foge pela porta sem seres apanhado pelos guardas!", 680, 310);
        showText("Pressiona [ENTER] para Iniciar o Nível 1", 680, 450);
    }

    public void act()
    {
        if (Greenfoot.isKeyDown("enter"))
        {
            Greenfoot.setWorld(new MyWorld());
        }
    }
}
