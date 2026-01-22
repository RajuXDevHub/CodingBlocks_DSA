package Questions_DSA;


public class PerfectNumber {

    public static boolean checkPerfect(int n) {

        if (n <= 1) return false;

        int sum = 0;

        for (int i = 1; i < n; i++) {
            if (n % i == 0) {
                sum += i;
            }
        }
        return sum == n;
    }

    public static void main(String[] args) {

        if (checkPerfect(28))
            System.out.println("Yes, it is a Perfect Number");
        else
            System.out.println("Not a Perfect Number");
    }
}
