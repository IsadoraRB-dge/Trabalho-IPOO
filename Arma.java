import greenfoot.*;

public abstract class Arma extends Actor {
    
    protected int dano;
    protected int alcance;
    protected int taxaDeTiro;       // O número de ciclos entre disparos
    private int cooldownAtual = 0;  // Contador regressivo
    
    // Método que toda arma terá para ser usada pelo portador
    public abstract void usar(Actor portador);
    
    public boolean podeAtirar() {
        if (cooldownAtual > 0) {
            cooldownAtual--;
            return false; // Não está pronta
        }
        return true; // Pronta para atirar
    }
    
    public void resetarCooldown() {
        this.cooldownAtual = this.taxaDeTiro;
    }
}
