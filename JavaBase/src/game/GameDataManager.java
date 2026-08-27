package game;

import java.io.*;
import java.util.*;

/**
 * 游戏数据管理器：负责存档和读档
 * 知识点：
 * - 集合：List<GameCharacter> 存储角色列表
 * - IO：使用 BufferedReader / BufferedWriter 读写文件
 * - 异常：throws 声明抛出异常，try-with-resources 自动关闭资源
 * - 自定义异常：读档时格式错误抛 GameException
 */
public class GameDataManager {

    /**
     * 保存游戏进度到文件
     * @param characters 角色列表
     * @param filePath 文件路径
     * @throws IOException 文件写入失败时抛出
     */
    public static void saveGame(List<GameCharacter> characters, String filePath) throws IOException {
        // try-with-resources：自动关闭 BufferedWriter
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (GameCharacter c : characters) {
                // 根据对象类型保存不同格式，便于读档时恢复
                String line = buildSaveLine(c);
                writer.write(line);
                writer.newLine(); // 换行
            }
            System.out.println("游戏已保存到 " + filePath);
        }
    }

    /**
     * 从文件读取游戏进度
     * @param filePath 文件路径
     * @return 角色列表
     * @throws IOException 文件读取失败
     * @throws GameException 文件格式错误
     */
    public static List<GameCharacter> loadGame(String filePath) throws IOException, GameException {
        List<GameCharacter> characters = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                GameCharacter c = parseSaveLine(line);
                characters.add(c);
            }
        }
        System.out.println("游戏已从 " + filePath + " 加载，共 " + characters.size() + " 个角色");
        return characters;
    }

    // 构建存档行：类型:名字:等级:HP:MP:额外属性
    private static String buildSaveLine(GameCharacter c) {
        StringBuilder sb = new StringBuilder();
        if (c instanceof Warrior) {
            sb.append("Warrior");
        } else if (c instanceof Mage) {
            sb.append("Mage");
        } else if (c instanceof Monster) {
            sb.append("Monster");
            sb.append(":").append(c.getName())
              .append(":").append(c.getLevel())
              .append(":").append(c.getHp())
              .append(":").append(c.getMp())
              .append(":").append(((Monster) c).getType());
            return sb.toString();
        } else {
            sb.append("Hero");
        }
        sb.append(":").append(c.getName())
          .append(":").append(c.getLevel())
          .append(":").append(c.getHp())
          .append(":").append(c.getMp());
        if (c instanceof Hero) {
            sb.append(":").append(((Hero) c).getHeroType());
        }
        return sb.toString();
    }

    // 解析存档行
    private static GameCharacter parseSaveLine(String line) throws GameException {
        String[] parts = line.split(":");
        if (parts.length < 5) {
            throw new GameException("存档格式错误：" + line);
        }
        String type = parts[0];
        String name = parts[1];
        int level = Integer.parseInt(parts[2]);
        int hp = Integer.parseInt(parts[3]);
        int mp = Integer.parseInt(parts[4]);

        switch (type) {
            case "Warrior":
                return new Warrior(name, hp, mp, level);
            case "Mage":
                return new Mage(name, hp, mp, level);
            case "Monster":
                if (parts.length >= 6) {
                    return new Monster(name, hp, mp, level, parts[5]);
                }
                return new Monster(name, hp, mp, level, "未知");
            default:
                throw new GameException("未知角色类型：" + type);
        }
    }
}