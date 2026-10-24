import greenfoot.*;


public class RoboTerrestre extends Inimigo
{
    private boolean ativo; // indica se o robô terrestre está ligado e ativo
    private GreenfootImage imagemAtiva; // imagem do robô ativo virado para a direita
    private GreenfootImage imagemInativa; // imagem do robô inativo virado para a direita
    private GreenfootImage imagemAtivaEsquerda; // imagem do robô ativo virado para a esquerda 
    private GreenfootImage imagemInativaEsquerda; // imagem do robô inativo virado para a esquerda 
    private boolean aOlharParaDireita; // guarda a direção atual para onde o robô está a andar

    // Prepara a patrulha e as imagens dos dois estados, nas duas direções.
    public RoboTerrestre(int limiteEsquerdo, int limiteDireito)
    {
        super(limiteEsquerdo, limiteDireito, 3); // envia os limites de patrulha e a velocidade para o construtor da classe mãe Inimigo
        ativo = true; // o robô começa sempre ligado por defeito
        aOlharParaDireita = true; // começa por predefinição a andar para a direita
        
        imagemAtiva = prepararImagem("robo_terrestre.png", 308, 106, 957, 830);
        imagemInativa = prepararImagem("drone_desativado.png", 289, 112, 972, 835);
        imagemAtivaEsquerda = new GreenfootImage(imagemAtiva);
        imagemAtivaEsquerda.mirrorHorizontally();
        imagemInativaEsquerda = new GreenfootImage(imagemInativa);
        imagemInativaEsquerda.mirrorHorizontally();
        setImage(imagemAtiva);
    }

<<<<<<< HEAD
    // Recorta as margens da imagem e ajusta o robô ao tamanho usado no jogo.
    private GreenfootImage prepararImagem(String nome, int x, int y,
                                         int largura, int altura)
=======
    private GreenfootImage prepararImagem(String nome, int x, int y, int largura, int altura)
>>>>>>> 91e474279f3a60ed9d0e41a78e24ae72f5b4ebc4
    {
        GreenfootImage original = new GreenfootImage(nome);
        GreenfootImage imagem = new GreenfootImage(largura, altura);
        imagem.drawImage(original, -x, -y);
        imagem.scale(70, 61); // Dimensões finais dos dois estados do robô.
        return imagem;
    }

    // Patrulha apenas se estiver ativo e vira a imagem conforme o movimento.
    @Override
    public void act()
    {
        if (ativo)
        {
            int xAntes = getX(); // guarda a posição horizontal antes de atualizar o movimento
            atualizarComportamento(3, false, 0); // atualiza a patrulha normal do robô com velocidade 3 (sem distrações)

            if (getX() > xAntes)
            {
                aOlharParaDireita = true; // se a coordenada X aumentou o robô moveu-se para a direita
            }
            else if (getX() < xAntes)
            {
                aOlharParaDireita = false; // Se a coordenada X diminuiu o robô moveu-se para a esquerda
            }

            atualizarImagem(); // atualiza o aspeto visual e direção do robô
        }
    }

    // Altera o estado do robô e mostra a imagem correspondente.
    public void definirAtivo(boolean novoEstado)
    {
        if (ativo != novoEstado)
        {
            ativo = novoEstado; // atualiza o estado de funcionamento ligao ou desligado do robô
            atualizarImagem(); // atualiza imediatamente a imagem correspondente ao novo estado
        }
    }

    // Escolhe a imagem pela direção e pelo estado ativo ou desativado.
    private void atualizarImagem()
    {
        if (ativo && aOlharParaDireita)
        {
            setImage(imagemAtiva); // mostra o robô ativo virado para a direita
        }
        else if (ativo)
        {
            setImage(imagemAtivaEsquerda); // mostra o robô ativo virado para a esquerda
        }
        else if (aOlharParaDireita)
        {
            setImage(imagemInativa); // mostra o robô inativo virado para a direita
        }
        else
        {
            setImage(imagemInativaEsquerda); // mostra o robô inativo virado para a esquerda
        }
    }

    public boolean estaAtivo()
    {
        return ativo; // método público para verificar se o robô está ativo
    }

    // Substitui a regra de Inimigo: um robô desligado não causa dano.
    @Override
    public boolean podeCausarDano()
    {
        return ativo; // o robô só causa dano ao agente se estiver ativo
    }
}
