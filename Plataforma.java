import greenfoot.*;

public class Plataforma extends Actor
{
    // Construtor 1: Cria uma plataforma invisível/transparente (ou com cor de teste)
    public Plataforma(int largura, int altura)
    {
        GreenfootImage imagem = new GreenfootImage(largura, altura);
        
        // MODO DE TESTE: Pinta a vermelho para veres no ecrã onde fica
        // Quando o mapa estiver ajustado, podes comentar as duas linhas abaixo
        imagem.setColor(Color.RED);
        imagem.fillRect(0, 0, largura, altura);

        setImage(imagem);
    }

    // OVERLOADING: Construtor 2 com assinatura diferente (recebe o nome de uma imagem)
    public Plataforma(String nomeImagem, int largura, int altura)
    {
        GreenfootImage imagem = new GreenfootImage(nomeImagem);
        imagem.scale(largura, altura);
        setImage(imagem);
    }
}
