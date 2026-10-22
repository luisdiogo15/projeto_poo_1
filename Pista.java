import greenfoot.*;

public class Pista extends Entidade
{
    public Pista()
    {
        GreenfootImage imagem = new GreenfootImage("pista.png");

        int largura = imagem.getWidth() * 40 / imagem.getHeight();
        imagem.scale(largura, 40);

        setImage(imagem);
    }

    public void act()
    {
        for (Agente agente : getWorld().getObjects(Agente.class))
        {
            if (tocouNaPista(agente))
            {
                MyWorld mundo = (MyWorld) getWorld();

                mundo.recolherPista();
                mundo.removeObject(this);

                return; // Impede que a mesma pista conte duas vezes.
            }
        }
    }

    private boolean tocouNaPista(Agente agente)
    {
        GreenfootImage imagemAgente = agente.getImage();

        // Posição do centro da pista dentro da imagem do agente.
        int pontoX = getX() - agente.getX()
                   + imagemAgente.getWidth() / 2;

        int pontoY = getY() - agente.getY()
                   + imagemAgente.getHeight() / 2;

        if (pontoX < 0 || pontoX >= imagemAgente.getWidth()
            || pontoY < 0 || pontoY >= imagemAgente.getHeight())
        {
            return false;
        }

        // Verifica o contacto sem alterar o efeito de piscar.
        GreenfootImage contacto = new GreenfootImage(imagemAgente);
        contacto.setTransparency(255);

        // Só aceita contacto numa parte visível do agente.
        return contacto.getColorAt(pontoX, pontoY).getAlpha() >= 80;
    }
}

