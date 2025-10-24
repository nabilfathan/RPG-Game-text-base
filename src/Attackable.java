public interface Attackable {
    int attack();
    int useSkill();
    void takeDamage(int damage);
    boolean isAlive();
}
