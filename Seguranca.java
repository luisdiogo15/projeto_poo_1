import greenfoot.*;

/**
 * Especializa Inimigo com um destino próprio para a distração.
 * Revisão com apoio de Codex (IA); conversa a incluir no anexo do relatório.
 */
public class Seguranca extends Inimigo
{
    private int pontoDistracao;

    // Prepara a patrulha, o destino da distração e as imagens do segurança.
    public Seguranca(int limiteEsquerdo, int limiteDireito, int pontoDistracao)
    {
        super(limiteEsquerdo, limiteDireito, 2);
        this.pontoDistracao = pontoDistracao;

        GreenfootImage imagem = new GreenfootImage("seguranca.png");
        imagem.scale(70, 100);
        setImage(imagem);
        prepararMovimento("seguranca_lado.png", 333, 29, 755, 1075);
    }

    // Segue a distração quando está ativa; depois regressa à patrulha.
    @Override
    public void act()
    {
        MyWorld mundo = (MyWorld) getWorld();

        atualizarComportamento(2, mundo.existeDistracao(), pontoDistracao);
    }
}
