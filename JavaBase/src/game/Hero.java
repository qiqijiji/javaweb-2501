package game;

/**
 * 英雄基类，继承 GameCharacter
 * 知识点：
 * - 继承：使用 extends，子类拥有父类非私有成员
 * - super 调用父类构造方法，必须放在第一行
 * - 方法重写：重写父类抽象方法 attack，提供基础攻击实现
 */
public class Hero extends GameCharacter {
    private String heroType; // 职业：战士/法师

    public Hero(String name, int hp, int mp, int level, String heroType) {
        super(name, hp, mp, level); // 调用父类构造
        this.heroType = heroType;
    }

    // 重写抽象方法：英雄的普通攻击
    @Override
    public void attack(GameCharacter target) {
        int damage = 10 + level * 2;
        System.out.println(name + " 使用普通攻击，造成 " + damage + " 点伤害");
        target.takeDamage(damage);
    }

    public String getHeroType() {
        return heroType;
    }
}