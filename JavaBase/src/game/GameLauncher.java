package game;

import java.io.IOException;
import java.util.*;

/**
 * 游戏主程序：演示基础语法、流程控制、集合遍历、多态、接口、异常处理
 * 知识点覆盖：
 * - 变量与数据类型
 * - 数组
 * - 运算符（算术、关系、逻辑、三元）
 * - 流程控制（if-else、switch、for、while）
 * - 集合（ArrayList、HashMap、遍历）
 * - 多态（父类引用指向子类对象）
 * - 接口（Skillable、Healable）
 * - 异常处理（try-catch、throws）
 */
public class GameLauncher {

    public static void main(String[] args) {
        // ========== 1. 基础语法演示 ==========
        System.out.println("=== 基础语法演示 ===");

        // 变量与数据类型
        int playerLevel = 3;                 // 整型
        double damageMultiplier = 1.5;       // 浮点型
        boolean isGameRunning = true;        // 布尔型
        char gameMode = 'A';                 // 字符型
        String gameTitle = "英雄打怪兽";      // 引用类型 String

        // 运算符
        int totalHp = 200 + 150;             // 算术运算符 +
        int averageHp = totalHp / 2;         // 除法
        int remainHp = totalHp % 3;          // 取余
        boolean canChallenge = (playerLevel >= 3) && (totalHp > 100); // 逻辑与
        String difficulty = playerLevel >= 5 ? "困难" : "普通";        // 三元运算符

        System.out.println("游戏：" + gameTitle + "，模式：" + gameMode);
        System.out.println("平均HP：" + averageHp + "，余数：" + remainHp);
        System.out.println("能否挑战：" + canChallenge + "，难度：" + difficulty);

        // 数组：存储怪物名称
        String[] monsterNames = {"哥布林", "史莱姆", "骷髅兵"};

        // ========== 2. 流程控制 ==========
        System.out.println("\n=== 流程控制演示 ===");

        // if-else
        if (playerLevel < 3) {
            System.out.println("等级不足，无法进入游戏");
            return;
        } else {
            System.out.println("欢迎进入游戏，你的等级：" + playerLevel);
        }

        // switch：模拟选择英雄职业
        String chosenHero = "mage"; // 这里可以改成从参数读取，但为了演示固定
        Hero hero;
        switch (chosenHero) {
            case "warrior":
                hero = new Warrior("亚瑟", 200, 50, playerLevel);
                break;
            case "mage":
                hero = new Mage("安琪拉", 150, 100, playerLevel);
                break;
            default:
                hero = new Warrior("默认战士", 180, 40, playerLevel);
        }
        System.out.println("你选择的英雄是：" + hero.getName() + "，职业：" + hero.getHeroType());

        // ========== 3. 创建怪物列表（集合） ==========
        System.out.println("\n=== 创建怪物 ===");
        List<GameCharacter> monsters = new ArrayList<>();
        // for循环：根据数组创建怪物
        for (int i = 0; i < monsterNames.length; i++) {
            int hp = 50 + i * 30;
            int level = 1 + i;
            monsters.add(new Monster(monsterNames[i], hp, 0, level, "普通"));
        }
        // 增强for遍历数组并显示
        for (String name : monsterNames) {
            System.out.println("怪物：" + name);
        }

        // ========== 4. 战斗循环（while + 多态） ==========
        System.out.println("\n=== 战斗开始 ===");
        int round = 1;
        while (isGameRunning && !monsters.isEmpty()) {
            System.out.println("\n--- 第 " + round + " 回合 ---");
            // 英雄攻击第一个怪物（多态：GameCharacter引用指向Monster）
            GameCharacter target = monsters.get(0);
            hero.attack(target);

            // 如果怪物死亡，移除
            if (!target.isAlive()) {
                System.out.println(target.getName() + " 被击败，移出战场！");
                monsters.remove(target);
            }

            // 怪物反击
            if (!monsters.isEmpty()) {
                monsters.get(0).attack(hero);
            }

            // 检查英雄状态
            if (!hero.isAlive()) {
                System.out.println(hero.getName() + " 阵亡，游戏失败！");
                isGameRunning = false;
            }

            // 防止无限循环，最多10回合（演示break）
            if (round >= 10) {
                System.out.println("超过10回合，战斗超时！");
                break;
            }
            round++;
        }

        if (hero.isAlive() && monsters.isEmpty()) {
            System.out.println("\n所有怪物被击败，英雄胜利！");
        }

        // ========== 5. 接口使用 ==========
        System.out.println("\n=== 接口与技能演示 ===");
        if (hero instanceof Skillable) {
            Skillable skillHero = (Skillable) hero; // 向上转型为接口类型
            System.out.println("英雄拥有技能：" + skillHero.getSkillName());
            // 如果有剩余怪物，使用技能攻击
            if (!monsters.isEmpty()) {
                skillHero.useSkill(monsters.get(0));
            }
        }
        if (hero instanceof Healable) {
            Healable healer = (Healable) hero;
            healer.heal(20); // 治疗
        }

        // ========== 6. 集合遍历与Map ==========
        System.out.println("\n=== 集合遍历 ===");
        // 使用增强for遍历怪物列表
        for (GameCharacter monster : monsters) {
            monster.showStatus();
        }
        // 使用Iterator遍历
        Iterator<GameCharacter> iterator = monsters.iterator();
        while (iterator.hasNext()) {
            System.out.println("Iterator遍历到：" + iterator.next().getName());
        }
        // 使用Lambda遍历（Java 8+）
        System.out.println("Lambda遍历：");
        monsters.forEach(m -> System.out.println("  " + m.getName()));

        // HashMap存储英雄属性
        Map<String, Integer> heroStats = new HashMap<>();
        heroStats.put("HP", hero.getHp());
        heroStats.put("MP", hero.getMp());
        heroStats.put("Level", hero.getLevel());
        System.out.println("英雄属性Map：" + heroStats);
        // 遍历Map
        for (Map.Entry<String, Integer> entry : heroStats.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }

        // ========== 7. 异常处理与IO存档 ==========
        System.out.println("\n=== 存档与读档演示 ===");
        // 保存当前队伍（包括英雄和剩余怪物）
        List<GameCharacter> party = new ArrayList<>();
        party.add(hero);
        party.addAll(monsters);
        String saveFile = "game_save.txt";
        try {
            GameDataManager.saveGame(party, saveFile);
        } catch (IOException e) {
            System.out.println("存档失败：" + e.getMessage());
        }

        // 读档
        try {
            List<GameCharacter> loaded = GameDataManager.loadGame(saveFile);
            System.out.println("读档成功，读取到的角色：");
            for (GameCharacter c : loaded) {
                c.showStatus();
            }
            // 演示自定义异常：可以尝试加载一个不存在的文件
            // GameDataManager.loadGame("not_exist.txt");
        } catch (IOException e) {
            System.out.println("读档IO异常：" + e.getMessage());
        } catch (GameException e) {
            System.out.println("读档格式异常：" + e.getMessage());
        } finally {
            // finally块：无论是否异常都执行
            System.out.println("存档/读档操作结束");
        }

        // 演示自定义异常：故意加载损坏文件（可选，注释掉避免文件不存在）
        // 可以创建一个坏文件测试
        // try {
        //     GameDataManager.loadGame("bad_save.txt");
        // } catch (GameException e) {
        //     System.out.println("捕获自定义异常：" + e.getMessage());
        // } catch (IOException e) {
        //     e.printStackTrace();
        // }

        System.out.println("\n=== 游戏结束 ===");
    }
}