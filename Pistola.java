import greenfoot.*;

public class Pistola extends Arma {
    
    public Pistola(){
        this.dano = 5;
        this.alcance = 300;
        this.taxaDeTiro =60;
    }
    
    @Override
    
    public void usar (Actor portador){
        if(portador instanceof Player){
            this.taxaDeTiro = 1; 
        }else if(portador instanceof Inimigo) {
            this.taxaDeTiro = 20;
        }
        
        if(!podeAtirar()){
           return;
        }
        
        int rotacao = -1;
        
        if(portador instanceof Player){
            if(Greenfoot.isKeyDown("right")) rotacao = 0; 
            if(Greenfoot.isKeyDown("up")) rotacao = 270; 
            if(Greenfoot.isKeyDown("left")) rotacao = 180; 
            if(Greenfoot.isKeyDown("down")) rotacao = 90; 
            
            if(Greenfoot.isKeyDown("up") && Greenfoot.isKeyDown("right")) rotacao = 315;
            if(Greenfoot.isKeyDown("down") && Greenfoot.isKeyDown("right")) rotacao = 45;
            if(Greenfoot.isKeyDown("down") && Greenfoot.isKeyDown("left")) rotacao = 135;
            if(Greenfoot.isKeyDown("up") && Greenfoot.isKeyDown("left")) rotacao = 225;
            
            if(rotacao == -1){
                return;
            }
        } else if (portador instanceof Inimigo){
            rotacao = portador.getRotation();
        }else{
            return;
        }
        
        Projetil tiro;
        
        if (portador instanceof Player) {
            tiro = new TiroPlayer(this.dano);
        } else if (portador instanceof Inimigo) {
            tiro = new TiroInimigo(this.dano);
        }else{
            return;
        }
        
        if (portador.getWorld() != null){
            portador.getWorld().addObject(tiro, portador.getX(), portador.getY());
            tiro.setRotation(rotacao);
        }
        
        resetarCooldown();
    }
}
