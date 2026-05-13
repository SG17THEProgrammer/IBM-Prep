public class Decryptor {

    public static String decryptMessage(String encryptedMessage, String keyPhrase) {
        String[] msgWords = encryptedMessage.split(" ");
        String[] keyWords = keyPhrase.split(" ");

        // 1. Validation: Word count must be identical
        if (msgWords.length != keyWords.length) {
            return "Invalid input";
        }

        // 2. Validation: Check for lowercase letters only
        for (String s : msgWords) if (!s.matches("[a-z]+")) return "Invalid input";
        for (String s : keyWords) if (!s.matches("[a-z]+")) return "Invalid input";

        StringBuilder result = new StringBuilder();

        // 3. Mapping: 1st msg word -> last key word, 2nd -> 2nd last, etc.
        for (int i = 0; i < msgWords.length; i++) {
            String word = msgWords[i]; // message ka first word 
            String key = keyWords[keyWords.length - 1 - i]; // key ka last word 
            int n = key.length();

            // note : in explanation the process of encryption is given : 
            // i.e if length of key is even, then increment every char in word by that length and if  length of key is odd, then decrement every char in word by that length 

            // so for Decryption ( we need to do inverse of encryption):
            // Even length: Decrement | Odd length: Increment

            int shift = (n % 2 == 0) ? -n : n; // 🔼 or 🔽 ??

            for (char ch : word.toCharArray()) {
                // Apply cyclic shift using normalization to 0-25
                int originalPos = ch - 'a'; // number mil jaayega
                int newPos = (originalPos + (shift % 26) + 26) % 26; // cycle (**imp**)
                result.append((char) (newPos + 'a'));
            }

            if (i < msgWords.length - 1) {
                result.append(" ");
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {
        // Sample Case 3 Test
        System.out.println(decryptMessage("luaxzn", "played")); 
        // Output: fourth
        
        // Sample Case 2 Test (Assuming "Invalid input" due to specific constraints mentioned in image)
        System.out.println(decryptMessage("khkzsh vsq ftizsh fsh jshh", "fourth row fifth row five")); 
    }
}
