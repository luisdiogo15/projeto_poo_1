import greenfoot.*;

/**
 * Patrulha uma plataforma e fica parado e inofensivo quando é desativado.
 * Desenvolvido com apoio de Codex (IA); conversa a incluir no anexo do relatório.
 */
public class RoboTerrestre extends Inimigo
{
    private boolean ativo;
    private GreenfootImage imagemAtiva;
    private GreenfootImage imagemInativa;
    private GreenfootImage imagemAtivaEsquerda;
    private GreenfootImage imagemInativaEsquerda;
    private boolean aOlharParaDireita;

    public RoboTerrestre(int limiteEsquerdo, int limiteDireito)
    {
        super(limiteEsquerdo, limiteDireito, 3);
        ativo = true;
        aOlharParaDireita = true;

        // Cada imagem tem margens diferentes, mas ambas ficam com o mesmo tamanho.
        imagemAtiva = prepararImagem("robo_terrestre.png", 308, 106, 957, 830);
        imagemInativa = prepararImagem("drone_desativado.png", 289, 112, 972, 835);
        imagemAtivaEsquerda = new GreenfootImage(imagemAtiva);
        imagemAtivaEsquerda.mirrorHorizontally();
        imagemInativaEsquerda = new GreenfootImage(imagemInativa);
        imagemInativaEsquerda.mirrorHorizontally();
        setImage(imagemAtiva);
    }

    private GreenfootImage prepararImagem(String nome, int x, int y,
                                         int largura, int altura)
    {
        GreenfootImage original = new GreenfootImage(nome);
        GreenfootImage imagem = new GreenfootImage(largura, altura);
        imagem.drawImage(original, -x, -y);
        imagem.scale(70, 61); // Dimensões finais dos dois estados do robô.
        return imagem;
    }

    @Override
    public void act()
    {
        if (ativo)
        {
            int xAntes = getX();
            atualizarComportamento(3, false, 0);

            if (getX() > xAntes)
            {
                aOlharParaDireita = true;
            }
            else if (getX() < xAntes)
            {
                aOlharParaDireita = false;
            }

            atualizarImagem();
        }
    }

    public void definirAtivo(boolean novoEstado)
    {
        if (ativo != novoEstado)
        {
            ativo = novoEstado;
            atualizarImagem();
        }
    }

    private void atualizarImagem()
    {
        if (ativo && aOlharParaDireita)
        {
            setImage(imagemAtiva);
        }
        else if (ativo)
        {
            setImage(imagemAtivaEsquerda);
        }
        else if (aOlharParaDireita)
        {
            setImage(imagemInativa);
        }
        else
        {
            setImage(imagemInativaEsquerda);
        }
    }

    public boolean estaAtivo()
    {
        return ativo;
    }

    @Override
    public boolean podeCausarDano()
    {
        return ativo;
    }
}
