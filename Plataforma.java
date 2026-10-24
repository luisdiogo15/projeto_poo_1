import greenfoot.*;

public class Plataforma extends Actor
{

    public Plataforma(int largura, int altura) // construtor para criar plataformas
    {
        GreenfootImage imagem = new GreenfootImage(largura, altura); // cria uma nova imagem com a largura e altura especificadas

        imagem.setColor(Color.RED);
        imagem.fillRect(0, 0, largura, altura);
        // Esconde a área de apoio, mantendo as dimensões usadas nas colisões.
        imagem.setTransparency(0);

        setImage(imagem); // define a imagem gerada no ator Plataforma
    }

    public Plataforma(String nomeImagem, int largura, int altura) // overloading para plataforma com imagem personalizada
    {
        GreenfootImage imagem = new GreenfootImage(nomeImagem);
        imagem.scale(largura, altura);
        setImage(imagem);
    }
}
