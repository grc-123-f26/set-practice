import java.util.Set;
import java.util.HashSet;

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
    public static Set<Integer> findCommonElements(int[] array1, int[] array2) {
        Set<Integer> firstSet = new HashSet<>();
        for (int num : array1)
        {
            firstSet.add(num);
        }
        Set<Integer> finalSet = new HashSet<>();
        for (int num : array2)
        {
            if (firstSet.contains(num))
            {
                finalSet.add(num);
            }
        }
        // TODO
        return finalSet;
    }


    public static void main(String[] args) {
        int[] array1 = {1, 2, 3, 4, 5};
        int[] array2 = {4, 5, 6, 7, 8};

        Set<Integer> common = findCommonElements(array1, array2);
        System.out.println("Common elements: " + common);
    }
}
