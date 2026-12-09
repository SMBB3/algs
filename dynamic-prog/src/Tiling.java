import java.math.BigInteger;

public class Tiling {
    static int n, m;
    static BigInteger[][] memo;

    public static void main(String[] args) {
        n = 5;
        m = 6;
        memo = new BigInteger[m + 2][1 << (3 * n)];
        System.out.println("Результат для 5x6: " + solve(0, 0));
    }

    static BigInteger solve(int col, int mask) {
        if (col == m) return mask == 0 ? BigInteger.ONE : BigInteger.ZERO;
        if (memo[col][mask] != null) return memo[col][mask];

        BigInteger count = BigInteger.ZERO;
        int row = -1;
        for (int i = 0; i < n; i++) {
            if ((mask & (1 << i)) == 0) { row = i; break; }
        }

        if (row == -1) {
            // Текущий столбец заполнен, переходим к следующему
            count = solve(col + 1, mask >> n);
        } else {
            // 1. Вертикальная 1x2
            if (row + 1 < n && (mask & (1 << (row + 1))) == 0) {
                count = count.add(solve(col, mask | (1 << row) | (1 << (row + 1))));
            }
            // 2. Горизонтальная 1x2
            if (col + 1 < m && (mask & (1 << (row + n))) == 0) {
                int newMask = mask | (1 << row) | (1 << (row + n));
                count = count.add(solve(col, newMask));
            }
            // 3. Вертикальная 1x3
            if (row + 2 < n && (mask & (1 << (row + 1))) == 0 && (mask & (1 << (row + 2))) == 0) {
                int newMask = mask | (1 << row) | (1 << (row + 1)) | (1 << (row + 2));
                count = count.add(solve(col, newMask));
            }
            // 4. Горизонтальная 1x3
            if (col + 2 < m && (mask & (1 << (row + n))) == 0 && (mask & (1 << (row + 2 * n))) == 0) {
                int newMask = mask | (1 << row) | (1 << (row + n)) | (1 << (row + 2 * n));
                count = count.add(solve(col, newMask));
            }
        }
        memo[col][mask] = count;
        return count;
    }
}