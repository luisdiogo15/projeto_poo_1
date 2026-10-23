import greenfoot.*;

/**
 * Cria uma superfície de apoio com cor ou com uma imagem.
 * Revisão com apoio de Codex (IA); conversa a incluir no anexo do relatório.
 */
public class Plataforma extends Actor
{
    // Cria uma superfície retangular vermelha com as dimensões recebidas.
    public Plataforma(int largura, int altura)
    {
        GreenfootImage imagem = new GreenfootImage(largura, altura);
        
        // A cor vermelha permite identificar a superfície de apoio no cenário.
        imagem.setColor(Color.RED);
        imagem.fillRect(0, 0, largura, altura);

        setImage(imagem);
    }

    // Sobrecarga de construtores: esta versão recebe também o nome da imagem.
    public Plataforma(String nomeImagem, int largura, int altura)
    {
        GreenfootImage imagem = new GreenfootImage(nomeImagem);
        imagem.scale(largura, altura);
        setImage(imagem);
    }
}
