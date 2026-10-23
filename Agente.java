import greenfoot.*;

/**
 * Reúne o movimento, as escadas, a gravidade e as vidas dos jogadores.
 * Revisão com apoio de Codex (IA); conversa a incluir no anexo do relatório.
 */
public class Agente extends Entidade
{
    private int velocidade;
    private int velocidadeVertical;
    private int gravidade;
    private int forcaSalto;

    private int vidas;
    private int duracaoInvulnerabilidade;
    private long fimInvulnerabilidade;

    // Define o movimento, as vidas iniciais e o tempo de proteção após dano.
    public Agente(int vidasIniciais)
    {
        velocidade = 5;
        velocidadeVertical = 0;
        gravidade = 1;
        forcaSalto = -12;
        vidas = vidasIniciais;
        duracaoInvulnerabilidade = 1000; // Proteção durante 1 segundo.
        fimInvulnerabilidade = 0;
    }

    // Recebe as quatro teclas do jogador e coordena o seu movimento.
    public void controlar(String esquerda, String direita,
                          String cima, String baixo)
    {
        int xAntes = getX();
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

        atualizarImagemMovimento(getX() - xAntes);
        verificarDano();
    }

    // Desloca o agente para a esquerda, mantendo a altura.
    private void andarEsquerda()
    {
        setLocation(getX() - velocidade, getY());
    }

    // Desloca o agente para a direita, mantendo a altura.
    private void andarDireita()
    {
        setLocation(getX() + velocidade, getY());
    }

    // Inicia o salto apenas quando o agente está apoiado numa plataforma.
    private void saltar()
    {
        if (estaNoChao())
        {
            // Uma velocidade vertical negativa faz o agente subir.
            velocidadeVertical = forcaSalto;
        }
    }

    // Atualiza a queda e impede que os pés atravessem as plataformas.
    private void aplicarGravidade()
    {
        int metadeAltura = getImage().getHeight() / 2;
        int pesAntes = getY() + metadeAltura;

        velocidadeVertical += gravidade;

        int novoY = getY() + velocidadeVertical;
        int pesDepois = novoY + metadeAltura;

        if (velocidadeVertical > 0)
        {
            // Compara a posição dos pés antes e depois da queda para detetar a aterragem.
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

    // Permite subir ou descer e indica se o agente está numa escada.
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

    // Controla o piscar e verifica o contacto com inimigos perigosos.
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

        for (Inimigo inimigo : getIntersectingObjects(Inimigo.class))
        {
            // Um robô desligado continua no cenário, mas não tira vidas.
            if (inimigo.podeCausarDano())
            {
                perderVida();
                return;
            }
        }
    }

    public int getVidas()
    {
        return vidas;
    }

    // Apresenta o nome do agente e as vidas que lhe restam.
    @Override
    public String toString()
    {
        return super.toString() + " com " + vidas + " vidas";
    }

    // Retira uma vida se a proteção já terminou e trata a derrota.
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
                mundo.getNivelAtual(), mundo.getPontuacaoInicial(), mundo.getPensIniciais()
            ));
        }
    }

    // Procura uma plataforma imediatamente abaixo dos pés.
    private boolean estaNoChao()
    {
        int metadeAlturaAgente = getImage().getHeight() / 2;
        Actor plataformaAbaixo = getOneObjectAtOffset(0, metadeAlturaAgente + 2, Plataforma.class);

        return plataformaAbaixo != null;
    }

    // Transporta o agente apenas quando está apoiado nesta plataforma.
    public void acompanharPlataforma(Plataforma plataforma, int deslocamento)
    {
        // Mantém o transporte horizontal usado no nível 1.
        acompanharPlataforma(plataforma, deslocamento, 0);
    }

    // Sobrecarga: esta versão permite transportar também na vertical.
    public void acompanharPlataforma(Plataforma plataforma,
                                    int deslocamentoX, int deslocamentoY)
    {
        // Um agente que está a saltar deixa de acompanhar a plataforma.
        if (velocidadeVertical < 0)
        {
            return;
        }

        int metadeAltura = getImage().getHeight() / 2;
        int pes = getY() + metadeAltura;
        int topo = plataforma.getY() - plataforma.getImage().getHeight() / 2;
        int esquerda = plataforma.getX() - plataforma.getImage().getWidth() / 2;
        int direita = plataforma.getX() + plataforma.getImage().getWidth() / 2;

        boolean emCima = getX() >= esquerda
                      && getX() <= direita
                      && Math.abs(pes - topo) <= 1;

        if (!emCima)
        {
            return;
        }

        int novoX = getX() + deslocamentoX;
        int novosPes = topo + deslocamentoY;

        if (deslocamentoY > 0)
        {
            // Ao descer, permite pousar num piso sem o atravessar.
            for (Plataforma outra : getWorld().getObjects(Plataforma.class))
            {
                if (outra == plataforma)
                {
                    continue;
                }

                int topoOutra = outra.getY() - outra.getImage().getHeight() / 2;
                int esquerdaOutra = outra.getX() - outra.getImage().getWidth() / 2;
                int direitaOutra = outra.getX() + outra.getImage().getWidth() / 2;

                boolean sobreOutra = novoX >= esquerdaOutra
                                  && novoX <= direitaOutra;

                if (sobreOutra && pes <= topoOutra && novosPes >= topoOutra)
                {
                    novosPes = Math.min(novosPes, topoOutra);
                }
            }
        }

        setLocation(novoX, novosPes - metadeAltura);
        velocidadeVertical = 0;
    }
}
