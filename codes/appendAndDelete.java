public class appendAndDelete {
    public static String appendandDelete(String s, String t, int k) {
        // Write your code here
        int n = Math.min(s.length(), t.length());

        if (s.length() + t.length() <= k)
            return "Yes";

        for (int i = 0; i < n; i++) {
            if (s.charAt(i) != t.charAt(i)) {
                n = i;
                break;
            }
        }

        k = k - (s.length() - n) ; 
        // System.out.println(k  + " " +  n);
        k = k - (t.length() - n) ; 

        // System.out.println(k);

        return (k>= 0 && k%2==0 ) ? "Yes" :"No" ;   


    }

    public static void main(String[] args) {
        String s = "ashley"  ; 
        String t = "ash" ; 

        //min 3 steps needed : 3 delete from s i.e "ley" 
        int k =  2 ; 

        //can we make string s and t equal by appending / deleting less than equal to k times. 

        System.out.println(appendandDelete(s,t,k));         
    }
}
