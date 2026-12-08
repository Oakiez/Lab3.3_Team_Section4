public class FizzBuzz {
    public static String convert(int n) {
        if (n % 15 == 0) return "FizzBuzz";
        return String.valueOf(n);
    }

    public static void main(String[] args) {
        for (int i = 1; i <= 100; i++) {
            System.out.println(convert(i));
        }
    }
}