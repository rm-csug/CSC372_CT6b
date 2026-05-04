/**
 * Represents a student with a roll number, name, and address.
 */
public class Student implements Comparable<Student> {
    private int rollno;
    private String name;
    private String address;

    public Student(int rollno, String name, String address) {
        this.rollno = rollno;
        this.name = name;
        this.address = address;
    }

    public int getRollno() {
        return rollno;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    // Natural ordering is by roll number ascending.
    @Override
    public int compareTo(Student other) {
        return Integer.compare(this.rollno, other.rollno);
    }

    @Override
    public String toString() {
        return String.format("%-4d | %-8s | %s", rollno, name, address);
    }
}