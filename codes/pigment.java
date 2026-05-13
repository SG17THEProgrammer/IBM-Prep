public class pigment {

    public static boolean isVowel(char c){
        if(c=='a' || c=='e' || c=='i' || c=='o' || c=='u'){
            return true ; 
        }
        return false;
    }
    public static String solve(String s){
        String prev = "" ; 
        String remainingString = "" ; 
        boolean vowel = false ; 
        for(int i =0 ;i<s.length();i++){
            if(vowel==false && !isVowel(s.charAt(i))){
                prev += s.charAt(i) ;
            }
            else {
                remainingString += s.charAt(i) ; 
                vowel = true;
            }
                
        }
        // System.out.println(prev);
        // System.out.println(remainingString);


        remainingString+=prev ; 
        remainingString += "ay" ;

        return remainingString;
    }
    public static void main(String[] args) {
        // String s = "cheese" ; 
        // o/p = eesechay
        String s = "glow" ; 
        // jo bhi first vowel dikhe uske pahale ke saare consonent ko last of the string mein append krna hai 
        // after that add "ay" as well at last 

        System.out.println(solve(s));
    }
}
