package semester1.practice13;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class Task19 {
    public static void run(){
        HashMap<String, Student> registry =new HashMap<>();
        Student student1 = new Student("ST-102", "Віталій Тютюнник", 85.5);
        Student student2 =new Student("ST-101", "Максим Палій", 86 );
        Student student3= new Student("ST-103", "Олександр Глушан", 99);
        Student student4 = new Student("ST-104", "Артем Козачок", 65);
        registry.put(student1.getId(), student1);
        registry.put(student2.getId(), student2);
        registry.put(student3.getId(), student3);
        registry.put(student4.getId(), student4);
        System.out.println(registry.get("ST-102"));
        registry.get("ST-102").setGpa(50);
        registry.entrySet().removeIf(entry -> entry.getValue().getGpa() < 60);
        System.out.println(registry);


    }
}
class Student{
    private String id;
    private String fullName;
    private double gpa;
    Student(String id, String fullName, double gpa){
        this.id=id;
        this.fullName=fullName;
        this.gpa=gpa;
    }
    public String getId() {
        return id;
    }
    public String getFullName() {
        return fullName;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    @Override
    public String toString() {
        return "Id: "+getId()+" | "
                +"ПІБ: "+getFullName()+" | "
                +"Балл: "+getGpa();
    }
}
