package game;

/**
 * 怪兽类：继承 GameCharacter
 * 知识点：继承抽象类必须实现所有抽象方法
 */
public class Monster extends GameCharacter {
    private String type; // 怪兽类型：普通、精英等

    public Monster(String name, int hp, int mp, int level, String type) {
        super(name, hp, mp, level);
        this.type = type;
    }

    @Override
    public void attack(GameCharacter target) {
        int damage = 10 + level * 2;
        System.out.println(name + "(" + type + ") 发动攻击，造成 " + damage + " 点伤害");
        target.takeDamage(damage);
    }

    public String getType() {
        return type;
    }
}