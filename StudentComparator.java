import java.util.Comparator;

public class StudentComparator {

    public static class ByName implements Comparator<Student> {
        public int compare(Student s1, Student s2) {
            return s1.name.compareTo(s2.name);
        }
    }

    public static class ByRollno implements Comparator<Student> {
        public int compare(Student s1, Student s2) {
            return Integer.compare(s1.rollno, s2.rollno);
        }
    }
}