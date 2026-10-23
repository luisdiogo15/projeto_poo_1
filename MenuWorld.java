import greenfoot.*;

public class MenuWorld extends World
{
    public MenuWorld()
    {    
        super(1200, 800, 1);
        prepararMenu(); // chamar o método para configurar
    }

    private void prepararMenu()
    {
        // Fundo do Menu
        GreenfootImage fundo = new GreenfootImage("menuimage.png");
        fundo.scale(1200, 800);
        setBackground(fundo);

        // Título 
        showText("ZIG & ZAG: OPERAÇÃO ESPIÃO", 680, 120);

        // Instruções 
        showText("INSTRUÇÕES DE CONTROLO:", 680, 170);
        showText("ZIG: [A] Esquerda | [D] Direita | [W] Saltar", 680, 205);
        showText("ZAG: [Seta Esq] Esquerda | [Seta Dir] Direita | [Seta Cima] Saltar", 680, 235);
        // Pressiona ENTER bem posicionado no céu/centro para ficar limpo e visível
        showText("DICA: Coleta as pistas e foge pela porta sem seres apanhado pelos guardas!", 680, 280);
        showText("Pressiona [ENTER] para Iniciar o Nível 1", 680, 340);
    }

    @Override
    public void act()
    {
        MusicaFundo.getInstancia().tocar(); // garante que a música de fundo está a tocar no menu 
        if (Greenfoot.isKeyDown("enter"))  // verificar se o jogador carregou no enter
        {
            Greenfoot.setWorld(new Nivel1World());  // se sim mudamos o mundo para o iniciar o nivel 1
        }
    }

    @Override
    public void stopped()
    {
        MusicaFundo.getInstancia().pausar();  // pausar musica se carregar no pause
    }
}
