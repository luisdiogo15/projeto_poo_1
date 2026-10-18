import greenfoot.*;

public class Agente extends Entidade
{
    private int velocidade = 5;
    private int velocidadeVertical = 0;
    private int gravidade = 1;
    private int forcaSalto = -12;

    private int vidas = 3;
    // Tempo em milissegundos: 2500 corresponde a 2,5 segundos.
    private int duracaoInvulnerabilidade = 2500;
    private long fimInvulnerabilidade = 0;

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
        int metadeAltura = getImage().getHeight() / 2;
        int pesAntes = getY() + metadeAltura;

        velocidadeVertical += gravidade;

        int novoY = getY() + velocidadeVertical;
        int pesDepois = novoY + metadeAltura;

        if (velocidadeVertical > 0)
        {
            // Verifica todas as plataformas.
            for (Plataforma plataforma : getWorld().getObjects(Plataforma.class))
            {
                int topo = plataforma.getY()
                         - plataforma.getImage().getHeight() / 2;

                int esquerda = plataforma.getX()
                             - plataforma.getImage().getWidth() / 2;

                int direita = plataforma.getX()
                            + plataforma.getImage().getWidth() / 2;

                boolean sobrePlataforma = getX() >= esquerda
                                       && getX() <= direita;

                boolean atravessouTopo = pesAntes <= topo
                                     && pesDepois >= topo;

                if (sobrePlataforma && atravessouTopo)
                {
                    // Aterra na primeira superfície atravessada ao cair.
                    novoY = Math.min(novoY, topo - metadeAltura);
                    velocidadeVertical = 0;
                }
            }
        }

        setLocation(getX(), novoY);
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
        long tempoRestante = fimInvulnerabilidade - System.currentTimeMillis();

        if (tempoRestante > 0)
        {
            // Alterna a transparência a cada 150 milissegundos.
            if ((tempoRestante / 150) % 2 == 0)
            {
                getImage().setTransparency(60);
            }
            else
            {
                getImage().setTransparency(255);
            }

            return; // Enquanto pisca, não recebe outro dano.
        }

        getImage().setTransparency(255);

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
        long agora = System.currentTimeMillis();

        // Ignora novos danos enquanto estiver protegido.
        if (agora < fimInvulnerabilidade || vidas <= 0)
        {
            return;
        }

        vidas--;

        // Inicia a proteção e o efeito visual imediatamente.
        fimInvulnerabilidade = agora + duracaoInvulnerabilidade;
        getImage().setTransparency(60);

        if (vidas <= 0)
        {
            ((MyWorld) getWorld()).pararSomPorta();
            Greenfoot.setWorld(new GameOverWorld());
        }
    }

    private boolean estaNoChao()
    {
        int metadeAlturaAgente = getImage().getHeight() / 2;
        Actor plataformaAbaixo = getOneObjectAtOffset(0, metadeAlturaAgente + 2, Plataforma.class);
        
        return plataformaAbaixo != null;
    }
    
    public void acompanharPlataforma(
    Plataforma plataforma, int deslocamentoX, int deslocamentoY)
    {
        // Ao saltar, o agente deixa de acompanhar a plataforma.
        if (velocidadeVertical < 0)
        {
            return;
        }

        int metadeAltura = getImage().getHeight() / 2;
        int pes = getY() + metadeAltura;

        int topo = plataforma.getY()
                     - plataforma.getImage().getHeight() / 2;

        int esquerda = plataforma.getX()
                     - plataforma.getImage().getWidth() / 2;

        int direita = plataforma.getX()
                    + plataforma.getImage().getWidth() / 2;

        boolean emCima = getX() >= esquerda
                  && getX() <= direita
                  && Math.abs(pes - topo) <= 1;

        if (emCima)
        {
            setLocation(
                getX() + deslocamentoX,
                topo + deslocamentoY - metadeAltura);

            velocidadeVertical = 0;
        }
        else if (deslocamentoY < 0
              && getX() >= esquerda + deslocamentoX
              && getX() <= direita + deslocamentoX
              && pes >= topo + deslocamentoY
              && pes < topo)
        {
            // Permite aterrar quando a plataforma sobe até aos pés.
            setLocation(getX(), topo + deslocamentoY - metadeAltura);
            velocidadeVertical = 0;
        }
    }
}