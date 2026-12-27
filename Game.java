class Player{
    private String name;
    private int health;
    Player(String name, int health){
        this.name = name;
        this.health = health;
    }
    public String getName(){
        return this.name;
    }
    public int getHealth(){
        return this.health;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setHealth(int health){
        this.health = health;
    }
    public void takeDamage(int damage){
        if (damage > 0) {
            this.health = health - damage;
        }
    }
    public void heal(int amount){
        if(health < 0){
            this.health = 0;
        }
    }
}

public class Game{
    public static void main(String[] args) {
        Player p1 = new Player("Alex", 100);
        
        p1.takeDamage(30);
        p1.heal(10);
        System.out.println(p1.getHealth());

        p1.takeDamage(200);
        System.out.println(p1.getHealth());

        p1.heal(150);
        System.out.println(p1.getHealth());
    }
}