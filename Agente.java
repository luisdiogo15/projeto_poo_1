import greenfoot.*;

public class Agente extends Entidade
{
    private int velocidade = 5;
    private int velocidadeVertical = 0;
    private int gravidade = 1;
    private int forcaSalto = -12;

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
                
                // Condição para aterrar apenas vindo de cima
                if (yAntigo + metadeAlturaAgente <= topoPlataforma + 10)
                {
                    setLocation(getX(), topoPlataforma - metadeAlturaAgente);
                    velocidadeVertical = 0;
                }
            }
        }
    }

    protected void verificarEscada(String teclaCima, String teclaBaixo)
    {
        // Verifica se está a tocar na classe Escada
        if (isTouching(Escada.class))
        {
            if (Greenfoot.isKeyDown(teclaCima))
            {
                velocidadeVertical = 0; // Anula a gravidade a subir
                setLocation(getX(), getY() - 4); // Sobe na vertical
            }
            else if (Greenfoot.isKeyDown(teclaBaixo))
            {
                velocidadeVertical = 0;
                setLocation(getX(), getY() + 4); // Desce na vertical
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