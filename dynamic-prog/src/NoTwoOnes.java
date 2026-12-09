import java.math.BigInteger;
import java.util.Scanner;

public class NoTwoOnes {

    public static BigInteger countSequences(int n) {
        if (n == 0) return BigInteger.ZERO;
        if (n == 1) return new BigInteger("2");
        if (n == 2) return new BigInteger("3");

        BigInteger prev2 = new BigInteger("2"); // K_1
        BigInteger prev1 = new BigInteger("3"); // K_2
        BigInteger current = BigInteger.ZERO;

        for (int i = 3; i <= n; i++) {
            current = prev1.add(prev2); // K_n = K_{n-1} + K_{n-2}
            prev2 = prev1;
            prev1 = current;
        }
        return current;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите n: ");
        int n = scanner.nextInt();

        long startTime = System.nanoTime();
        BigInteger result = countSequences(n);
        long endTime = System.nanoTime();

        System.out.println("Количество последовательностей длины " + n + ": " + result);
        System.out.printf("Время выполнения: %.4f мс%n", (endTime - startTime) / 1_000_000.0);
    }
}