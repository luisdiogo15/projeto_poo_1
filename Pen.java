import greenfoot.*;

public class Pen extends Entidade
{
    public Pen() // construtor da classe Pen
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
                MyWorld mundo = (MyWorld) getWorld(); // obtém a referência ao mundo atual do jogo
                mundo.recolherPen(); // incrementa a contagem de pens recolhidas no mundo
                mundo.removeObject(this); // remove o objeto pen do cenário depois de ser apanhado
                return;
            }
        }
    }
}
