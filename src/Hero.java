public class Hero extends Character {

    public Hero(String name, int hp, int attackPower, int defense){
        super(name, hp, attackPower, defense);
    }

    @Override
    public int attack(){
        System.out.println("Warrior menyerang....");
        return getAttackPower();
    }

    @Override
    public int useSkill(){
        System.out.println("Serangan Yang karetnya dua (spesial)!!!!!!!!");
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
