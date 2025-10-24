
import java.util.Scanner;

public class Battlesystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        Warrior warrior = new Warrior ("Mahmud", 100, 50, 100);
        Enemy enemy = new Enemy ("Thanos", 150, 20, 80);
        System.out.println();
        System.out.println("Pertandingan dimulaii......");
        int round = 1;

        while (warrior.isAlive() && enemy.isAlive()){
            System.out.println("==============================");
            System.out.println("Round " + round);
            System.out.println();

            if(enemy.isAlive()){
                System.out.println("Terima serangan ini......" + warrior.getName());
                int enemyAttack = enemy.attack();
                warrior.takeDamage(enemyAttack);
                System.out.println(warrior.getName() + " menerima damage " + enemyAttack + ", sisa hp: " + warrior.getHp());
            
            }

            if(warrior.isAlive()){
              
                System.out.println();
                System.out.println("Giliran " + warrior.getName() + " menyerang.........");
                System.out.println("Pilih Serangan");
                System.out.println("1. Physical Attack");
                System.out.println("2. Special Attack");

                int attackChoice = scanner.nextInt();

                switch(attackChoice){
                    case 1: {
                        int warriorAttack = warrior.attack();
                        enemy.takeDamage(warriorAttack);
                        System.out.println(enemy.getName() + " menerima damage " + warriorAttack + ", sisa hp: " + enemy.getHp());
                        break;
                    }
                    case 2:  {
                        int warriorUseSkill = warrior.useSkill();
                        enemy.takeDamage(warriorUseSkill);
                        System.out.println(enemy.getName() + " menerima damage " + warriorUseSkill + ", sisa hp: " + enemy.getHp());
                        break;
                    }

                }  
            }
           
            System.out.println();
            round++;
        }
        if (!warrior.isAlive()){
                System.out.println("Anda kalah........");
        }
        else if (!enemy.isAlive()){
                System.out.println("Selamat Anda Menangggggg!!!!");
        }
    }
}
