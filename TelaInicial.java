import greenfoot.*;

public class TelaInicial extends World
{
    /**
     * Construtor para a classe TelaInicial.
     * Define o tamanho do mundo e adiciona textos de instrução.
     */
    public TelaInicial()
    {    
        super(600, 400, 1); 
        showText("Joguinho", getWidth() / 2, 80);
        showText("Instruções:", getWidth() / 2, 150);
        showText("Movimento: Teclas WASD", getWidth() / 2, 190);
        showText("Ataque: Tecla X", getWidth() / 2, 220);
        showText("Direção do Tiro: Teclas de Seta (↑ ↓ ← →)", getWidth() / 2, 250);
        showText("Pressione ENTER para começar...", getWidth() / 2, 350);
    }
    
    /**
     * O método 'act' é chamado continuamente e é usado para verificar comandos.
     */
    public void act()
    {
        if (Greenfoot.isKeyDown("enter"))
        {
            // Inicia o jogo, mudando para o mundo da Fase1
            Greenfoot.setWorld(new Fase1());
        }
    }
}
