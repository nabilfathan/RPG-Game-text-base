public class Character implements Attackable {
    private String name;
    private int hp;
    private int attackPower;
    private int defense;

    public Character(String name, int hp, int attackPower, int defense) {
        this.name = name;
        this.hp = hp;
        this.attackPower = attackPower;
        this.defense = defense;
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public int getHp(){
        return hp;
    }

    public void setHp(int hp){
        this.hp = hp;
    }

    public int getAttackPower(){
        return attackPower;
    }

    public void setAttackPower(int attackPower){
        this.attackPower = attackPower;
    }

    public int getDefense(){
        return defense;
    }

    public void setDefense(int defense){
        this.defense = defense;
    }

    
    public int attack(){
        System.out.println(getName() + " menyerang....");
        return attackPower;
    }
   
    public int useSkill(){
         System.out.println("Serangan yang karetnya duaaa!!!!!!!!");
        return attackPower * 2;
    }
    
    public void takeDamage (int damage){
        hp -= damage;
        if (hp < 0){
            hp = 0;
        }
    }

    public boolean isAlive(){
        return hp > 0;
    }

}
