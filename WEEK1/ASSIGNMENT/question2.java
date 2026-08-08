public class question2 {

    public static void checkTypingAccuracy(String original, String typed) {
        int totalCharacters = original.length();
        int matchedCount = 0;
        int firstMismatchPosition = -1;
        char originalChar = ' ';
        char typedChar = ' ';

        // Traversing the strings character by character
        for (int i = 0; i < totalCharacters; i++) {
            if (original.charAt(i) == typed.charAt(i)) {
                matchedCount++;
            } else {
                if (firstMismatchPosition == -1) {
                    firstMismatchPosition = i + 1; 
                    originalChar = original.charAt(i);
                    typedChar = typed.charAt(i);
                }
            }
        }

        double accuracy = ((double) matchedCount / totalCharacters) * 100;

        System.out.print("Matched: " + matchedCount + "/" + totalCharacters + 
                         " | Accuracy: " + String.format("%.2f", accuracy) + "% | ");

        if (firstMismatchPosition != -1) {
            System.out.println("First Mismatch at position " + firstMismatchPosition + 
                               " ('" + originalChar + "' vs '" + typedChar + "')");
        } else {
            System.out.println("No Mismatches");
        }
    }

    public static void main(String[] args) {
        System.out.print("Test Case 1 -> ");
        checkTypingAccuracy("hello world", "hello worlt");

        System.out.print("Test Case 2 -> ");
        checkTypingAccuracy("coding", "coding");
    }
}
