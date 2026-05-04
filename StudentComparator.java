import java.util.Comparator;

/**
 * Provides Comparator implementations for sorting Student objects.
 */
public class StudentComparator {

    // Sorts students alphabetically by name.
    public static class ByName implements Comparator<Student> {
        @Override
        public int compare(Student s1, Student s2) {
            return s1.getName().compareTo(s2.getName());
        }
    }

    // Sorts students by roll number in ascending order.
    public static class ByRollno implements Comparator<Student> {
        @Override
        public int compare(Student s1, Student s2) {
            return Integer.compare(s1.getRollno(), s2.getRollno());
        }
    }

    // Sorts students alphabetically by address (city, state).
    public static class ByAddress implements Comparator<Student> {
        @Override
        public int compare(Student s1, Student s2) {
            return s1.getAddress().compareTo(s2.getAddress());
        }
    }
}
