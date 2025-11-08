import java.util.*;

public class StudentManager {
    private List<Student> students = new ArrayList<>();

    public void addStudent(Student s){
        students.add(s);
    }
    public void viewAll(){


        if(students.isEmpty()) System.out.println("No student found");
        else students.forEach(System.out::println);
    }
    public void searchByName(String name){
        students.stream().filter(s -> s.getName().equalsIgnoreCase(name)).forEach(System.out::println);
    }
    public void deleteById(int id){
        students.removeIf(s -> s.getId() == id);
    }
}
