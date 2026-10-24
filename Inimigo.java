import greenfoot.*;


public class Inimigo extends Entidade
{
    private int limiteEsquerdo; // limite mínimo da área de patrulha horizontal do inimigo
    private int limiteDireito; // limite máximo da área de patrulha horizontal do inimigo
    private int velocidade; // velocidade de deslocamento do inimigo
    private int direcao; // sentido atual do movimento sendo que o 1 é para a direita e -1 para a esquerda

    // Define os limites, a velocidade e o sentido inicial da patrulha.
    public Inimigo(int limiteEsquerdo, int limiteDireito, int velocidade)
    {
        this.limiteEsquerdo = limiteEsquerdo; // define o limite esquerdo recebido por parâmetro
        this.limiteDireito = limiteDireito; // define o limite direito recebido por parâmetro
        this.velocidade = velocidade; // define a velocidade inicial recebida por parâmetro
        direcao = 1; // começa por predefinição a mover-se para a direita
    }

    // Executa a patrulha comum aos inimigos.
    @Override
    public void act()
    {
        patrulhar(); // executa o comportamento padrão de patrulha 
    }

   
    public boolean podeCausarDano() //(o caso do robo que so causa dano quando esta ativo)
    {
        return true; // por defeito os inimigos causam dano 
    }
    
    
    // Escolhe entre seguir a distração e regressar à patrulha.
    public void atualizarComportamento(int novaVelocidade, boolean distraido, int destinoX)
    {
        definirVelocidade(novaVelocidade); // atualiza a velocidade do inimigo para o estado atual

        if (distraido)
        {
            irPara(destinoX); // se houver uma distração ativa vai deslocar em direção ao ponto de distração
        }
        else
        {
            regressarAPatrulha(); // Caso contrário, regressa à sua área de patrulha normal
        }
    }

    // Atualiza a velocidade usada nos movimentos seguintes.
    private void definirVelocidade(int novaVelocidade)
    {
        velocidade = novaVelocidade; // atribui o novo valor de velocidade
    }

    // Desloca o inimigo até ao destino horizontal indicado.
    private void irPara(int destinoX)
    {
        int proximoX = getX(); // obtém a posição horizontal atual do inimigo

        // aproxima-se do destino sem o ultrapassar
        if (getX() < destinoX)
        {
            proximoX = Math.min(getX() + velocidade, destinoX); //avança para a direita limitando ao ponto de destino
        }
        else if (getX() > destinoX)
        {
            proximoX = Math.max(getX() - velocidade, destinoX); // avança para a esquerda limitando ao ponto de destino
        }

        deslocarPara(proximoX); // move efetivamente o inimigo para a nova coordenada calculada
    }

    // Volta à zona de patrulha se estiver fora dela; caso contrário, patrulha.
    private void regressarAPatrulha()
    {
        // regressa à sua zona antes de retomar a patrulha
        if (getX() > limiteDireito)
        {
            irPara(limiteDireito); // se estiver para além do limite direito move-se de volta para ele
        }
        else if (getX() < limiteEsquerdo)
        {
            irPara(limiteEsquerdo); // se estiver para aquém do limite esquerdo move-se de volta para ele
        }
        else
        {
            patrulhar(); // se já estiver dentro dos limites continua a patrulha normal (acontece com o da direita pois a porta esta dentro do local de patrulha dele e o do esquerdo nao)
        }
    }
    
    
    // Percorre a zona definida, mudando de sentido ao chegar aos extremos.
    private void patrulhar()
    {
        int proximoX = getX() + velocidade * direcao; // calcula a próxima posição com base na velocidade e direção

        // ao chegar a um limite inverte o sentido da patrulha.
        if (proximoX >= limiteDireito)
        {
            proximoX = limiteDireito; // trava exatamente no limite direito
            direcao = -1; // inverte o seu sentido para começar a andar para a esquerda
        }
        else if (proximoX <= limiteEsquerdo)
        {
            proximoX = limiteEsquerdo; // Trava exatamente no limite esquerdo
            direcao = 1; // inverte o seu sentido para começar a andar para a direita
        }

        deslocarPara(proximoX); // atualiza a posição horizontal do inimigo no mundo
    }

    // Altera a posição horizontal e ajusta a imagem ao movimento.
    private void deslocarPara(int novoX)
    {
        int deslocamento = novoX - getX(); // calcula o deslocamento exato efetuado neste ciclo
        setLocation(novoX, getY()); // atualiza a localização do inimigo no mundo mantendo a altura
        atualizarImagemMovimento(deslocamento); // atualiza o aspeto visual com base no deslocamento
    }
}
