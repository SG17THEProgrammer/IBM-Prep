import java.util.*;

public class ipAddressInTimeWindow {
    public static ArrayList<Integer> frequentIPs(
            int[] ip,
            int[] timestamp,
            int k,
            int t) {

        int n = ip.length;

        Map<Integer, Integer> freq = new HashMap<>();

        Set<Integer> ans = new HashSet<>();

        // sliding window using 2 pointers
        int left = 0;

        for (int right = 0; right < n; right++) {
            // ip = { 1, 2, 1 };

            // timestamp = { 6, 10, 15 };

            // t=10

            //k =1 

            // add current IP
            freq.put(ip[right],
                    freq.getOrDefault(ip[right], 0) + 1);

            // shrink window if invalid
            while (timestamp[right] - timestamp[left] > t) {

                //freq kum kro : window se bhar kr rhe
                freq.put(ip[left],
                        freq.get(ip[left]) - 1);

                
                // agar 0 ho jaaye toh just remove
                if (freq.get(ip[left]) == 0) {
                    freq.remove(ip[left]);
                }

                left++;
            }

            // check current IP frequency
            if (freq.get(ip[right]) > k) {
                ans.add(ip[right]);
            }
        }

        return new ArrayList<>(ans);
    }

    public static void main(String[] args) {

        int[] ip = { 1, 2, 1 };

        int[] timestamp = { 6, 10, 15 };

        int k = 1; // times

        int t = 10; // timw window

        // You are given a list of server requests represented by:

        // ip[i] → IP address of the request
        // timestamp[i] → time at which the request occurred

        // Your task is to detect IP addresses that appear more than k times within any
        // continuous time window of size t.

        // Return all such IP addresses.

        System.out.println(
                frequentIPs(ip, timestamp, k, t));
    }
}
