import greenfoot.*;

public class PlataformaMovel extends Plataforma
{
    private int xEsquerda = 350;
    private int yEsquerda = 292;

    private int xDireita = 720;
    private int yDireita = 427;

    private int inicioDescida = 570;
    private int velocidade = 3;

    public PlataformaMovel()
    {
        super("plataformavoadora.png", 140, 70);

        // Retira a margem vazia por cima da imagem.
        GreenfootImage imagem = new GreenfootImage(140, 45);
        imagem.drawImage(getImage(), 0, -24);
        setImage(imagem);
    }

    public void act()
    {
        MyWorld mundo = (MyWorld) getWorld();
        int novoX;

        if (mundo.chamarPlataforma())
        {
            novoX = Math.max(xEsquerda, getX() - velocidade);
        }
        else
        {
            novoX = Math.min(xDireita, getX() + velocidade);
        }

        // Passa por cima da base central antes de descer à direita.
        int novoY = yEsquerda;

        if (novoX > inicioDescida)
        {
            novoY += (novoX - inicioDescida) * (yDireita - yEsquerda)
                   / (xDireita - inicioDescida);
        }

        int deslocamentoX = novoX - getX();
        int deslocamentoY = novoY - getY();

        if (deslocamentoX == 0 && deslocamentoY == 0)
        {
            return;
        }

        // Transporta os agentes que estão em cima.
        for (Agente agente : getWorld().getObjects(Agente.class))
        {
            agente.acompanharPlataforma(
                this, deslocamentoX, deslocamentoY);
        }

        setLocation(novoX, novoY);
    }
}