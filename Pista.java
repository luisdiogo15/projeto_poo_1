import greenfoot.*;

public class Pista extends Entidade
{
    public Pista() // Construtor da classe Pista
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
                MyWorld mundo = (MyWorld) getWorld(); // obtém a referência ao mundo atual do jogo

                mundo.recolherPista(); // incrementa a contagem de pistas recolhidas no mundo
                mundo.removeObject(this); // remove o objeto pista do cenário após ser apanhado

                return; // impede que a mesma pista conte duas vezes
            }
        }
    }
}
