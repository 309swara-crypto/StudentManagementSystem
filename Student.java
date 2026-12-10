
public class Student {

    private int rollno;
    private String Name;
    private double marks;

    public int getRollno() {
        return rollno;
    }

    public void setRollno(int rollno) {
        this.rollno = rollno;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    public Student(int rollno, String name, double marks) {
        this.rollno = rollno;
        this.Name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return "Roll No: " + rollno +
               "\nName: " + Name +
               "\nMarks: " + marks;
    }
}
