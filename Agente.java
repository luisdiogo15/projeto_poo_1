import greenfoot.*;

public class Agente extends Entidade
{
    private int velocidade = 5;
    private int velocidadeVertical = 0;
    private int gravidade = 1;
    private int forcaSalto = -14;

    private int vidas = 3;

    protected void andarEsquerda()
    {
        setLocation(getX() - velocidade, getY());
    }

    protected void andarDireita()
    {
        setLocation(getX() + velocidade, getY());
    }

    protected void saltar()
    {
        if (estaNoChao())
        {
            velocidadeVertical = forcaSalto;
            setLocation(getX(), getY() + velocidadeVertical);
        }
    }

protected void aplicarGravidade()
    {
        velocidadeVertical = velocidadeVertical + gravidade;
        
        // Posição Y antiga antes de mover
        int yAntigo = getY();
        
        // Move o agente na vertical
        setLocation(getX(), getY() + velocidadeVertical);

        // Só verifica colisão se estiver a CAIR
        if (velocidadeVertical > 0)
        {
            Actor plataforma = getOneIntersectingObject(Plataforma.class);
            if (plataforma != null)
            {
                int metadeAlturaAgente = getImage().getHeight() / 2;
                int topoPlataforma = plataforma.getY() - (plataforma.getImage().getHeight() / 2);
                
                // Condição mágica: Só aterra se no frame anterior os pés do boneco
                // estavam acima ou ao nível do topo da plataforma!
                if (yAntigo + metadeAlturaAgente <= topoPlataforma + 10)
                {
                    setLocation(getX(), topoPlataforma - metadeAlturaAgente);
                    velocidadeVertical = 0;
                }
            }
        }
    }

    public int getVidas()
    {
        return vidas;
    }

    public void perderVida()
    {
        vidas--;
        if (vidas <= 0)
        {
            Greenfoot.setWorld(new GameOverWorld());
        }
    }

    private boolean estaNoChao()
    {
        int metadeAlturaAgente = getImage().getHeight() / 2;
        Actor plataformaAbaixo = getOneObjectAtOffset(0, metadeAlturaAgente + 2, Plataforma.class);
        
        return plataformaAbaixo != null;
    }
}