import java.util.ArrayList;
import java.util.List;

class allIncreasingSubsequence {

    static List<List<Integer>> res = new ArrayList<>();
    static List<Integer> ans = new ArrayList<>();

    public static void solve(int[] arr, int i, int p) {

        int n = arr.length;

        if (i >= n) {
            if (ans.size() > 0) {
                res.add(new ArrayList<>(ans));
            }
            return;
        }

        // take
        if (p == -1 || arr[i] > arr[p]) {
            ans.add(arr[i]);
            solve(arr, i + 1, i); // prev will be the current index (take jo kiya hai)
            ans.remove(ans.size() - 1); // backtrack
        }

        // not take
        solve(arr, i + 1, p);
    }

    public static void main(String[] args) {

        int[] arr = { 4, 2, 5, 1 };
        // finding all increasing subsequences from the given array

        solve(arr, 0, -1);
                //start   //prev

        // we need a comparator to sort the res array
        res.sort((a, b) -> { // a and b are list that are being compared

            // take example of a = [2, 4], b = [2]

            int n = Math.min(a.size(), b.size()); // 1

            for (int i = 0; i < n; i++) { // 1 time
                // Integer.compare(x, y) returns:
                // negative → x < y
                // positive → x > y
                // 0 → equal
                int cmp = Integer.compare(a.get(i), b.get(i)); // (2,2)
                if (cmp != 0) { // for 2,2 cmp will be 0
                    return cmp;
                }
            }

            return Integer.compare(a.size(), b.size()); // 2,1 : positive means a > b 
        });

        System.out.println(res);
    }
}