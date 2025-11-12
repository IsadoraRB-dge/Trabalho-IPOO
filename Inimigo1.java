import greenfoot.*;  


public class Inimigo1 extends Inimigo
{
    
    public  Inimigo1(){
        this.vida = 5;
    }
    
    public void act()
    {
        // 1. VERIFICA E DECREMENTA O TIMER DE ATORDOAMENTO
        if (knockbackTimer > 0) {
            knockbackTimer--; // Decrementa a cada ciclo
            return; // CRÍTICO: Pausa a execução do act(), ignorando o movimento
        }
        
        // 2. SÓ SE MOVIMENTA SE NÃO ESTIVER ATORDOADO
        movimentar();
    }
    
    private void movimentar(){
        move(2);
        if(Greenfoot.getRandomNumber(100) < 10){
            int angulo = Greenfoot.getRandomNumber(90);
            turn(angulo-45);
            
        }
        if(isAtEdge()){
            turn(180);
        }
    }
}
