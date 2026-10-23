import greenfoot.*;

/**
 * Disponibiliza operações comuns aos agentes, inimigos e objetos interativos.
 * Revisão com apoio de Codex (IA); conversa a incluir no anexo do relatório.
 */
public class Entidade extends Actor
{
    private GreenfootImage imagemParada;
    private GreenfootImage imagemDireita;
    private GreenfootImage imagemEsquerda;

    // Começa sem imagens de movimento; cada personagem prepara as suas.
    public Entidade()
    {
        imagemParada = null;
        imagemDireita = null;
        imagemEsquerda = null;
    }

    // Recorta a pose de marcha e prepara as imagens para a direita e para a esquerda.
    public void prepararMovimento(String nomeImagem, int x, int y,
                                 int largura, int altura)
    {
        imagemParada = getImage();
        GreenfootImage original = new GreenfootImage(nomeImagem);
        GreenfootImage corpo = new GreenfootImage(largura, altura);
        corpo.drawImage(original, -x, -y);

        // Mantém a área de colisão de 70x100 e os pés à mesma altura.
        int larguraCorpo = Math.min(70, largura * 94 / altura);
        corpo.scale(larguraCorpo, 94);
        imagemDireita = new GreenfootImage(70, 100);
        imagemDireita.drawImage(corpo, (70 - larguraCorpo) / 2, 3);
        imagemEsquerda = new GreenfootImage(imagemDireita);
        imagemEsquerda.mirrorHorizontally();
    }

    // Escolhe a pose parada ou lateral conforme o deslocamento horizontal.
    public void atualizarImagemMovimento(int deslocamentoX)
    {
        if (imagemDireita == null)
        {
            return; // Objetos sem imagem de movimento conservam a sua imagem.
        }

        int transparencia = getImage().getTransparency();

        if (deslocamentoX > 0)
        {
            setImage(imagemDireita);
        }
        else if (deslocamentoX < 0)
        {
            setImage(imagemEsquerda);
        }
        else
        {
            setImage(imagemParada);
        }

        // Trocar de imagem não cancela o piscar depois de perder uma vida.
        getImage().setTransparency(transparencia);
    }

    // Dois atores só são iguais se forem o mesmo objeto, mesmo que estejam juntos.
    @Override
    public boolean equals(Object objeto)
    {
        return this == objeto;
    }

    // Mantém o código de identificação coerente com a igualdade por identidade.
    @Override
    public int hashCode()
    {
        return super.hashCode();
    }

    // Devolve o nome da classe para identificar o objeto.
    @Override
    public String toString()
    {
        return getClass().getSimpleName();
    }

    // Verifica se o ponto do mundo coincide com uma parte visível da imagem.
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
}
