package semester1.practice12;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;

public class Task13 {
    public static void run(){
        HashSet<StudentRecord> studentRecords =new HashSet<>(List.of(
                new StudentRecord("1234", "Віталій", 75),
                new StudentRecord("1234", "Віталій", 76),
                new StudentRecord("3213", "Макс", 85),
                new StudentRecord("4312", "Настя", 99),
                new StudentRecord("3215", "Васік", 86)

        ));
        System.out.println(studentRecords);

    }
}
class StudentRecord{
    private final String studentId;
    private String fullName;
    private double gpa;
    StudentRecord(String studentId, String fullName, double gpa){
        this.studentId=studentId;
        this.fullName=fullName;
        this.gpa=gpa;
    }

    public String getFullName() {
        return fullName;
    }

    public String getStudentId() {
        return studentId;
    }

    public double getGpa() {
        return gpa;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(studentId);
    }

    @Override
    public boolean equals(Object obj) {
        if (this==obj) return true;
        if (obj == null|| getClass()!=obj.getClass()) return false;
        StudentRecord record = (StudentRecord) obj;
        return Objects.equals(this.studentId, record.studentId);
    }

    @Override
    public String toString() {
        return "\nId: "+getStudentId()+
                "\nІм'я: "+getFullName()+
                "\nСередній бал: "+getGpa();
    }
}
