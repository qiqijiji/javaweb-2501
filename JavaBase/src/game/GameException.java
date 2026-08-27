package game;

/**
 * 自定义受检异常
 * 知识点：
 * - 继承 Exception 表示受检异常（必须处理）
 * - 继承 RuntimeException 表示非受检异常（可不处理）
 * - 构造方法调用 super(message) 设置异常信息
 */
public class GameException extends Exception {
    public GameException(String message) {
        super(message);
    }
}