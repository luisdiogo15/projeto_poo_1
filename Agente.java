import greenfoot.*;


public class Agente extends Entidade
{
    private int velocidade; // velocidade de movimento horizontal do agente
    private int velocidadeVertical; // velocidade vertical atual (afetada pela gravidade e saltos)
    private int gravidade; // força da gravidade aplicada ao agente por ciclo
    private int forcaSalto; // valor negativo da força aplicada para fazer o agente saltar
    private int vidas; // número de vidas atuais do agente
    private int duracaoInvulnerabilidade; // duração do período de proteção após sofrer dano (em milissegundos)
    private long fimInvulnerabilidade; // registar o momento exato em que a invulnerabilidade termina

<<<<<<< HEAD
    private int vidas;
    private int duracaoInvulnerabilidade;
    private long fimInvulnerabilidade;

    // Define o movimento, as vidas iniciais e o tempo de proteção após dano.
    public Agente(int vidasIniciais)
=======
   
    public Agente(int vidasIniciais) // valores iniciais dos agentes
>>>>>>> 91e474279f3a60ed9d0e41a78e24ae72f5b4ebc4
    {
        velocidade = 5;
        velocidadeVertical = 0;
        gravidade = 1;
        forcaSalto = -12;
        vidas = vidasIniciais;
        duracaoInvulnerabilidade = 1000; // proteção durante 1 segundo para nao perder vidas seguidamente
        fimInvulnerabilidade = 0;
    }

    // Recebe as quatro teclas do jogador e coordena o seu movimento.
    public void controlar(String esquerda, String direita,String cima, String baixo) // recebe as quatro teclas do jogador e coordena o movimento

    {
        int xAntes = getX(); // guardar a posição horizontal anterior antes de processar o movimento
        // O movimento horizontal permite sair da escada.
        if (Greenfoot.isKeyDown(esquerda))
        {
            andarEsquerda();
        }

        if (Greenfoot.isKeyDown(direita))
        {
            andarDireita();
        }

        boolean naEscada = verificarEscada(cima, baixo); // verifica se o agente está a interagir com uma escada

        if (!naEscada)
        {
            if (Greenfoot.isKeyDown(cima))
            {
                saltar(); // Executa o salto se a tecla de cima for premida e não estiver na escada
            }

            aplicarGravidade(); // aplica as leis da física e colisão com plataformas se estiver a voar ou a cair 
        }

        atualizarImagemMovimento(getX() - xAntes); // atualiza a imagem de acordo com o sentido do movimento
        verificarDano(); // verifica se o agente colidiu com algum inimigo e gerencia a invulnerabilidade
    }

    // Desloca o agente para a esquerda, mantendo a altura.
    private void andarEsquerda()
    {
        setLocation(getX() - velocidade, getY()); // atualiza a posição subtraindo a velocidade no eixo X
    }

    // Desloca o agente para a direita, mantendo a altura.
    private void andarDireita()
    {
        setLocation(getX() + velocidade, getY()); // atualiza a posição somando a velocidade no eixo X
    }

    // Inicia o salto apenas quando o agente está apoiado numa plataforma.
    private void saltar()
    {
        if (estaNoChao())
        {
<<<<<<< HEAD
            // Uma velocidade vertical negativa faz o agente subir.
            velocidadeVertical = forcaSalto;
        }
    }

    // Atualiza a queda e impede que os pés atravessem as plataformas.
    private void aplicarGravidade()
=======
            // aqui a gravidade vai fazer o movimento vertical neste ciclo
            velocidadeVertical = forcaSalto; // define a velocidade vertical com a força de salto negativa
        }
    }

    private void aplicarGravidade() // houve uso de IA para implementar esta parte pois o boneco estava a cair das plataformas que definimos, assumimos que era por estar umas ao pé das outras e não estavamos a conseguir resolver
