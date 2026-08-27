package game;

/**
 * 战士英雄：继承 Hero，实现 Skillable 接口
 * 知识点：
 * - 继承 + 接口实现：一个类可以同时继承父类和实现接口
 * - 方法重写：战士攻击方式不同，伤害更高
 * - 接口方法实现：必须实现接口中所有抽象方法
 */
public class Warrior extends Hero implements Skillable {

    public Warrior(String name, int hp, int mp, int level) {
        super(name, hp, mp, level, "战士");
    }

    // 重写攻击：战士物理攻击更强
    @Override
    public void attack(GameCharacter target) {
        int damage = 15 + level * 3;
        System.out.println(name + " 挥动巨剑，造成 " + damage + " 点物理伤害");
        target.takeDamage(damage);
    }

    // 实现接口中的技能方法
    @Override
    public void useSkill(GameCharacter target) {
        int damage = 30 + level * 5;
        System.out.println(name + " 释放技能【旋风斩】，造成 " + damage + " 点伤害");
        target.takeDamage(damage);
    }

    @Override
    public String getSkillName() {
        return "旋风斩";
    }
}