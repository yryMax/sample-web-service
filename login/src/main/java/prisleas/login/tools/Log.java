package prisleas.login.tools;

public final class Log {

    // ANSI escape codes
    private static final String GREEN = "\u001B[32m"; // 绿色
    private static final String RESET = "\u001B[0m"; // 重置颜色

    public static void log(String text) {
        // 输出绿色字体
        System.out.println(GREEN + text + RESET);
    }

}
