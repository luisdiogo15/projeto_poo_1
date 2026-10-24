import greenfoot.*;


public class Elevador extends Plataforma
{
    private int limiteSuperior; // guarda a coordenada Y do topo máximo que o elevador pode alcançar
    private int limiteInferior; // guarda a coordenada Y do topo mínimo que o elevador pode alcançar
    private int velocidade; // velocidade de deslocamento vertical do elevador
    private int direcao; // sentido do movimento (1 para descer, -1 para subir)

    // os limites indicam a altura do topo da plataforma.
    public Elevador(int largura, int topoSuperior, int topoInferior)
    {
        super("plataformavoadora.png", largura, largura / 2);

        limiteSuperior = topoSuperior; // define o limite superior recebido por parâmetro
        limiteInferior = topoInferior; // define o limite inferior recebido por parâmetro
        velocidade = 2; // define a velocidade padrão de subida/descida como 2 píxeis por ciclo
        direcao = 1; // começa por descer

        // retira a margem vazia acima da superfície de apoio
        GreenfootImage imagem = new GreenfootImage(largura, largura * 45 / 140);
        imagem.drawImage(getImage(), 0, -largura * 24 / 140);
        setImage(imagem);
    }

    // Move o elevador e os passageiros, invertendo o sentido nos limites.
    @Override
    public void act()
    {
        int metadeAltura = getImage().getHeight() / 2; // calcula a metade da altura da imagem atual do elevador
        int topoAtual = getY() - metadeAltura; // calcula a posição vertical exata do topo atual do elevador
        int novoTopo = topoAtual + velocidade * direcao; // calcula o novo topo potencial com base na direção e velocidade

        if (novoTopo >= limiteInferior)
        {
            novoTopo = limiteInferior; // prende no limite inferior para não passar do sítio
            direcao = -1; // inverte o sentido para começar a subir
        }
        else if (novoTopo <= limiteSuperior)
        {
            novoTopo = limiteSuperior; // prende no limite superior para não passar do sítio
            direcao = 1; // inverter o sentido para começar a descer
        }

        int deslocamentoY = novoTopo - topoAtual; // calcula o deslocamento vertical exato efetuado neste ciclo

        // move os agentes antes de alterar a posição da plataforma.
        for (Agente agente : getWorld().getObjects(Agente.class))
        {
            agente.acompanharPlataforma(this, 0, deslocamentoY); // transporta o agente verticalmente juntamente com o elevador
        }

        setLocation(getX(), novoTopo + metadeAltura); // atualiza a posição do elevador convertendo o novo topo de volta para o centro
    }
}
