import greenfoot.*;

public class Pista extends Entidade
{
    public Pista()
    {
        GreenfootImage imagem = new GreenfootImage("pista.png");

        // Define a altura como 40 píxeis, mantendo as proporções.
        int largura = imagem.getWidth() * 40 / imagem.getHeight();
        imagem.scale(largura, 40);

        setImage(imagem);
    }

    public void act()
    {
        if (isTouching(Agente.class))
        {
            MyWorld mundo = (MyWorld) getWorld();

            // Regista a recolha e retira a pista do cenário.
            mundo.recolherPista();
            mundo.removeObject(this);
        }
    }
}