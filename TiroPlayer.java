import greenfoot.*;

public class TiroPlayer extends Projetil {
    
    public TiroPlayer(int dano) {
        super(dano);
    }
    
    @Override
    protected void checarAcerto() {
        Inimigo inimigoAtingido = (Inimigo) getOneIntersectingObject(Inimigo.class);
        
        if (inimigoAtingido != null) {
            inimigoAtingido.levarDano(dano); 
            if (inimigoAtingido.getWorld() != null) {
            inimigoAtingido.sofrerKnockback(10, this); // Só aplica knockback se ele sobreviveu
            }
            // Remove o tiro do mundo
            if (getWorld() != null) {
                getWorld().removeObject(this);
            }
            
            return;
        }
    }
}