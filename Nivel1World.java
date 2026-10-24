import greenfoot.*;

/**
 * Define as pistas, os inimigos e os botões do primeiro nível.
 * Revisão com apoio de Codex (IA); conversa a incluir no anexo do relatório.
 */
public class Nivel1World extends MyWorld
{
    private Botao botaoDireito; // Botão para chamar a plataforma móvel pelo lado direito
    private Botao botaoEsquerdo; // Botão para chamar a plataforma móvel pelo lado esquerdo
    private Botao botaoGuardas; // Botão que ativa a distração dos guardas
    private Botao botaoDrone; // Botão que abranda o movimento do drone
    private GreenfootSound somPorta; // Som associado à porta/distração no nível

    // Inicia o primeiro nível com zero pontos.
    public Nivel1World()
    {
        this(0); // encaminha ao contrutor com parâmetros assumindo 0 pontos iniciais
    }

<<<<<<< HEAD
    // Prepara os botões, o som da porta e os objetos do nível 1.
    public Nivel1World(int pontosIniciais)
=======
    public Nivel1World(int pontosIniciais) // construtor principal do nivel 1 que recebe os pontos
>>>>>>> 91e474279f3a60ed9d0e41a78e24ae72f5b4ebc4
    {
        super(1, pontosIniciais, 0); // chama o construtor da classe mãe , no caso, nivel 1 , pontos iniciais e 0 pens

        botaoDireito = new Botao(); // Inicializa o botão direito
        botaoEsquerdo = new Botao(); // Inicializa o botão esquerdo
        botaoGuardas = new Botao(); // Inicializa o botão dos guardas
        botaoDrone = new Botao(); // Inicializa o botão do drone
        somPorta = new GreenfootSound("baterporta.mp3"); // Carrega o ficheiro de som da porta
        prepararMundo(); // Chama o método para configurar o mapa do nível
    }

    // Coloca as plataformas, escadas, pistas, agentes e inimigos do nível 1.
    private void prepararMundo()
    {
        // Imagem de fundo do primeiro nível.
        GreenfootImage fundo = new GreenfootImage("fundo.png");
        fundo.scale(1200, 800);
        setBackground(fundo);

        // Chão principal
        addObject(new Plataforma(1200, 20), 600, 630);

        // Varanda superior esquerda
        addObject(new Plataforma(340, 20), 110, 280);

        // Estrutura central esquerda
        addObject(new Plataforma(250, 20), 370, 365);

        // Varanda intermédia da direita
        addObject(new Plataforma(350, 20), 965, 415);

        // Telhado superior da direita
        addObject(new Plataforma(200, 20), 1000, 170);
        
        // Primeira pista: no telhado, perto do drone.
        addObject(new Pista(), 980, 140);

        // Segunda pista: no meio do chão, entre os seguranças.
        addObject(new Pista(), 600, 600);

        // Muro pequeno do meio
        addObject(new Plataforma(120, 20), 770, 490);
        
        // Começa junto à varanda direita.
        addObject(new PlataformaMovel(), 720, 292);

        // Escada da direita: topo alinhado com o telhado.
        addObject(new Escada(30, 130), 1070, 225);

        // Escada da esquerda
        addObject(new Escada(30, 240), 195, 390);

        // Botão da plataforma direita: chama a plataforma móvel.
        addObject(botaoDireito, 900, 400);

        // Botão da plataforma esquerda: chama a mesma plataforma móvel.
        addObject(botaoEsquerdo, 230, 265);
        
        // Botão da distração dos seguranças, sobre o muro.
        addObject(botaoGuardas, 750, 475);
        
        // Botão que abranda o drone, na plataforma central esquerda.
        addObject(botaoDrone, 460, 350);

        colocarAgentes(100, 220, 180, 220);

        // Ficam um de cada lado da mesma porta durante a distração.
        addObject(new Seguranca(35, 565, 1000), 300, 570);
        addObject(new Seguranca(635, 1165, 1080), 900, 570);

        addObject(new Drone(830, 1020), 850, 100);

    }

    // Atualiza os objetivos e conclui o nível quando ambos chegam à saída com as pistas.
    @Override
    public void act()
    {
<<<<<<< HEAD
        super.act(); // Atualiza a música, as vidas e a pontuação.
        atualizarSomPorta();
=======
        super.act(); // Atualiza as vidas e a pontuação , hud no geral
        atualizarSomPorta(); // atualisa o estado do som da porta/distração
>>>>>>> 91e474279f3a60ed9d0e41a78e24ae72f5b4ebc4

        if (temTodasAsPistas())
        {
            // se tiver todas as pistas aparece a mensagem de sucesso apenas para o nivel 1
            showText("Pistas recolhidas! Foge pela porta superior esquerda!", 600, 65);
        }
        else if (existeDistracao())
        {
            showText("Distração ativa", 600, 65); // mostra mensagem de estar distração ativa
        }
        else
        {
            showText("", 600, 65); // limpa o texto secundário do topo se nenhuma condição se aplicar
        }

        showText("Pistas: " + getPistasRecolhidas() + "/" + getTotalPistas(),600, 100); // mostra o contador de pistas recolhidas

        if (temTodasAsPistas() && agentesNaSaida(110, 220))
        {
            concluirNivel(); // se tiver todas as pista e tiver no lugar suposto para a saida avanca para o ecra de vitoria
        }
    }

    // Ativa a distração enquanto o botão dos seguranças está pressionado.
    @Override
    public boolean existeDistracao()
    {
        return botaoGuardas.estaPressionado(); // retorna verdadeiro se o botao dos guardas tiver a ser pressionado
    }

    // Indica se o botão que reduz a velocidade do drone está pressionado.
    @Override
    public boolean deveAbrandarDrone()
    {
        return botaoDrone.estaPressionado(); // retorna verdadeiro se o botao do drone estiver a ser pressionado
    }

    // Chama a plataforma se qualquer um dos dois botões estiver pressionado.
    @Override
    public boolean chamarPlataforma()
    {
        return botaoEsquerdo.estaPressionado()|| botaoDireito.estaPressionado(); // Retorna verdadeiro se algum dos botões da plataforma móvel for ativado
    }

    // Repete o som de bater à porta apenas enquanto a distração está ativa.
    private void atualizarSomPorta()
    {
        // Confirma que existe um objeto de som antes de o utilizar.
        if (somPorta == null)
        {
            return; // sai do metodo se o som for nulo
        }

        if (existeDistracao())
        {
            if (!somPorta.isPlaying())
            {
                somPorta.playLoop(); // toca o som em loop contínuo enquanto houver distração
            }
        }
        else
        {
            pararSomPorta(); // para o som se a distração terminar
        }
    }

    // Interrompe o som de bater à porta.
    @Override
    public void pararSomPorta()
    {
        if (somPorta != null)
        {
            somPorta.stop(); // para a reprodução do som da porta de forma segura
        }
    }
}
