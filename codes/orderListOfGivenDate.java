import java.util.Arrays;

public class orderListOfGivenDate {
    public static String[] order(String[] arr) {

        // comparator decides:

        // negative → a comes first
        // positive → b comes first
        // zero → equal

        // dry run for
        // a = "04-1967",
        // b = "10-2012",

        Arrays.sort(arr, (a, b) -> {

            // ascending order hai
            // for descending order : swap a with b

            // is year same?
            if (a.substring(3).equals(b.substring(3))) { // false

                // then sort by months
                return Integer.parseInt(a.substring(0, 2)) - Integer.parseInt(b.substring(0, 2));
            } else { // true

                // if year differ then sort by month
                return Integer.parseInt(a.substring(3)) - Integer.parseInt(b.substring(3));
                // 1967 - 2012 : negative => means b > a (a comes first)
            }
        });

        return arr;

    }

    public static void main(String[] args) {
        String[] arr = {
                "04-1967",
                "10-2012",
                "06-2012",
                "01-1989",
                "12-2000"
        };

        // sort dates in ascending order

        String[] res = order(arr);
        for (int i = 0; i < res.length; i++) {
            System.out.println(res[i]);
        }

    }
}
