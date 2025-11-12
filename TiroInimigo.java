import greenfoot.*;

public class TiroInimigo extends Projetil {
    
    public TiroInimigo(int dano) {
        super(dano);
    }
    
    @Override
    protected void checarAcerto() {
        Player jogadorAtingido = (Player) getOneIntersectingObject(Player.class);
        
        if (jogadorAtingido != null) {
            jogadorAtingido.levarDano(dano); 
            if (jogadorAtingido.getWorld() != null) {
            jogadorAtingido.sofrerKnockback(5, this); 
            }
            // Remove o tiro do mundo
            if (getWorld() != null) {
                getWorld().removeObject(this);
            }
        }
    }
}
