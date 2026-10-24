import greenfoot.*;


public class Pen extends Entidade
{
<<<<<<< HEAD
    // Carrega a imagem da pen e ajusta-a sem alterar as proporções.
    public Pen()
=======
    public Pen() // construtor da classe Pen 
>>>>>>> 91e474279f3a60ed9d0e41a78e24ae72f5b4ebc4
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
