import greenfoot.*;

/**
 * Representa uma pista que conta para o objetivo do nível atual.
 * Revisão com apoio de Codex (IA); conversa a incluir no anexo do relatório.
 */
public class Pista extends Entidade
{
    // Carrega a imagem da pista e define a altura de apresentação.
    public Pista()
    {
        GreenfootImage imagem = new GreenfootImage("pista.png");

        int largura = imagem.getWidth() * 40 / imagem.getHeight();
        imagem.scale(largura, 40);

        setImage(imagem);
    }

    // Conta a pista, atribui pontos e remove-a quando um agente lhe toca.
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
