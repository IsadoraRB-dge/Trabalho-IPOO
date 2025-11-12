import greenfoot.*;

public abstract class Inimigo extends Actor {
    
    
    protected int vida = 30; // 'protected' deixa as classes filhas mudarem

    protected int knockbackTimer = 0;
    protected final int DURACAO_STAGGER = 10; // Pausa a IA por 10 ciclos
    
    public abstract void act(); 

    // Todos os inimigos PODEM levar dano
    public void levarDano(int dano) {
        this.vida = this.vida - dano;
        if (this.vida <= 0) {
            morrer();
        }
    }

    // Todos os inimigos PODEM sofrer knockback
    public void sofrerKnockback(int distancia, Actor atacante) {
        if (getWorld() == null) return; // Segurança contra objetos removidos
        
        turnTowards(atacante.getX(), atacante.getY());
        turn(180); // Vira para o lado oposto
        move(distancia); // Move (Knockback)
        
        // CRÍTICO: Inicia o timer para PAUSAR o movimento
        knockbackTimer = DURACAO_STAGGER;
    }

    // Todos os inimigos PODEM morrer
    protected void morrer() {
    // 🛑 CRÍTICO: Checa se o ator ainda está no mundo ANTES de tentar acessar o mundo.
    if (getWorld() != null) { 
        
        // 1. Notifica o mundo (Fase1/MundoBase) sobre a derrota 
        //    (Isto deve vir ANTES da remoção!)
        MundoBase mundo = (MundoBase) getWorld();
        mundo.inimigoFoiDerrotado(this); 
        
        // 2. Remove o objeto de forma segura.
        // ESTA LINHA (equivalente à sua linha 44) agora só é executada se o ator estiver no mundo.
        getWorld().removeObject(this); 
    }
    // Se o getWorld() for null, o objeto já foi removido (pela lógica de tiro),
    // e o método simplesmente retorna, evitando o NullPointerException.
    }   
    
}
