import greenfoot.*;

public class Botao extends Entidade
{
    private boolean pressionado;

    public Botao()
    {
        pressionado = false;
        atualizarImagem();
    }

    public void act()
    {
        boolean novoEstado = temAgenteEmCima();

        // Só altera a imagem quando o botão muda de estado.
        if (novoEstado != pressionado)
        {
            pressionado = novoEstado;
            atualizarImagem();
        }
    }

    private boolean temAgenteEmCima()
    {
        int metadeLargura = getImage().getWidth() / 2;
        int metadeAltura = getImage().getHeight() / 2;

        for (Agente agente : getWorld().getObjects(Agente.class))
        {
            int pes = agente.getY() + agente.getImage().getHeight() / 2;

            // Verifica a posição horizontal e a altura dos pés.
            boolean alinhado = agente.getX() >= getX() - metadeLargura
                            && agente.getX() <= getX() + metadeLargura;

            boolean pesNoBotao = pes >= getY() - metadeAltura
                             && pes <= getY() + metadeAltura + 2;

            if (alinhado && pesNoBotao)
            {
                return true;
            }
        }

        return false;
    }

    private void atualizarImagem()
    {
        GreenfootImage imagem;

        if (pressionado)
        {
            imagem = new GreenfootImage("botaoverde.png");
        }
        else
        {
            imagem = new GreenfootImage("botaovermelho.png");
        }

        
        imagem.scale(60, 20);
        setImage(imagem);
    }

    public boolean estaPressionado()
    {
        return pressionado;
    }
}
