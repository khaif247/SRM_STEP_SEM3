public class question1 {

    public static void checkDuplicateSeats(int[] seatNumbers) {
        boolean duplicateFound = false;

        for (int i = 0; i < seatNumbers.length; i++) {
            for (int j = i + 1; j < seatNumbers.length; j++) {
                if (seatNumbers[i] == seatNumbers[j]) {
                    System.out.println("Duplicate Seat Number Found: " + seatNumbers[i]);
                    duplicateFound = true;
                    return;
                }
            }
        }

        if (!duplicateFound) {
            System.out.println("No Duplicate Seats Found");
        }
    }

    public static void main(String[] args) {
        int[] case1 = {101, 102, 103, 102, 105};
        System.out.print("Test Case 1 Output: ");
        checkDuplicateSeats(case1);

        int[] case2 = {101, 102, 103, 104, 105};
        System.out.print("Test Case 2 Output: ");
        checkDuplicateSeats(case2);
    }
}