>>>>>>> 91e474279f3a60ed9d0e41a78e24ae72f5b4ebc4
    {
        int metadeAltura = getImage().getHeight() / 2; // calcula a metade da altura da imagem do agente
        int pesAntes = getY() + metadeAltura; // calcula a coordenada vertical dos pés antes do movimento

        velocidadeVertical += gravidade; // incrementa a velocidade vertical com o valor da gravidade

        int novoY = getY() + velocidadeVertical; // calcula a nova posição vertical potencial
        int pesDepois = novoY + metadeAltura; // calcula a nova posição dos pés após o movimento

        if (velocidadeVertical > 0)
        {
<<<<<<< HEAD
            // Compara a posição dos pés antes e depois da queda para detetar a aterragem.
=======
            // faz a verificação de todas as plataformas
>>>>>>> 91e474279f3a60ed9d0e41a78e24ae72f5b4ebc4
            for (Plataforma plataforma : getWorld().getObjects(Plataforma.class))
            {
                int topo = plataforma.getY() - plataforma.getImage().getHeight() / 2; // obtém o limite superior da plataforma

                int esquerda = plataforma.getX() - plataforma.getImage().getWidth() / 2; // obtém o limite esquerdo da plataforma

                int direita = plataforma.getX() + plataforma.getImage().getWidth() / 2; // obtém o limite direito da plataforma

                boolean sobrePlataforma = getX() >= esquerda && getX() <= direita; // verifica se o agente está horizontalmente alinhado com a plataforma

                boolean atravessouTopo = pesAntes <= topo && pesDepois >= topo; // verifica se os pés cruzaram a linha superior da plataforma ao cair

                if (sobrePlataforma && atravessouTopo)
                {
                    // aterra na primeira superfície atravessada ao cair.
                    novoY = Math.min(novoY, topo - metadeAltura); // ajusta o Y para colar exatamente no topo da plataforma
                    velocidadeVertical = 0; // anula a velocidade vertical pois aterrou
                }
            }
        }

        setLocation(getX(), novoY); // atualiza a localização final do agente no mundo
    }

<<<<<<< HEAD
    // Permite subir ou descer e indica se o agente está numa escada.
    private boolean verificarEscada(String teclaCima, String teclaBaixo)
=======
    private boolean verificarEscada(String teclaCima, String teclaBaixo) // Aqui também houve apoio de IA para a implementação da escada pois estavam a ocorrer bugs
