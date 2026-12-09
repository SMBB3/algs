import java.math.BigInteger;

public class KingRoutes {

    // Метод для подсчета путей
    public static BigInteger countPaths(int n, int m, boolean[][] blocked, int moves) {
        BigInteger[][] dp = new BigInteger[n][m];

        // Инициализация
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                dp[i][j] = BigInteger.ZERO;
            }
        }

        // Стартовая клетка
        if (!blocked[0][0]) {
            dp[0][0] = BigInteger.ONE;
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (blocked[i][j] || (i == 0 && j == 0)) continue;

                BigInteger currentPaths = BigInteger.ZERO;

                // Пришли сверху (i-1, j)
                if (i > 0 && !blocked[i-1][j]) {
                    currentPaths = currentPaths.add(dp[i-1][j]);
                }
                // Пришли слева (i, j-1)
                if (j > 0 && !blocked[i][j-1]) {
                    currentPaths = currentPaths.add(dp[i][j-1]);
                }
                // Пришли по диагонали (i-1, j-1)
                if (moves == 2 && i > 0 && j > 0 && !blocked[i-1][j-1]) {
                    currentPaths = currentPaths.add(dp[i-1][j-1]);
                }

                dp[i][j] = currentPaths;
            }
        }

        return dp[n-1][m-1];
    }

    public static void main(String[] args) {
        int n = 4, m = 4;
        boolean[][] blocked = new boolean[n][m];


        System.out.println("Вариант 1 (только вниз/вправо): " + countPaths(n, m, blocked, 1));
        System.out.println("Вариант 2 (с диагональю): " + countPaths(n, m, blocked, 2));
    }
}