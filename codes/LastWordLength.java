public class LastWordLength {
 public static void main(String[] args) {
    String s = "   fly me   to   the moon  "  ;
    s=s.trim() ;  
    String [] arr = s.split(" ") ; 

    // for (String string : arr) {
    //     System.out.println(string);
    // }
    System.out.println(arr[arr.length -1]);
    System.out.println(arr[arr.length -1].length()) ; 
 }   
}
