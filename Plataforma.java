import greenfoot.*;


public class Plataforma extends Actor
{
<<<<<<< HEAD
    // Cria uma superfície retangular vermelha com as dimensões recebidas.
    public Plataforma(int largura, int altura)
    {
        GreenfootImage imagem = new GreenfootImage(largura, altura);
        
        // A cor vermelha permite identificar a superfície de apoio no cenário.
        imagem.setColor(Color.RED);
        imagem.fillRect(0, 0, largura, altura);
=======
>>>>>>> 91e474279f3a60ed9d0e41a78e24ae72f5b4ebc4

    public Plataforma(int largura, int altura) // construtor para criar plataformas 
    {
        GreenfootImage imagem = new GreenfootImage(largura, altura); // cria uma nova imagem com a largura e altura especificadas
        
    
        imagem.setColor(Color.RED); // define a cor vermelha para desenhar a plataforma base
        imagem.fillRect(0, 0, largura, altura); // so para preencher todo o retângulo da imagem com a cor vermelha

        setImage(imagem); // define a imagem gerada no ator Plataforma
    }


    public Plataforma(String nomeImagem, int largura, int altura) // overloading para plataforma com imagem personalizada
    {
        GreenfootImage imagem = new GreenfootImage(nomeImagem);
        imagem.scale(largura, altura);
        setImage(imagem);
    }
}
