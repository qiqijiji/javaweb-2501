package game;

/**
 * 法师英雄：继承 Hero，实现 Skillable 和 Healable 两个接口
 * 知识点：
 * - 多接口实现：一个类可以实现多个接口，用逗号分隔
 * - 方法重写：法师攻击消耗MP，伤害类型为魔法
 * - 接口多态：法师对象可以赋值给 Skillable 或 Healable 引用
 */
public class Mage extends Hero implements Skillable, Healable {

    public Mage(String name, int hp, int mp, int level) {
        super(name, hp, mp, level, "法师");
    }

    // 重写攻击：消耗MP的魔法攻击
    @Override
    public void attack(GameCharacter target) {
        if (mp >= 5) {
            mp -= 5;
            int damage = 20 + level * 2;
            System.out.println(name + " 发射魔法弹，消耗5MP，造成 " + damage + " 点魔法伤害");
            target.takeDamage(damage);
        } else {
            System.out.println(name + " MP不足，无法攻击！");
        }
    }

    // 实现 Skillable 接口
    @Override
    public void useSkill(GameCharacter target) {
        if (mp >= 20) {
            mp -= 20;
            int damage = 40 + level * 5;
            System.out.println(name + " 释放技能【火球术】，消耗20MP，造成 " + damage + " 点伤害");
            target.takeDamage(damage);
        } else {
            System.out.println(name + " MP不足，无法释放技能！");
        }
    }

    @Override
    public String getSkillName() {
        return "火球术";
    }

    // 实现 Healable 接口
    @Override
    public void heal(int amount) {
        hp += amount;
        System.out.println(name + " 治疗自己，恢复 " + amount + " HP，当前HP = " + hp);
    }
}