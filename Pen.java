import greenfoot.*;

/**
 * Representa uma pen que pode ser recolhida pelos agentes.
 * Revisão com apoio de Codex (IA); conversa a incluir no anexo do relatório.
 */
public class Pen extends Entidade
{
    // Carrega a imagem da pen e ajusta-a sem alterar as proporções.
    public Pen()
    {
        GreenfootImage imagem = new GreenfootImage("pen.png");

        // Mantém as proporções e define a altura como 34 píxeis.
        int largura = imagem.getWidth() * 34 / imagem.getHeight();
        imagem.scale(largura, 34);

        setImage(imagem);
    }
    
    // Conta a pen, atribui pontos e remove-a quando um agente lhe toca.
    @Override
    public void act()
    {
        for (Agente agente : getWorld().getObjects(Agente.class))
        {
            if (agente.tocaNoPonto(getX(), getY()))
            {
                MyWorld mundo = (MyWorld) getWorld();
                mundo.recolherPen();
                mundo.removeObject(this);
                return;
            }
        }
    }
}
