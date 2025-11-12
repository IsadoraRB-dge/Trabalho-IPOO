import greenfoot.*;

public class Fase1 extends MundoBase {
    
    private int inimigosDerrotados1 = 0;
    private final int metaParaInimigo2 = 2; 
    private boolean inimigo2Liberado = false; 
    private int inimigosDerrotados2 = 0;
    private final int INTERVALO_SPAWN_ARMA = 300;
    private int timerSpawnArma = 0;
    private final int LIMITE_MAXIMO_ARMAS = 3;
    private final int META_FASE_COMPLETA = 10;
    
    private int pontuacao = 0;
    private static final int PONTUACAO_META = 80;
    
    public Fase1() {
        super(800, 600, 1); 
        // Adiciona o Jogador (Player)
        addObject(new Player(), getWidth() / 2, getHeight() - 50); 
        // Adiciona os Inimigos Iniciais (2 Inimigo1 para o jogador começar)
        addObject(new Inimigo1(), 100, 100); 
        addObject(new Inimigo1(), 700, 100);
        mostrarPontuacao();
    }
    
    public void act() {
        spawnInimigos();
        
        if (timerSpawnArma > 0) {
            timerSpawnArma--;
        } else {
            spawnArma(); 
            timerSpawnArma = INTERVALO_SPAWN_ARMA; 
        }
        
        checarCondicaoVitoria();
    }
    
    public void adicionarPontuacao(int valor)
    {
        this.pontuacao += valor;
        mostrarPontuacao();
    }
    
    private void mostrarPontuacao()
    {
        showText("", 70, 20); 
        showText("Pontuação: " + this.pontuacao, 70, 20); 
    }
    
    private void checarCondicaoVitoria()
    {
        if (this.pontuacao >= PONTUACAO_META) {
            Greenfoot.setWorld(new TelaFimDeJogo(this.pontuacao, true));
        }
    }
    
    public int getPontuacao() {
        return this.pontuacao;
    }
    
    private void spawnArma() {
        //Verifica se o limite foi atingido
        if (getObjects(Arma.class).size() >= LIMITE_MAXIMO_ARMAS) {
            return; 
        }
        // Spawna a Pistola
        Arma novaArma = new Pistola(); 
        int x = Greenfoot.getRandomNumber(getWidth());
        int y = Greenfoot.getRandomNumber(getHeight());
        // Adiciona a arma no mundo
        addObject(novaArma, x, y);
    }
    
    private void spawnInimigos() {
        if (!inimigo2Liberado) {
            // Se o Inimigo2 não foi liberado, spawna apenas o Inimigo1
            if (getObjects(Inimigo1.class).size() < 3) { // Garante que nunca haja mais de 3 Inimigo1
                if (Greenfoot.getRandomNumber(100) < 1) { // 1% de chance de spawnar
                    addObject(new Inimigo1(), Greenfoot.getRandomNumber(getWidth()), 0);
                }
            }
        } else {
            // Se o Inimigo2 foi liberado, spawna Inimigo2 (e não mais Inimigo1)
            if (getObjects(Inimigo2.class).size() < 3) { // Garante que nunca haja mais de 3 Inimigo2
                if (Greenfoot.getRandomNumber(150) < 1) { 
                    addObject(new Inimigo2(), Greenfoot.getRandomNumber(getWidth()), 0);
                }
            }
        }
    }

    @Override
    public void inimigoFoiDerrotado(Inimigo inimigoMorto) {
    
        // Contagem dos inimigos
        if (inimigoMorto instanceof Inimigo1) {
            inimigosDerrotados1++;
        } else if (inimigoMorto instanceof Inimigo2) { 
            inimigosDerrotados2++;
        }
    
        // Lógica de Transição interna (Inimigo1 -> Inimigo2)
        // Executa quando a meta do Inimigo1 é atingida
        if (!inimigo2Liberado && inimigosDerrotados1 >= metaParaInimigo2) {
            inimigo2Liberado = true; // Sinaliza que só nascerá Inimigo2 no spawnInimigos()
            return; // Sai após a transição interna
        }
    
        // 3. Lógica de Transição externa (Vitória da Fase1 -> Fase2)
        if (inimigo2Liberado && inimigosDerrotados2 >= META_FASE_COMPLETA) {
            return;
        }
    }
}