public class question3 {

    public static void findLongestStreak(String signalLog) {
        if (signalLog == null || signalLog.length() == 0) {
            System.out.println("Log is empty.");
            return;
        }

        // Tracks the absolute longest streak found
        char maxChar = signalLog.charAt(0);
        int maxStreak = 1;

        // Tracks the current running streak
        char currentChar = signalLog.charAt(0);
        int currentStreak = 1;

        // Traverse the string starting from the second character
        for (int i = 1; i < signalLog.length(); i++) {
            if (signalLog.charAt(i) == currentChar) {
                currentStreak++;
            } else {
                // Check if the streak that just ended is the longest so far
                if (currentStreak > maxStreak) {
                    maxStreak = currentStreak;
                    maxChar = currentChar;
                }
                // Reset tracker for the new character signal
                currentChar = signalLog.charAt(i);
                currentStreak = 1;
            }
        }

        // Final check after loop ends to handle a streak extending to the very end
        if (currentStreak > maxStreak) {
            maxStreak = currentStreak;
            maxChar = currentChar;
        }

        // Print the result exactly as requested
        System.out.println("Longest Streak: '" + maxChar + "' repeated " + maxStreak + " times");
    }

    public static void main(String[] args) {
        // Test Case 1 from assignment image
        System.out.print("Input: \"RRGGGYRR\" -> ");
        findLongestStreak("RRGGGYRR");

        // Test Case 2 from assignment image
        System.out.print("Input: \"RRRRYGG\" -> ");
        findLongestStreak("RRRRYGG");
    }
}
