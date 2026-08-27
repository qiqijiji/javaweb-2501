# Java基础复习—— 英雄打怪兽游戏版

## 设计思想

所有Java核心知识点都融入一个简单的“英雄打怪兽”游戏项目中，通过编写和运行游戏代码来复习基础语法、面向对象、集合、异常和IO。

## 文件结构

java-game-review/
├── README.md
└── game/
├── GameCharacter.java (抽象类：角色基类)
├── Hero.java (英雄基类)
├── Warrior.java (战士英雄)
├── Mage.java (法师英雄)
├── Monster.java (怪兽)
├── Skillable.java (技能接口)
├── Healable.java (治疗接口)
├── GameException.java (自定义异常)
├── GameDataManager.java (存档/读档，演示集合+IO+异常)
└── GameLauncher.java (游戏主程序，演示基础语法+流程控制)

## 运行方式

第一步：在 java-game-review 目录下打开命令行
第二步：编译所有 Java 文件
javac -encoding UTF-8 game/*.java
第三步：运行游戏
java game.GameLauncher

## 知识点与代码对照

### 模块1：基础语法—— 对应 GameLauncher.java

- 变量与数据类型：int playerLevel、double baseDamage、boolean isGameRunning
- 数组：String[] monsterNames = {"哥布林", "史莱姆", "骷髅兵"}
- 运算符：+ - * / %、三元运算符、逻辑运算符
- 流程控制：if-else 判断等级、for 循环创建怪物、while 战斗循环、switch 模拟操作选择
- 方法：main 方法、自定义方法

### 模块2：面向对象—— 对应 game 包中所有类

- 封装：所有角色字段私有/保护，通过getter/setter访问
- 继承：Hero 继承 GameCharacter，Warrior/Mage 继承 Hero
- 方法重写：子类重写 attack 方法
- 多态：GameCharacter 引用指向子类对象，动态调用重写方法
- 抽象类：GameCharacter 定义抽象方法 attack
- 接口：Skillable、Healable，Mage 实现多接口
- instanceof向下转型：在 GameLauncher 中判断角色类型并调用特有方法

### 模块3：集合与泛型—— 对应 GameLauncher 和 GameDataManager

- ArrayList：List<GameCharacter> party 存储队伍
- HashMap：Map<String, Integer> stats 存储属性
- 遍历：增强for、Iterator、Lambda
- 泛型：所有集合都使用泛型保证类型安全
- 自动装箱：基本类型自动转换为包装类

### 模块4：异常与IO—— 对应 GameDataManager 和 GameLauncher

- 异常体系：GameException 继承 Exception（受检异常）
- try-catch-finally：捕获 IOException、GameException
- throws：saveGame 和 loadGame 声明抛出异常
- try-with-resources：自动关闭 BufferedReader/BufferedWriter
- 文件读写：FileWriter/FileReader，按行写入和读取

### 模块5：总结

- 回顾所有知识点在游戏中的体现
- 说明Java基础在JavaWeb中的应用（Servlet继承、集合存数据、IO读配置等）

## JavaWeb衔接对照

| Java基础  | JavaWeb应用                       |
| :-------- | :-------------------------------- |
| 类与对象  | Servlet类、请求/响应对象          |
| 继承/重写 | 继承HttpServlet，重写doGet/doPost |
| 接口      | Servlet规范、DAO接口              |
| 集合      | 请求参数Map、数据库结果List       |
| 异常      | ServletException、IOException     |
| IO        | 文件上传、配置读取                |

