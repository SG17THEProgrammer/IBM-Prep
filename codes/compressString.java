import java.util.LinkedHashMap;
import java.util.Map;

class compressString {
    public static String compress(String s) {
        LinkedHashMap<Character, Integer> map = new LinkedHashMap<>(); // order preserve

        int i = 0;

        while (i < s.length()) {

            char ch = s.charAt(i);
            i++;

            StringBuilder num = new StringBuilder();

            while (i < s.length() && Character.isDigit(s.charAt(i))) { // for handling 2 digit number
                num.append(s.charAt(i));
                i++;
            }

            int value = Integer.parseInt(num.toString());

            // one liner without if else
            map.merge(ch, value, Integer::sum);

            // if (!map.containsKey(ch))
            // map.put(ch, (int)s.charAt(i+1) - '0') ;

            // else
            // map.put(ch , map.get(ch) + (int) s.charAt(i+1) -'0') ;
        }

        StringBuilder ans = new StringBuilder();
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            // System.out.println(entry.getKey());
            // System.out.println(entry.getValue());
            ans.append(entry.getKey());
            ans.append(entry.getValue());
        }

        return ans.toString();

    }
    public static String expand(String s) {
        LinkedHashMap<Character, Integer> map = new LinkedHashMap<>(); // order preserve

        int i = 0;

        while (i < s.length()) {

            char ch = s.charAt(i);
            i++;

            StringBuilder num = new StringBuilder();

            while (i < s.length() && Character.isDigit(s.charAt(i))) { // for handling 2 digit number
                num.append(s.charAt(i));
                i++;
            }

            int value = Integer.parseInt(num.toString());

            // one liner without if else
            map.merge(ch, value, Integer::sum);

            // if (!map.containsKey(ch))
            // map.put(ch, (int)s.charAt(i+1) - '0') ;

            // else
            // map.put(ch , map.get(ch) + (int) s.charAt(i+1) -'0') ;
        }

        StringBuilder ans = new StringBuilder();
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            // System.out.println(entry.getKey());
            // System.out.println(entry.getValue());
            for (int j = 0; j < entry.getValue(); j++) {               
                ans.append(entry.getKey());
            }
        }

        return ans.toString();

    }

    public static void main(String[] args) {
        //a is coming multiple times we need to make sure it comes one time with added frequency
        
        String s = "a3b2c5a1g9c2" ;
        // o/p : a4b2c7g9
        // String s = "a5g14c6b1a12b3";


        // System.out.println((int) '3' - '0');
        System.out.println(compress(s));


        // after this we have to do like : aaaabbcccccccggggggggg for String s = "a3b2c5a1g9c2" ;
        System.out.println(expand(s));


    }
}