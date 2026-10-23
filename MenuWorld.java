import greenfoot.*;

/**
 * Apresenta as instruções e permite iniciar o primeiro nível.
 * Revisão com apoio de Codex (IA); conversa a incluir no anexo do relatório.
 */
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
        MusicaFundo.getInstancia().tocar();
        if (Greenfoot.isKeyDown("enter"))
        {
            Greenfoot.setWorld(new Nivel1World());
        }
    }

    @Override
    public void stopped()
    {
        MusicaFundo.getInstancia().pausar();
    }
}
