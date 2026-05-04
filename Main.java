import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student(7, "Maria", "Denver, CO"));
        students.add(new Student(3, "David", "Austin, TX"));
        students.add(new Student(9, "Kristy", "Seattle, WA"));
        students.add(new Student(1, "Bryan", "Boston, MA"));
        students.add(new Student(5, "Sarah", "Phoenix, AZ"));
        students.add(new Student(10, "James", "Miami, FL"));
        students.add(new Student(2, "Sofia", "Chicago, IL"));
        students.add(new Student(8, "Steve", "Portland, OR"));
        students.add(new Student(4, "Chase", "Nashville, TN"));
        students.add(new Student(6, "Emma", "Atlanta, GA"));

        System.out.println("--- Unsorted ---");
        printList(students);

        StudentSort.selectionSort(students, new StudentComparator.ByName());
        System.out.println("\n--- Sorted by Name ---");
        printList(students);

        StudentSort.selectionSort(students, new StudentComparator.ByRollno());
        System.out.println("\n--- Sorted by Roll Number ---");
        printList(students);
    }

    public static void printList(ArrayList<Student> students) {
        for (Student s : students) {
            System.out.println(s);
        }
    }
}