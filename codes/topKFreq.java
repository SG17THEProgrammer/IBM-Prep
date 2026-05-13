//  Top K Frequent Words
// Problem Statement:
// You are given an array of strings words and an integer k. Return the k most frequent words sorted by:

// Frequency (highest first)
// If two words have the same frequency, sort them in lexicographical (alphabetical) order.
// Example 1
// Input:

// words = ["i","love","leetcode","i","love","coding"], k = 2
// Output:

// ["i","love"]
// Explanation:

// Frequency → “i”: 2, “love”: 2, “leetcode”: 1, “coding”: 1
// Top 2 are “i” and “love”
// Since both have same frequency, sorted alphabetically → “i” comes before “love”.
// Example 2
// Input:

// words = ["the","day","is","sunny","the","the","the","sunny","is","is"], k = 4
// Output:

// ["the","is","sunny","day"]
// Explanation:

// Frequencies → the:4, is:3, sunny:2, day:1
// Top 4 are the, is, sunny, day (in this order)
// Constraints
// 1 ≤ words.length ≤ 500
// 1 ≤ words[i].length ≤ 10
// words[i] consists of lowercase English letters
// k is between 1 and number of unique words


import java.util.*;

public class topKFreq {

    public static java.util.List<String> topKFrequent(String[] words, int k) {

        // Step 1: Frequency map
        Map<String, Integer> freq = new HashMap<>();

        for (String word : words) {
            freq.put(word,
                    freq.getOrDefault(word, 0) + 1);
        }

        // Step 2: Store unique words
        ArrayList<String> list = new ArrayList<String>(freq.keySet());

        // Step 3: Custom sorting
        Collections.sort(list, (a, b) -> {
            // higher frequency first
            if (!freq.get(a).equals(freq.get(b))) {
                // negative → a comes first
                // positive → b comes first
                // zero → equal

                return freq.get(b) - freq.get(a); // decreasing order
            }

            // lexicographical order
            return a.compareTo(b);
        });

        // Step 4: Take first k
        return list.subList(0, k);
    }

    public static void main(String[] args) {

        // String[] words = {
        //         "i", "love", "leetcode",
        //         "i", "love", "coding"
        // };

        // int k = 2;
        String[] words = {"the","day","is","sunny","the","the","the","sunny","is","is"};
        int k = 4 ; 

        System.out.println(topKFrequent(words, k));
    }
}