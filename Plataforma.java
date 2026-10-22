import greenfoot.*;

/**
 * Cria uma superfície de apoio com cor ou com uma imagem.
 * Revisão com apoio de Codex (IA); conversa a incluir no anexo do relatório.
 */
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

    // Sobrecarga de construtores: esta versão recebe também o nome da imagem.
    public Plataforma(String nomeImagem, int largura, int altura)
    {
        GreenfootImage imagem = new GreenfootImage(nomeImagem);
        imagem.scale(largura, altura);
        setImage(imagem);
    }
}
