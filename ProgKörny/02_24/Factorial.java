import java.math.BigInteger;

public class Factorial {
    public static void main(String[] args) {
        System.out.println(factorial(50));
    }

    public static BigInteger factorial(int n) {
        BigInteger fact = BigInteger.valueOf(1);

        for(int i = 1; i<=n; i++) {
            fact = fact.multiply(BigInteger.valueOf(i));
        }

        return fact;
    }
}
