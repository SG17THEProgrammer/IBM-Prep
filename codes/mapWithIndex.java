import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class mapWithIndex {
    public static int pickingNumbers(List<Integer> a) {

        TreeMap<Integer, Integer> map = new TreeMap<>();

        for (int num : a) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        int max = 0;

        //this way we could get index : Convert entries to a list:
        List<Map.Entry<Integer, Integer>> list = new ArrayList<>(map.entrySet());

        for (int i = 1; i < list.size(); i++) {

            int freq = 0;

            if (Math.abs(list.get(i).getKey()
                    - list.get(i - 1).getKey()) <= 1) {

                freq = list.get(i).getValue()
                        + list.get(i - 1).getValue();
            }

            max = Math.max(max, freq);
        }

        return max;
    }

    public static void main(String[] args) {
        // ArrayList<Integer> list = new ArrayList<>(
        //         Arrays.asList(4, 6, 5, 3, 3, 1));
        ArrayList<Integer> list = new ArrayList<>(
                Arrays.asList(1, 2, 2, 3, 1, 2));

        System.out.println(pickingNumbers(list));
    }
}
