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
    public void takeDamage(int damage){
        this.health = health - damage;
        if(health <= 0){
            health = 0;
        }
        if(damage > 0){
            health =- damage;
        }
    }
    public void heal(int amount){
        this.health += amount;
        if (health > 100){
            health = 100;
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