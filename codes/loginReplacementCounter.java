// Question 1: Login Replacement Counter
// Problem Statement

// You are given a list of login attempts for multiple users. Each login attempt contains a login_id and a login_status.

// Whenever the same login_id encounters three consecutive "error" statuses, the account must be replaced and the error count reset.

// Your task is to calculate the total number of replacements across all users.

// Input Format

// An integer n — the number of login attempts.

// n lines, each containing:

// login_id (string)

// login_status (string, "success" or "error")

// Output Format

// An integer — the total number of replacements.

// Constraints

// 1 ≤ n ≤ 10^5

// Each login_id is alphanumeric.

// Status is always "success" or "error".

// Example Input

// 7
// u1 error
// u1 error
// u1 error
// u2 error
// u2 success
// u2 error
// u2 error
// Example Output

// 1
// Explanation

// u1 has 3 consecutive errors → 1 replacement.

// u2 never reaches 3 consecutive errors.

// Total replacements = 1.

import java.util.HashMap;

public class loginReplacementCounter {
    public static void main(String[] args) {
        
        String[] s = { 
                "u1 error",
                "u1 error",
                "u1 error",
                "u2 error",
                "u2 success",
                "u2 error",
                "u2 error"

        };

        HashMap<String , Integer > map = new HashMap<>() ; 
        int totalReplacements =0 ; 

        for (int i = 0; i < s.length; i++) {
            String str = s[i] ; 
            String [] split = str.split(" ") ;
            
            String loginId = split[0] ; 
            String status = split[1] ;

            // System.out.println(loginId);
            // System.out.println(status);
            
            if(status.equals("success")){ // streak break "success aate hi"
                map.put(loginId,0) ; 
            }
            else{
                int currentStreak = map.getOrDefault(loginId,0 ) + 1   ; 

                 if (currentStreak == 3) {
                    totalReplacements++; 
                    // Reset streak after replacement
                    map.put(loginId, 0);
                } else {
                    map.put(loginId, currentStreak);
                }
            }

        }
System.out.println(totalReplacements);
    }
}
