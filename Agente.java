import greenfoot.*;

public class Agente extends Entidade
{
    private int velocidade;
    private int velocidadeVertical;
    private int gravidade;
    private int forcaSalto;

    private int vidas;
    private int duracaoInvulnerabilidade;
    private long fimInvulnerabilidade;

    // Todos os valores iniciais dos atributos são definidos aqui.
    public Agente(int vidasIniciais)
    {
        velocidade = 5;
        velocidadeVertical = 0;
        gravidade = 1;
        forcaSalto = -12;
        vidas = vidasIniciais;
        duracaoInvulnerabilidade = 1000; // Proteção durante 1,5 segundos.
        fimInvulnerabilidade = 0;
    }

    public void controlar(String esquerda, String direita,
                          String cima, String baixo)
    {
        // O movimento horizontal permite sair da escada.
        if (Greenfoot.isKeyDown(esquerda))
        {
            andarEsquerda();
        }

        if (Greenfoot.isKeyDown(direita))
        {
            andarDireita();
        }

        boolean naEscada = verificarEscada(cima, baixo);

        if (!naEscada)
        {
            if (Greenfoot.isKeyDown(cima))
            {
                saltar();
            }

            aplicarGravidade();
        }

        verificarDano();
    }

    private void andarEsquerda()
    {
        setLocation(getX() - velocidade, getY());
    }

    private void andarDireita()
    {
        setLocation(getX() + velocidade, getY());
    }

    private void saltar()
    {
        if (estaNoChao())
        {
            // A gravidade fará o movimento vertical neste ciclo.
            velocidadeVertical = forcaSalto;
        }
    }

    private void aplicarGravidade()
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

    private boolean verificarEscada(String teclaCima, String teclaBaixo)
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

    private void verificarDano()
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

    public boolean tocaNoPonto(int x, int y)
    {
        int pontoX = x - getX() + getImage().getWidth() / 2;
        int pontoY = y - getY() + getImage().getHeight() / 2;

        if (pontoX < 0 || pontoX >= getImage().getWidth()
            || pontoY < 0 || pontoY >= getImage().getHeight())
        {
            return false;
        }

        // Ignora margens transparentes e mantém a recolha durante o piscar.
        GreenfootImage contacto = new GreenfootImage(getImage());
        contacto.setTransparency(255);
        return contacto.getColorAt(pontoX, pontoY).getAlpha() >= 80;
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
            MyWorld mundo = (MyWorld) getWorld();
            mundo.pararSomPorta();
            Greenfoot.setWorld(new GameOverWorld(
                mundo.getNivelAtual(), mundo.getPontuacaoInicial()
            ));
        }
    }

    private boolean estaNoChao()
    {
        int metadeAlturaAgente = getImage().getHeight() / 2;
        Actor plataformaAbaixo = getOneObjectAtOffset(0, metadeAlturaAgente + 2, Plataforma.class);

        return plataformaAbaixo != null;
    }

    public void acompanharPlataforma(Plataforma plataforma, int deslocamento)
    {
        // Ao saltar, deixa de acompanhar a plataforma.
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
            setLocation(getX() + deslocamento, topo - metadeAltura);
            velocidadeVertical = 0;
        }

    }
}
