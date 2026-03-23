/*
 * Name: Dustin Peukert
 * Date: 3/22/26
 * Assignment: SDC230 3.2 Project - Arrays and Lists
 * 
 * MemoryManager class.
 * This class contains all methods for memory management
 * including single value memory and collection memory containing
 * 10 integer values
*/

public class MemoryManager {
    // single-value memory
    private static double singleValue;
    private static boolean hasSingleValue = false;

    // collection memory
    private static int[] values = new int[10];
    private static int count = 0;

    // single-value memory methods
    public static void storeSingleValue(double value) {
        singleValue = value;
        hasSingleValue = true;
    }

    public static double getSingleValue() {
        return singleValue;
    }

    public static void clearSingleValue() {
        singleValue = 0;
        hasSingleValue = false;
    }

    public static void replaceSingleValue(double value) {
        singleValue = value;
        hasSingleValue = true;
    }

    public static boolean hasSingleValue() {
        return hasSingleValue;
    }

    // collection memory methods
    public static boolean addValue(int value) {
        if (count < values.length) {
            values[count] = value;
            count++;
            return true;
        }
        return false;
    }

    public static int getCount() {
        return count;
    }

    public static boolean isFull() {
        return count == values.length;
    }

    public static boolean isEmpty() {
        return count == 0;
    }

    public static int getValueAt(int index) {
        return values[index];
    }

    public static int getSum() {
        int sum = 0;

        for (int i = 0; i < count; i++) {
            sum += values[i];
        }

        return sum;
    }

    public static double getAverage() {
        if (count == 0) {
            return 0;
        }

        return (double) getSum() / count;
    }

    public static int getFirstLastDifference() {
        if (count < 2) {
            return 0;
        }

        return values[0] - values[count - 1];
    }

    public static boolean removeValue(int valueToRemove) {
        for (int i = 0; i < count; i++) {
            if (values[i] == valueToRemove) {
                for (int j = i; j < count - 1; j++) {
                    values[j] = values[j + 1];
                }

                count--;
                return true;
            }
        }

        return false;
    }
}