>>>>>>> 91e474279f3a60ed9d0e41a78e24ae72f5b4ebc4
    {
        Actor escada = getOneIntersectingObject(Escada.class); // verifica se o agente está a tocar numa escada

        // começa a descer quando os pés estão no topo da escada.
        if (escada == null && Greenfoot.isKeyDown(teclaBaixo))
        {
            int metadeAltura = getImage().getHeight() / 2;
            escada = getOneObjectAtOffset(0, metadeAltura + 4, Escada.class); // deteta a escada logo abaixo dos pés
        }

        if (escada == null)
        {
            return false; // retorna falso se não houver escada por perto
        }

        velocidadeVertical = 0; // anula a velocidade vertical na escada

        if (Greenfoot.isKeyDown(teclaCima))
        {
            setLocation(getX(), getY() - 4); // sobe a escada
        }
        else if (Greenfoot.isKeyDown(teclaBaixo))
        {
            setLocation(getX(), getY() + 4); // desce a escada
        }

        // na escada, não aplicamos salto nem gravidade.
        return true; // retorna verdadeiro se estiver no "modo" de escada
    }

    // Controla o piscar e verifica o contacto com inimigos perigosos.
    private void verificarDano()
    {
        long tempoRestante = fimInvulnerabilidade - System.currentTimeMillis(); // calcula o tempo de proteção restante

        if (tempoRestante > 0)
        {
            // alterna a transparência a cada 150 milissegundos.
            if ((tempoRestante / 150) % 2 == 0)
            {
                getImage().setTransparency(60);
            }
            else
            {
                getImage().setTransparency(255);
            }

            return; // enquanto piscar não recebe outro dano, para evitar perder vidas seguidas
        }

        getImage().setTransparency(255); // quando acabar a invulnerabilidade garante que volta a opacidade normal

        for (Inimigo inimigo : getIntersectingObjects(Inimigo.class))
        {
            // robô desligado continua no cenário, mas não tira vidas.
            if (inimigo.podeCausarDano())
            {
                perderVida(); // perde uma vida se tocar num inimigo ativo
                return; // sai do método para evitar múltiplos danos no mesmo ciclo
            }
        }
    }

    public int getVidas()
    {
        return vidas; // retorna numero atual de vidas
    }

    // Apresenta o nome do agente e as vidas que lhe restam.
    @Override
    public String toString()
    {
        return super.toString() + " com " + vidas + " vidas"; // descrição em texto do agente e das suas vidas
    }

    // retira uma vida se a proteção já terminou e trata a derrota
    public void perderVida()
    {
        long agora = System.currentTimeMillis(); // usado para a contagem decrescente para desativar os computadores

        // ignora novos danos enquanto estiver protegido
        if (agora < fimInvulnerabilidade || vidas <= 0)
        {
            return;
        }

        vidas--;

        // inicia a proteção e o efeito visual imediatamente.
        fimInvulnerabilidade = agora + duracaoInvulnerabilidade;
        getImage().setTransparency(60);

        if (vidas <= 0)
        {
            MyWorld mundo = (MyWorld) getWorld(); // obtém a referência ao mundo atual
            mundo.pararSomPorta(); // parar sons ativos no mundo
            Greenfoot.setWorld(new GameOverWorld(
                mundo.getNivelAtual(), mundo.getPontuacaoInicial(), mundo.getPensIniciais()
            )); // faz a mudança para o ecrã de Game Over passando os dados necessários
        }
    }

    // Procura uma plataforma imediatamente abaixo dos pés.
    private boolean estaNoChao()
    {
        int metadeAlturaAgente = getImage().getHeight() / 2;
        Actor plataformaAbaixo = getOneObjectAtOffset(0, metadeAlturaAgente + 2, Plataforma.class); // verifica se existe plataforma logo abaixo

        return plataformaAbaixo != null; // retorna verdadeiro se estiver apoiado numa plataforma
    }

    // transporta o agente apenas quando está apoiado nesta plataforma
    public void acompanharPlataforma(Plataforma plataforma, int deslocamento)
    {
        // mantém o transporte horizontal usado no nível 1
        acompanharPlataforma(plataforma, deslocamento, 0);
    }

    // overloading esta permite transportar também na vertical.
    public void acompanharPlataforma(Plataforma plataforma,int deslocamentoX, int deslocamentoY) // uso de IA para ajudar a implementar esta parte
    {
        // um agente que está a saltar deixa de acompanhar a plataforma
        if (velocidadeVertical < 0)
        {
            return; // sai se estiver a saltar para cima
        }

        int metadeAltura = getImage().getHeight() / 2;
        int pes = getY() + metadeAltura;
        int topo = plataforma.getY() - plataforma.getImage().getHeight() / 2;
        int esquerda = plataforma.getX() - plataforma.getImage().getWidth() / 2;
        int direita = plataforma.getX() + plataforma.getImage().getWidth() / 2;

        boolean emCima = getX() >= esquerda && getX() <= direita && Math.abs(pes - topo) <= 1; // verifica se o agente está exatamente em cima da plataforma móvel ou do elevador

        if (!emCima)
        {
            return; // sai se não estiver apoiado nela
        }

        int novoX = getX() + deslocamentoX; // calcula o novo X acompanhando a plataforma
        int novosPes = topo + deslocamentoY; // calcula a nova posição dos pés acompanhando o movimento

        if (deslocamentoY > 0)
        {
            // ao descer, permite pousar num piso sem o atravessar
            for (Plataforma outra : getWorld().getObjects(Plataforma.class))
            {
                if (outra == plataforma)
                {
                    continue; // ignora a própria plataforma em movimento
                }

                int topoOutra = outra.getY() - outra.getImage().getHeight() / 2;
                int esquerdaOutra = outra.getX() - outra.getImage().getWidth() / 2;
                int direitaOutra = outra.getX() + outra.getImage().getWidth() / 2;

                boolean sobreOutra = novoX >= esquerdaOutra && novoX <= direitaOutra;

                if (sobreOutra && pes <= topoOutra && novosPes >= topoOutra) // prende no topo de outra plataforma fixa se chocar contra ela ao descer
                {
                    novosPes = Math.min(novosPes, topoOutra);
                }
            }
        }

        setLocation(novoX, novosPes - metadeAltura); // posiciona o agente de forma sincronizada com a plataforma
        velocidadeVertical = 0; // mantém a velocidade vertical a zero enquanto é transportado
    }
}
