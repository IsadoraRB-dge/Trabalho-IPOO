import lang.stride.*;
import java.util.*;
import greenfoot.*;

/**
 * 
 */
public class Player extends Actor
{
    private Item itemEquipado;
    private Arma armaColetada = null;
    private int velocidade = 2;
    private int vida = 10;
    
    public void act()
    {
        mover();
        Ataque();
        checarPickupArma();
    }
    
    public Player(){
        this.itemEquipado = new Porrete(); //Magia da classe abstract
        vida = 10;
    }
    
    
    private void mover(){
        int novoX = getX();
        int novoY = getY();
        boolean moveu = false;

        // Calcula a nova posição desejada
        if(Greenfoot.isKeyDown("w")){
            novoY -= velocidade;
            moveu = true;
        }
        if(Greenfoot.isKeyDown("s")){
            novoY += velocidade;
            moveu = true;
        }
        if(Greenfoot.isKeyDown("a")){
            novoX -= velocidade;
            moveu = true;
        }
        if(Greenfoot.isKeyDown("d")){
            novoX += velocidade;
            moveu = true;
        }
        // Tenta mover para a nova posição
        if (moveu) {
            // Move o ator temporariamente para a nova posição
            setLocation(novoX, novoY);
            // Checa se há colisão com a Parede
            if (getOneIntersectingObject(Parede.class) != null) {
            // Se colidiu, volta imediatamente para a posição anterior
            setLocation(getX() - (novoX - getX()), getY() - (novoY - getY()));
            }
            // Se não colidiu, ele permanece na nova posição (novoX, novoY)
        }
    }
    
    private void Ataque(){
        String teclaPressionada = Greenfoot.getKey();
        if (teclaPressionada != null && teclaPressionada.equals("x")) {
            System.out.println("2. TENTANDO ATAQUE DISPARADO!");
            // Usa a Arma Coletada (se houver)
            if(this.armaColetada != null){
                this.armaColetada.usar(this); 
            } 
            // Usa o Porrete (Item padrão)
            else if (this.itemEquipado != null){ 
            this.itemEquipado.atacar(this);
            }
        }
    }
    
    //O item, na hora de atacar, precisa calcular os inimigos por perto. porem 
    //esse método getObjectsInRange é proteted na classe Actor. Por isso fiz isso
    public List<Inimigo> getInimigosNoAlcance(int alcance) {
        // Esta chamada é VÁLIDA, pois estamos DENTRO
        // da classe Jogador, que é um Actor.
        return getObjectsInRange(alcance, Inimigo.class);
    }
    
    
    public void levarDano(int dano) {
        this.vida -= dano; // Reduz a vida
        System.out.println("Jogador levou " + dano + " de dano. Vida restante: " + this.vida); 

        if (this.vida <= 0) {
            morrer();
        }
    }
    
    // Sofrer Knockback (para ser empurrado pelo Inimigo2)
    public void sofrerKnockback(int distancia, Actor atacante) {
        turnTowards(atacante.getX(), atacante.getY());
        turn(180);
        move(distancia);
    }
    
    // Morte do Jogador
    private void morrer() {
    System.out.println("GAME OVER! O jogador morreu.");
    
    if (getWorld() != null) {
        // Pega a pontuação do mundo atual (Fase1)
        if (getWorld() instanceof Fase1) {
            int pontuacaoAtual = ((Fase1)getWorld()).getPontuacao();
            //TelaFimDeJogo passando false (Derrota)
            Greenfoot.setWorld(new TelaFimDeJogo(pontuacaoAtual, false));
        } else {
            // Caso especial (se não estiver na Fase1)
            Greenfoot.setWorld(new TelaFimDeJogo(0, false));
        }
        
        // Remove o jogador do mundo original
        getWorld().removeObject(this);
        }
    }

    private void checarPickupArma() {
        Arma arma = (Arma) getOneIntersectingObject(Arma.class);
        if (arma != null) {
            // Se já tiver uma arma coletada, dropa a antiga antes de pegar a nova
            if (this.armaColetada != null) {
                getWorld().addObject(this.armaColetada, getX(), getY()); 
            }
            this.armaColetada = arma; // Equipa a nova arma
            getWorld().removeObject(arma); // Remove a arma do chão
            System.out.println("Player pegou a arma: " + arma.getClass().getName());
        }
    }
}
