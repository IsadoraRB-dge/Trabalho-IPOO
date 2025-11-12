import greenfoot.*;
import java.util.List;

/**
 * Inimigo2 - Persegue o jogador ativamente.
 */
public class Inimigo2 extends Inimigo
{
    private static final int VELOCIDADE_PERSEGUICAO = 2;
    private int danoAtaque = 1;
    private int cooldown = 0;
    private final int COOLDOWN_MAXIMO = 30;
    private Arma armaColetada = null;
    
    public Inimigo2(){
        this.vida = 8;
        //setImage(""); 
    }
    
    public void act()
    {
        // Lógica de Atordoamento (Stagger)
        if (knockbackTimer > 0) {
            knockbackTimer--;
            return;
        }
        //Checa se o Inimigo2 foi removido durante o ciclo
        if (getWorld() == null) {
            return;
        }
        checarPickupArma();
        atacarJogador();
        // Lógica de Movimento: Só persegue se não tiver arma ou se estiver longe do alcance
        if (this.armaColetada == null || !pertoDoAlcance()) {
            movimentarPerseguindo();
        }

        if(isAtEdge()){
            turn(180);
        }
    }
    
    private void atacarJogador(){
    
        // Tenta atacar com arma (se tiver uma)
        if (this.armaColetada != null) {
            atirarComArma();
            return; 
        }
    
        // Caso não tenha arma, verifica o cooldown corpo a corpo
        if (cooldown > 0) {
            cooldown--;
            return;
        }
    
        // Ataque de Colisão Padrão (corpo a corpo)
        Player jogador = (Player) getOneIntersectingObject(Player.class);
    
        if (jogador != null) {
            jogador.levarDano(danoAtaque);
            // Garante que o Player ainda existe antes do knockback
            if (jogador.getWorld() != null) {
            jogador.sofrerKnockback(10, this);
            }
            cooldown = COOLDOWN_MAXIMO;
        }
    }
    
    private boolean pertoDoAlcance() {
        // Se o mundo for nulo, saia imediatamente.
        if (getWorld() == null) {
            return false;
        }
        if (this.armaColetada == null) {
            return false;
        }
        
        List<Player> jogadores = getWorld().getObjects(Player.class);
        
        if (!jogadores.isEmpty()) {
            Player jogador = jogadores.get(0);
            int distancia = (int) Math.hypot(getX() - jogador.getX(), getY() - jogador.getY());
            return distancia <= this.armaColetada.alcance;
        }
        return false;
    }
    
    private void checarPickupArma() {
        if (this.armaColetada != null) {
            return;
        }
    
        Arma arma = (Arma) getOneIntersectingObject(Arma.class);
    
        if (arma != null) {
            this.armaColetada = arma;
            // Verifica o mundo antes de remover
            if (getWorld() != null) {
            getWorld().removeObject(arma);
            }
            System.out.println("Inimigo 2 pegou a arma: " + arma.getClass().getName());
        }
    }
    
    /**
     * Implementa o comportamento de perseguição ao jogador.
     */
    private void movimentarPerseguindo(){
        if (getWorld() == null) {
            return;
        }
        
        List<Player> jogadores = getWorld().getObjects(Player.class);
        
        if (!jogadores.isEmpty()) {
            Player jogador = jogadores.get(0);
            turnTowards(jogador.getX(), jogador.getY());
            move(VELOCIDADE_PERSEGUICAO);
        }
    }
    
    
    private void atirarComArma() {
        if (getWorld() == null) {
            return;
        }
        
        List<Player> jogadores = getWorld().getObjects(Player.class);
        
        if (!jogadores.isEmpty()) {
            Player jogador = jogadores.get(0);
            
            turnTowards(jogador.getX(), jogador.getY());
            
            // Verifica a arma antes de usar
            if (this.armaColetada != null) {
                this.armaColetada.usar(this);
            }
        }
    }
}