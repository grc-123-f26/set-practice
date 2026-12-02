import java.util.HashSet;
import java.util.Set;

/**
 * The CommonElementsFinder class provides a method for finding common elements
 * between two arrays of integers.
 */
public class CommonElementsFinder {

    /**
     * Finds the common elements between two arrays of integers.
     *
     * @param array1 the first array of integers
     * @param array2 the second array of integers
     * @return a Set<Integer> containing the integers that are present in both arrays
     */
    // Time complexity: O(n + m) expected,
// where n is the length of array1 and m is the length of array2.

public static Set<Integer> findCommonElements(int[] array1, int[] array2) {
    Set<Integer> seen = new HashSet<>();
    Set<Integer> common = new HashSet<>();

    for (int num : array1) {
        seen.add(num);
    }

    for (int num : array2) {
        if (seen.contains(num)) {
            common.add(num);
        }
    }

    return common;
}


    public static void main(String[] args) {
        int[] array1 = {1, 2, 3, 4, 5};
        int[] array2 = {4, 5, 6, 7, 8};

        Set<Integer> common = findCommonElements(array1, array2);
        System.out.println("Common elements: " + common);
    }
}
