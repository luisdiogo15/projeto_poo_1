import greenfoot.*;


public class Escada extends Actor
{
    public Escada(int largura, int altura) // construtor da classe Escada que recebe as dimensões pretendidas
    {
        GreenfootImage imagem = new GreenfootImage(largura, altura);
        
        imagem.setColor(new Color(0, 0, 255, 100)); // escada a azul transparente para "saber" que se pode usar e não é apenas background
        imagem.fillRect(0, 0, largura, altura); // preencher todo o retangulo com a cor
        setImage(imagem);
    }
}
