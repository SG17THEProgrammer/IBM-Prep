public class gcd {
    public static void main(String[] args) {
        int m = 70, n = 15;
        while (m != n) {
            if (m > n) {
                m = m - n;
            } else {
                n = n - m;
            }
        }
        System.out.println(m);
    }
}
