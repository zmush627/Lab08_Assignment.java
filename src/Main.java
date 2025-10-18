import java.util.LinkedList;

public class Main {
    public static void main(String[] args) {
        int n = 100;
        LinkedList<Integer> allPrimes = new LinkedList<>();
        LinkedList<Integer> primesWithThree = new LinkedList<>();

        for (int i = 2; i <= n; i++) {
            if (isPrime(i)) {
                allPrimes.add(i);
                if (containsDigitThree(i)) {
                    primesWithThree.add(i);
                }
            }
        }

        int sum = 0;
        for (int num : primesWithThree) {
            sum += num;
        }

        System.out.println("Sum: " + sum);
    }

    private static boolean isPrime(int num) {
        if (num < 2) return false;
        if (num == 2) return true;
        if (num % 2 == 0) return false;

        for (int i = 3; i * i <= num; i += 2) {
            if (num % i == 0) return false;
        }
        return true;
    }

    private static boolean containsDigitThree(int num) {
        while (num > 0) {
            if (num % 10 == 3) return true;
            num /= 10;
        }
        return false;
    }
}