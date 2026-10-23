import greenfoot.*;

/**
 * Transporta os agentes para cima e para baixo, sem depender de botões.
 * Desenvolvido com apoio de Codex (IA); conversa a incluir no anexo do relatório.
 */
public class Elevador extends Plataforma
{
    private int limiteSuperior;
    private int limiteInferior;
    private int velocidade;
    private int direcao;

    // Os limites indicam a altura do topo da plataforma.
    public Elevador(int largura, int topoSuperior, int topoInferior)
    {
        super("plataformavoadora.png", largura, largura / 2);

        limiteSuperior = topoSuperior;
        limiteInferior = topoInferior;
        velocidade = 2;
        direcao = 1; // Começa por descer.

        // Retira a margem vazia acima da superfície de apoio.
        GreenfootImage imagem = new GreenfootImage(largura, largura * 45 / 140);
        imagem.drawImage(getImage(), 0, -largura * 24 / 140);
        setImage(imagem);
    }

    // Move o elevador e os passageiros, invertendo o sentido nos limites.
    @Override
    public void act()
    {
        int metadeAltura = getImage().getHeight() / 2;
        int topoAtual = getY() - metadeAltura;
        int novoTopo = topoAtual + velocidade * direcao;

        if (novoTopo >= limiteInferior)
        {
            novoTopo = limiteInferior;
            direcao = -1;
        }
        else if (novoTopo <= limiteSuperior)
        {
            novoTopo = limiteSuperior;
            direcao = 1;
        }

        int deslocamentoY = novoTopo - topoAtual;

        // Move os passageiros antes de alterar a posição da plataforma.
        for (Agente agente : getWorld().getObjects(Agente.class))
        {
            agente.acompanharPlataforma(this, 0, deslocamentoY);
        }

        setLocation(getX(), novoTopo + metadeAltura);
    }
}
