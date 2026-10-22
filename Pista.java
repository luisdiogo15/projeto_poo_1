import greenfoot.*;

/**
 * Representa uma pista que conta para o objetivo do primeiro nível.
 * Revisão com apoio de Codex (IA); conversa a incluir no anexo do relatório.
 */
public class Pista extends Entidade
{
    public Pista()
    {
        GreenfootImage imagem = new GreenfootImage("pista.png");

        int largura = imagem.getWidth() * 40 / imagem.getHeight();
        imagem.scale(largura, 40);

        setImage(imagem);
    }

    @Override
    public void act()
    {
        for (Agente agente : getWorld().getObjects(Agente.class))
        {
            if (agente.tocaNoPonto(getX(), getY()))
            {
                MyWorld mundo = (MyWorld) getWorld();

                mundo.recolherPista();
                mundo.removeObject(this);

                return; // Impede que a mesma pista conte duas vezes.
            }
        }
    }
}
