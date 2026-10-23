import greenfoot.*;


public class Plataforma extends Actor
{

    public Plataforma(int largura, int altura)
    {
        GreenfootImage imagem = new GreenfootImage(largura, altura);
        
    
        imagem.setColor(Color.RED);
        imagem.fillRect(0, 0, largura, altura);

        setImage(imagem);
    }


    public Plataforma(String nomeImagem, int largura, int altura)
    {
        GreenfootImage imagem = new GreenfootImage(nomeImagem);
        imagem.scale(largura, altura);
        setImage(imagem);
    }
}
