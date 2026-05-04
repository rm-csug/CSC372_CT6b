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

        printSection("Unsorted", students);

        // Selection sort demonstrations
        StudentSort.selectionSort(students, new StudentComparator.ByName());
        printSection("Selection Sort — by Name", students);

        StudentSort.selectionSort(students, new StudentComparator.ByRollno());
        printSection("Selection Sort — by Roll Number", students);

        StudentSort.selectionSort(students, new StudentComparator.ByAddress());
        printSection("Selection Sort — by Address", students);

        // Insertion sort demonstrations
        StudentSort.insertionSort(students, new StudentComparator.ByName());
        printSection("Insertion Sort — by Name", students);

        StudentSort.insertionSort(students, new StudentComparator.ByRollno());
        printSection("Insertion Sort — by Roll Number", students);

        StudentSort.insertionSort(students, new StudentComparator.ByAddress());
        printSection("Insertion Sort — by Address", students);
    }

    public static void printSection(String heading, ArrayList<Student> students) {
        System.out.println("\n--- " + heading + " ---");
        for (Student s : students) {
            System.out.println(s);
        }
    }
}