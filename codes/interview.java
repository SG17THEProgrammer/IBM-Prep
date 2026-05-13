public class interview {
    public static void interviewTime(String timeSetAt, int secondsGained, int minutesEarly) {
        // 1. Basic Constraint Validation
        if (secondsGained <= 0 || minutesEarly <= 0 || timeSetAt.length() != 4) {
            System.out.println("Invalid input");
            return;
        }

        try {
            // 2. Parse the HHMM format
            int setHours = Integer.parseInt(timeSetAt.substring(0, 2));
            int setMins = Integer.parseInt(timeSetAt.substring(2, 4));

            if (setHours < 0 || setHours >= 24 || setMins < 0 || setMins >= 60) {
                System.out.println("Invalid input");
                return;
            }

            // 3. Calculate time elapsed
            // The watch gains 'secondsGained' every 5 minutes.
            // This means it gains (secondsGained * 12) seconds per hour.

            // seconds mein kr diye dono
            double secondsPerHour = secondsGained * 12.0; 
            double totalSecondsToGain = minutesEarly * 60.0; 
            
            // Total hours passed = total seconds to gain / seconds gained per hour
            double hoursElapsed = totalSecondsToGain / secondsPerHour;

            // Modulo Operator: Using % 24 handles cases where the calculated time rolls over into the next day (e.g., if the interview ends up being at 0200 the following morning).
            
            // Formatting: System.out.printf("%02d%02d\n", ...) ensures that if the hour is 8, it prints as 08 rather than just 8, matching the required 4-digit 24-hour format.

            // 4. Calculate final time
            int finalHour = (int) (setHours + hoursElapsed) % 24;

            // 5. Output in HHMM format (using printf for leading zeros)
            System.out.printf("%02d%02d\n", finalHour, setMins);

        } catch (Exception e) {
            System.out.println("Invalid input");
        }
    }

    public static void main(String[] args) {
        // Example from the image:
        // Input: "0600", 5, 10 -> Expected Output: 1600

        // initial correct time is given ; every 5 min  the watch is gaining 5 seconds . the student is 10 minutes early
        // find the actual interview time
        interviewTime("0600", 5, 10);
    }
}
