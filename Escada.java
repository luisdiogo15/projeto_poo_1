import greenfoot.*;


public class Escada extends Actor
{
<<<<<<< HEAD
    // Cria a zona de subida e descida com as dimensões recebidas.
    public Escada(int largura, int altura)
    {
        GreenfootImage imagem = new GreenfootImage(largura, altura);
        // O azul semitransparente permite ver a área em que é possível subir ou descer.
        imagem.setColor(new Color(0, 0, 255, 100)); // Azul semitransparente.
        imagem.fillRect(0, 0, largura, altura);
=======
    public Escada(int largura, int altura) // construtor da classe Escada que recebe as dimensões pretendidas
    {
        GreenfootImage imagem = new GreenfootImage(largura, altura);
        
        imagem.setColor(new Color(0, 0, 255, 100)); // escada a azul transparente para "saber" que se pode usar e não é apenas background
        imagem.fillRect(0, 0, largura, altura); // preencher todo o retangulo com a cor
>>>>>>> 91e474279f3a60ed9d0e41a78e24ae72f5b4ebc4
        setImage(imagem);
    }
}
