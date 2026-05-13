public class baseChange {

    // convert every 4 bits into decimal
    public static String solve(String s) {

        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < s.length(); i += 4) {

            // take 4-bit chunk
            String chunk = s.substring(i, i + 4);

            // binary -> decimal
            int decimal = Integer.parseInt(chunk, 2);

            ans.append(decimal);

            if (i + 4 < s.length()) {
                ans.append("-");
            }
        }

        return ans.toString();
    }

    public static void main(String[] args) {

        String s = "011000100000110100100000";

        System.out.println("4-bit conversion:");
        System.out.println(solve(s));


        // ================================
        // UNIVERSAL TRICK
        // ================================

        // Base A -> Base B
            
        // 1. Convert to decimal

        // --------------------------------
        // OTHER BASES TO DECIMAL
        // --------------------------------

        // Integer.parseInt("1010", 2)
        // Integer.parseInt("17", 8)
        // Integer.parseInt("1f", 16)


        // 2. Convert decimal to target base

        // --------------------------------
        // DECIMAL TO OTHERS
        // Integer.toBinaryString(n)
        // Integer.toOctalString(n)
        // Integer.toHexString(n)
        // --------------------------------

    }
}