import greenfoot.*;

public class TelaFimDeJogo extends World
{
    private static final String MUNDO_INICIAL = "TelaInicial";
    
    public TelaFimDeJogo(int pontuacaoFinal, boolean vitoria) 
    {
        super(600, 400, 1);
        
        String titulo;
        String mensagem;

        if (vitoria) {
            titulo = "VITÓRIA! Próxima Fase Desbloqueada!";
            mensagem = "Sua Pontuação Final: " + pontuacaoFinal;
        } else {
            titulo = "FIM DE JOGO (DERROTA)";
            mensagem = "Sua Pontuação: " + pontuacaoFinal + " (Necessário 50 para avançar)";
        }

        showText(titulo, getWidth() / 2, getHeight() / 2 - 80);
        showText(mensagem, getWidth() / 2, getHeight() / 2 - 30);
        showText("Pressione ESPAÇO para retornar ao menu", getWidth() / 2, getHeight() / 2 + 50);
    }
    
    public void act()
    {
        if ("space".equals(Greenfoot.getKey())) {
            // Retorna ao menu inicial (TelaInicial)
            try {
                Class menuClass = Class.forName(MUNDO_INICIAL);
                Greenfoot.setWorld((World) menuClass.getDeclaredConstructor().newInstance());
            } catch (Exception e) {
                System.out.println("Erro ao carregar o menu.");
            }
        }
    }
}