import greenfoot.*;

// Classe base para todos os tiros e projéteis
public abstract class Projetil extends Actor {
    protected final int dano;
    protected final int VELOCIDADE_TIRO = 8;
    
    public Projetil(int dano) {
        this.dano = dano;
    }
    
    public void act() {
        move(VELOCIDADE_TIRO);
        checarAcerto(); 
        
        if (getWorld() == null) {
            return; 
        }
        
        if (isAtEdge()) {
            getWorld().removeObject(this);
        }
    }
    
    // Método abstrato que forçará as subclasses a definir o alvo
    protected abstract void checarAcerto();
}
