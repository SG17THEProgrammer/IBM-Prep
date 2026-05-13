import java.util.HashMap;

public class phoneNumber {
  
    // map.put("double", 9) ;
    // map.put("nine", 9) ;
    public static String solve(String s , HashMap<String , Integer> map){
        String ans = "" ; 
        String [] str = s.split(" ") ; 
        for (int i =0 ; i<str.length ;i++) {
            if(map.containsKey(str[i]))
                ans+=map.get(str[i]) ; 
            else if (str[i].equals("double")){
                ans+=map.get(str[i+1]) ;
                ans+=map.get(str[i+1]) ;
                i++;
            }
            else if (str[i].equals("triple")){
                ans+=map.get(str[i+1]) ;
                ans+=map.get(str[i+1]) ;
                ans+=map.get(str[i+1]) ;
                i++;
            }
        }
        return ans; 
    }
    public static void main(String[] args) {

    HashMap<String , Integer> map = new HashMap<>() ; 
    map.put("zero", 0) ;
    map.put("one", 1) ;
    map.put("two", 2) ;
    map.put("three", 3) ;
    map.put("four", 4) ;
    map.put("five", 5) ;
    map.put("six", 6) ;
    map.put("seven", 7) ;
    map.put("eight", 8) ;
    map.put("nine", 9) ;

        // String s = "two one nine six eight one six four six zero";
        // // Output: "2196816460"

        // String s = "five one zero two four eight zero double three two";
        // // Output: "5102480332"

        // String s = "five one zero six triple eight nine six four";
        // // Output: "5106888964"

        String s = "five eight double two double two four eight five six";
        // Output: "5822224856"

        System.out.println(solve(s , map));

    }
}
