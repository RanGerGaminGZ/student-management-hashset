import java.util.Objects;
import java.util.logging.Logger;

public class Student {
    private static final Logger logger = Logger.getLogger(Student.class.getName());
    private int rollNo;
    private String name;

    public Student(int rollNo, String name) {
        this.rollNo = rollNo;
        this.name = name;
        logger.info("Created Student: " + name + " (Roll No: " + rollNo + ")");
    }

    public int getRollNo() { return rollNo; }
    public String getName() { return name; }

    @Override
    public boolean equals(Object obj) {
        logger.info("Checking equality for Roll No: " + this.rollNo);
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Student student = (Student) obj;
        return rollNo == student.rollNo;
    }

    @Override
    public int hashCode() {
        int hash = Objects.hash(rollNo);
        logger.info("Generated hashCode for Roll No " + rollNo + ": " + hash);
        return hash;
    }

    @Override
    public String toString() {
        return rollNo + " - " + name;
    }
}