import greenfoot.*;


public class Botao extends Entidade
{
    private boolean pressionado; // guarda o estado atual do botão (true se estiver premido, false caso contrário)
    private GreenfootImage imagemAtiva; // guarda a imagem do botão quando está ativo/verde
    private GreenfootImage imagemInativa; // guarda a imagem do botão quando está inativo/vermelho

<<<<<<< HEAD
    // Prepara as imagens do botão e começa no estado não pressionado.
    public Botao()
=======
    public Botao() // construtor padrão da classe Botao
>>>>>>> 91e474279f3a60ed9d0e41a78e24ae72f5b4ebc4
    {
        pressionado = false; // inicializa o botão como não pressionado
        // carrega as duas imagens apenas uma vez por botão
        imagemAtiva = new GreenfootImage("botaoverde.png"); 
        imagemInativa = new GreenfootImage("botaovermelho.png"); 
        imagemAtiva.scale(60, 20); 
        imagemInativa.scale(60, 20); 
        atualizarImagem(); // define a imagem inicial com base no estado
    }

    // Verifica se há um agente em cima e atualiza o estado do botão.
    @Override
    public void act()
    {
        boolean novoEstado = temAgenteEmCima(); // verifica se algum agente está em cima do botão

        // só altera a imagem quando o botão muda de estado
        if (novoEstado != pressionado)
        {
            pressionado = novoEstado;
            atualizarImagem();
        }
    }

    // Confirma se os pés de algum agente estão sobre o botão.
    private boolean temAgenteEmCima()
    {
        int metadeLargura = getImage().getWidth() / 2; // calcula a metade da largura do botão
        int metadeAltura = getImage().getHeight() / 2; // calcula a metade da altura do botão

        for (Agente agente : getWorld().getObjects(Agente.class))
        {
            int pes = agente.getY() + agente.getImage().getHeight() / 2; // calcula a coordenada vertical dos pés do agente

            // verifica a posição horizontal e a altura dos pés
            boolean alinhado = agente.getX() >= getX() - metadeLargura && agente.getX() <= getX() + metadeLargura; // verifica se o agente está centrado na largura do botão

            boolean pesNoBotao = pes >= getY() - metadeAltura && pes <= getY() + metadeAltura + 2; // verifica se os pés estão encostados ao topo do botão

            if (alinhado && pesNoBotao)
            {
                return true; // retorna verdadeiro se o agente estiver a piscar/pressionar o botão
            }
        }

        return false; // retorna falso se nenhum agente estiver no botão
    }

    // Mostra a imagem verde ou vermelha conforme o estado do botão.
    private void atualizarImagem()
    {
        if (pressionado)
        {
            setImage(imagemAtiva); // mostra a imagem verde se tiver a ser pressionado
        }
        else
        {
            setImage(imagemInativa); // se não mostra vermelho
        }
    }

    public boolean estaPressionado()
    {
        return pressionado; // método público para permitir que o mundo saiba se o botão está ativo
    }
}
