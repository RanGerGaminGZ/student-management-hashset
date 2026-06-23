import java.util.HashSet;
import java.util.logging.Logger;

public class HashSetStudent {
    private static final Logger logger = Logger.getLogger(HashSetStudent.class.getName());

    public static void main(String[] args) {
        logger.info("Starting Student Management System...");
        
        HashSet<Student> students = new HashSet<>();

        logger.info("Adding students to the set...");
        students.add(new Student(101, "UJJWAL"));
        students.add(new Student(102, "Divyaansh"));
        students.add(new Student(103, "UJJWAL"));

        System.out.println("\n--- Final Student List ---");
        for (Student s : students) {
            System.out.println(s);
        }
        
        logger.info("Program execution finished.");
    }
}