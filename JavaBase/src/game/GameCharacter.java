
package game;

/**
 * 抽象类：所有游戏角色的基类
 * 知识点：
 * - 抽象类：使用 abstract 关键字，不能被实例化，可包含抽象方法和具体方法
 * - 封装：字段使用 protected（子类可访问），并通过 getter/setter 控制外部访问
 * - 抽象方法：子类必须实现，体现“规范”
 */
public abstract class GameCharacter {
    // 保护字段：子类可以直接访问，体现继承的访问权限
    protected String name;
    protected int hp;
    protected int mp;
    protected int level;

    // 构造方法：初始化角色属性
    public GameCharacter(String name, int hp, int mp, int level) {
        this.name = name;
        this.hp = hp;
        this.mp = mp;
        this.level = level;
    }

    // 抽象方法：攻击，子类必须重写
    public abstract void attack(GameCharacter target);

    // 具体方法：受到伤害
    public void takeDamage(int damage) {
        // 演示简单的防御：如果伤害为负数则忽略（可演示条件判断）
        if (damage <= 0) {
            System.out.println(name + " 无视了这次攻击");
            return;
        }
        this.hp -= damage;
        System.out.println(name + " 受到 " + damage + " 点伤害，剩余HP = " + hp);
        if (hp <= 0) {
            hp = 0;
            System.out.println(name + " 被击败了！");
        }
    }

    // 判断是否存活
    public boolean isAlive() {
        return hp > 0;
    }

    // 显示状态
    public void showStatus() {
        System.out.println("[" + name + "] HP=" + hp + " MP=" + mp + " Level=" + level);
    }

    // getter / setter 封装
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public int getMp() {
        return mp;
    }

    public void setMp(int mp) {
        this.mp = mp;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }
}