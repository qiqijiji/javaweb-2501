package game;

/**
 * 技能接口
 * 知识点：
 * - 接口使用 interface 关键字定义
 * - 接口中方法默认 public abstract，可省略
 * - 实现类必须实现所有抽象方法
 */
public interface Skillable {
    void useSkill(GameCharacter target);
    String getSkillName();
}