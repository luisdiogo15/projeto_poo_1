import greenfoot.*;


public class Seguranca extends Inimigo
{
    private int pontoDistracao; // guarda a posição ou ponto específico associado à mecânica de distração do segurança

    // Prepara a patrulha, o destino da distração e as imagens do segurança.
    public Seguranca(int limiteEsquerdo, int limiteDireito, int pontoDistracao)
    {
        super(limiteEsquerdo, limiteDireito, 2); // envia os limites de patrulha e a velocidade inicial para o construtor da classe mãe Inimigo
        this.pontoDistracao = pontoDistracao; // inicializa o parâmetro do ponto de distração recebido

        GreenfootImage imagem = new GreenfootImage("seguranca.png");
        imagem.scale(70, 100);
        setImage(imagem);
        prepararMovimento("seguranca_lado.png", 333, 29, 755, 1075);
    }

    // Segue a distração quando está ativa; depois regressa à patrulha.
    @Override
    public void act()
    {
        MyWorld mundo = (MyWorld) getWorld(); // obtém a referência ao mundo atual do jogo

        atualizarComportamento(2, mundo.existeDistracao(), pontoDistracao); // atualiza a lógica de patrulha, velocidade e reação a distrações no caso o botao do nivel 1 para distrair ...
    }
}
