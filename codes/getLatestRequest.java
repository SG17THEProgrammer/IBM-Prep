import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;

public class getLatestRequest {
    public static String[] latest(String[] s, int k) {
        int n = s.length;
        LinkedHashSet<String> set = new LinkedHashSet<>();

        for (int i = n - 1; i > 0; i--) {
            if (!set.contains(s[i]))
                set.add(s[i]);
        }

        List<String> temp = new ArrayList<>(set);
        String[] ans = new String[k];

        for (int i = 0; i < k; i++) {
            ans[i] = temp.get(i);
        }

        return ans;

    }

    public static void main(String[] args) {
        // Given in request ids as an array of strings, requests, and an integer k,
        // after all requests are received, find the & most recent requests. Report the
        // answer in order of most recent to least recent,

        // Example:

        // Suppose n5, requests [item1″, “item2”, “item3”, “item1”, “item 3] and k=3

        // Starting from the right and moving left, collecting distinct requests, there
        // is “Item3” followed by “item1” Skip the second instance of “item3” and find
        // “item2”. The answer is [“item3”, “item1”, “item2]

        String[] s = { "item1", "item2", "item3", "item1", "item3" };
        int k = 3;
        String[] res = latest(s, k);
        for (String str : res) {
            System.out.println(str);
        }
    }
}
