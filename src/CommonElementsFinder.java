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
    public static Set<Integer> findCommonElements(int[] array1, int[] array2) {
        //var >> Set<Integer> commonNums
        //for (int i >> array1) {for (int j >> array2) if (array1[i] == array2[j])}
        //add to Set<Integer> commonNums
        Set<Integer> commonNums = new HashSet<>();
        for (int i = 0; i < array1.length; i++) {
            for(int j = 0; j < array2.length; j++) {
                if (array1[i] == array2[j]) {
                    commonNums.add(array1[i]);
                }
            }
        }
        return commonNums;
    }


    public static void main(String[] args) {
        int[] array1 = {1, 2, 3, 4, 5};
        int[] array2 = {4, 5, 6, 7, 8};

        Set<Integer> common = findCommonElements(array1, array2);
        System.out.println("Common elements: " + common);
    }
}
