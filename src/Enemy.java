public class Enemy extends Character {

    public Enemy(String name, int hp, int attackPower, int defense) {
        super (name, hp, attackPower, defense);
    }

    @Override
    public int attack(){
        System.out.println(getName() + " menyerang....");
        return getAttackPower();
    }

    @Override
    public int useSkill(){
        System.out.println("Serangan power strike!!!!!!!!");
        setHp(getHp() - 5);
        return getAttackPower() * 2;
    }

    @Override
    public void takeDamage(int damage){
        setHp(getHp() - damage);
        if (getHp() < 0) setHp(0);
    }

    @Override
    public boolean isAlive(){
        return getHp() > 0;
    }

    
}
