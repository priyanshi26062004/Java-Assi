import java.util.*;
import java.util.stream.*;

class Student {
String name;
double marks;

Student(String name, double marks) {
this.name = name;
this.marks = marks;
}
}

public class Main2 {
public static void main(String[] args) {
List<Student> students = Arrays.asList(
new Student("Priya", 80),
new Student("Aman", 65),
new Student("Ravi", 90),
new Student("Simran", 72),
new Student("Neha", 85)
);

System.out.println("Students scoring above 75%, sorted by marks:");
students.stream()
.filter(s -> s.marks > 75)
.sorted((s1, s2) -> Double.compare(s1.marks, s2.marks))
.map(s -> s.name)
.forEach(System.out::println);
}
}
