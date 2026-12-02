public class Student {
    private final String rollNo;
    private final String name;
    private final String subject;
    private final double marks;

    public Student(String rollNo, String name, String subject, double marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.subject = subject;
        this.marks = marks;
    }

    public String getRollNo() { return rollNo; }
    public String getName() { return name; }
    public String getSubject() { return subject; }
    public double getMarks() { return marks; }

    public String getGrade() {
        if (marks >= 80) return "A";
        if (marks >= 60) return "B";
        if (marks >= 40) return "C";
        return "Fail";
    }

    public String toCSV() {
        return rollNo + "," + name.replace(",", " ") + ","
             + subject + "," + marks;
    }

    public static Student fromCSV(String line) {
        String[] p = line.split(",");
        return new Student(p[0], p[1], p[2], Double.parseDouble(p[3]));
    }
}