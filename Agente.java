import greenfoot.*;

public class Agente extends Entidade
{
    private int velocidade = 5;
    private int velocidadeVertical = 0;
    private int gravidade = 1;
    private int forcaSalto = -12;

    private int vidas = 3;
    // Número de ciclos durante os quais não pode receber outro dano.
    private int tempoInvulneravel = 0;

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
            // A gravidade fará o movimento vertical neste ciclo.
            velocidadeVertical = forcaSalto;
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

protected boolean verificarEscada(String teclaCima, String teclaBaixo)
{
    Actor escada = getOneIntersectingObject(Escada.class);

    // Permite começar a descer quando os pés estão no topo da escada.
    if (escada == null && Greenfoot.isKeyDown(teclaBaixo))
    {
        int metadeAltura = getImage().getHeight() / 2;
        escada = getOneObjectAtOffset(0, metadeAltura + 4, Escada.class);
    }

    if (escada == null)
    {
        return false;
    }

    velocidadeVertical = 0;

    if (Greenfoot.isKeyDown(teclaCima))
    {
        setLocation(getX(), getY() - 4);
    }
    else if (Greenfoot.isKeyDown(teclaBaixo))
    {
        setLocation(getX(), getY() + 4);
    }

    // Na escada, não aplicamos salto nem gravidade.
    return true;
}

protected void verificarDano()
{
    if (tempoInvulneravel > 0)
    {
        tempoInvulneravel--;
    }

    // Deteta tanto o Drone como o Seguranca.
    if (isTouching(Inimigo.class))
    {
        perderVida();
    }
}

    public int getVidas()
    {
        return vidas;
    }

    public void perderVida()
{
    // Evita perder várias vidas seguidas na mesma colisão.
    if (tempoInvulneravel > 0 || vidas <= 0)
    {
        return;
    }

    vidas--;
    tempoInvulneravel = 60;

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