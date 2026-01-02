package Basic;

public class PowerOfTwo {
    public static void main(String[] args) {
        int N = Integer.parseInt(args[0]);

        if (N < 0 || N >= 31) {
            System.out.println("N should be between 0 and 30.");
            return;
        }

        for (int i = 0; i <= N; i++) {
            System.out.println("2^" + i + " = " + (1 << i));
        }
    }
}
