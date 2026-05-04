import java.util.ArrayList;
import java.util.Comparator;

/**
 * Provides sorting algorithms for ArrayLists of Student objects.
 */
public class StudentSort {

    // Sorts students using selection sort.
    public static void selectionSort(ArrayList<Student> students, Comparator<Student> comparator) {
        int n = students.size();

        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;

            for (int j = i + 1; j < n; j++) {
                if (comparator.compare(students.get(j), students.get(minIndex)) < 0) {
                    minIndex = j;
                }
            }

            if (minIndex != i) {
                Student temp = students.get(i);
                students.set(i, students.get(minIndex));
                students.set(minIndex, temp);
            }
        }
    }

    // Sorts students using insertion sort.
    public static void insertionSort(ArrayList<Student> students, Comparator<Student> comparator) {
        int n = students.size();

        for (int i = 1; i < n; i++) {
            Student key = students.get(i);
            int j = i - 1;

            while (j >= 0 && comparator.compare(students.get(j), key) > 0) {
                students.set(j + 1, students.get(j));
                j--;
            }

            students.set(j + 1, key);
        }
    }
}