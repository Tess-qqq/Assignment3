import java.util.Scanner;

public class Main {

    // ─────────────────────────────────────────────
    // TASK 1: Anagram Sort Checker
    // ─────────────────────────────────────────────

    static char[] convertToCharArray(String word) {
        char[] characters = new char[word.length()];
        for (int index = 0; index < word.length(); index++) {
            characters[index] = word.charAt(index);
        }
        return characters;
    }

    static void bubbleSortChars(char[] characters) {
        int length = characters.length;
        for (int pass = 0; pass < length - 1; pass++) {
            for (int index = 0; index < length - pass - 1; index++) {
                if (characters[index] > characters[index + 1]) {
                    char temp = characters[index];
                    characters[index] = characters[index + 1];
                    characters[index + 1] = temp;
                }
            }
        }
    }

    static boolean checkAnagram(String firstWord, String secondWord) {
        if (firstWord.length() != secondWord.length()) return false;

        char[] firstChars  = convertToCharArray(firstWord.toLowerCase());
        char[] secondChars = convertToCharArray(secondWord.toLowerCase());

        bubbleSortChars(firstChars);
        bubbleSortChars(secondChars);

        for (int index = 0; index < firstChars.length; index++) {
            if (firstChars[index] != secondChars[index]) return false;
        }
        return true;
    }

    // ─────────────────────────────────────────────
    // TASK 2: K-th Smallest Element
    // ─────────────────────────────────────────────

    static void bubbleSortIntegers(int[] numbers) {
        int length = numbers.length;
        for (int pass = 0; pass < length - 1; pass++) {
            for (int index = 0; index < length - pass - 1; index++) {
                if (numbers[index] > numbers[index + 1]) {
                    int temp = numbers[index];
                    numbers[index] = numbers[index + 1];
                    numbers[index + 1] = temp;
                }
            }
        }
    }

    static int findKthSmallest(int[] numbers, int rank) {
        int[] copy = new int[numbers.length];
        for (int index = 0; index < numbers.length; index++) {
            copy[index] = numbers[index];
        }
        bubbleSortIntegers(copy);
        return copy[rank - 1];
    }

    // ─────────────────────────────────────────────
    // TASK 3: Median Element
    // ─────────────────────────────────────────────

    static double findMedian(int[] numbers) {
        int[] copy = new int[numbers.length];
        for (int index = 0; index < numbers.length; index++) {
            copy[index] = numbers[index];
        }
        bubbleSortIntegers(copy);

        int length = copy.length;
        if (length % 2 == 1) {
            return copy[length / 2];
        } else {
            return (copy[length / 2 - 1] + copy[length / 2]) / 2.0;
        }
    }

    // ─────────────────────────────────────────────
    // TASK 4: Optimal Shipping Capacity (Binary Search)
    // ─────────────────────────────────────────────

    static boolean canShipWithinDays(int[] packageWeights, int days, int truckCapacity) {
        int daysUsed   = 1;
        int dailyTotal = 0;

        for (int index = 0; index < packageWeights.length; index++) {
            if (packageWeights[index] > truckCapacity) return false;

            if (dailyTotal + packageWeights[index] > truckCapacity) {
                daysUsed++;
                dailyTotal = 0;
            }
            dailyTotal += packageWeights[index];
        }

        return daysUsed <= days;
    }

    static int findMinimumShippingCapacity(int[] packageWeights, int days) {
        int maxWeight  = 0;
        int totalWeight = 0;

        for (int index = 0; index < packageWeights.length; index++) {
            if (packageWeights[index] > maxWeight) {
                maxWeight = packageWeights[index];
            }
            totalWeight += packageWeights[index];
        }

        int lowerBound = maxWeight;
        int upperBound = totalWeight;

        while (lowerBound < upperBound) {
            int midCapacity = lowerBound + (upperBound - lowerBound) / 2;

            if (canShipWithinDays(packageWeights, days, midCapacity)) {
                upperBound = midCapacity;
            } else {
                lowerBound = midCapacity + 1;
            }
        }

        return lowerBound;
    }

    // ─────────────────────────────────────────────
    // MAIN: User Interaction via Scanner
    // ─────────────────────────────────────────────

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║   Which task would you like to run?  ║");
        System.out.println("║  1 - Anagram Sort Checker             ║");
        System.out.println("║  2 - K-th Smallest Element            ║");
        System.out.println("║  3 - Median Element                   ║");
        System.out.println("║  4 - Optimal Shipping Capacity        ║");
        System.out.println("╚══════════════════════════════════════╝");
        System.out.print("Enter task number: ");
        int taskChoice = scanner.nextInt();
        scanner.nextLine();

        switch (taskChoice) {

            case 1: {
                System.out.print("Enter first word:  ");
                String firstWord  = scanner.nextLine().trim();
                System.out.print("Enter second word: ");
                String secondWord = scanner.nextLine().trim();

                boolean areAnagrams = checkAnagram(firstWord, secondWord);
                System.out.println("Result: " + (areAnagrams ? "YES" : "NO"));
                break;
            }

            case 2: {
                System.out.print("Enter array size: ");
                int arraySize = scanner.nextInt();

                int[] numbers = new int[arraySize];
                System.out.println("Enter " + arraySize + " integers:");
                for (int index = 0; index < arraySize; index++) {
                    numbers[index] = scanner.nextInt();
                }

                System.out.print("Enter k (rank to find): ");
                int rank = scanner.nextInt();

                if (rank < 1 || rank > arraySize) {
                    System.out.println("k must be between 1 and " + arraySize);
                } else {
                    int result = findKthSmallest(numbers, rank);
                    System.out.println("The " + rank + "-th smallest element is: " + result);
                }
                break;
            }

            case 3: {
                System.out.print("Enter array size: ");
                int arraySize = scanner.nextInt();

                int[] numbers = new int[arraySize];
                System.out.println("Enter " + arraySize + " integers:");
                for (int index = 0; index < arraySize; index++) {
                    numbers[index] = scanner.nextInt();
                }

                double median = findMedian(numbers);
                if (median == (int) median) {
                    System.out.println("Median: " + (int) median);
                } else {
                    System.out.println("Median: " + median);
                }
                break;
            }

            case 4: {
                System.out.print("Enter number of packages: ");
                int packageCount = scanner.nextInt();

                int[] packageWeights = new int[packageCount];
                System.out.println("Enter " + packageCount + " package weights:");
                for (int index = 0; index < packageCount; index++) {
                    packageWeights[index] = scanner.nextInt();
                }

                System.out.print("Enter number of shipping days: ");
                int shippingDays = scanner.nextInt();

                int minimumCapacity = findMinimumShippingCapacity(packageWeights, shippingDays);
                System.out.println("Minimum truck capacity needed: " + minimumCapacity);
                break;
            }

            default:
                System.out.println("Invalid task number. Please enter 1, 2, 3, or 4.");
        }

        scanner.close();
    }
}