import java.util.*;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        while(true){
            System.out.println("\n1. Add  2. View  3. Search  4. Delete  5. Exit");
            System.out.println("Enter your choice ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch(ch){
                case 1 -> {
                    System.out.print("Enter id: "); int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter name: "); String name = sc.nextLine();
                    System.out.print("Enter age: "); int age = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter course: "); String course = sc.nextLine();
                    manager.addStudent(new Student(id, name, age, course));
                }
                case 2 -> manager.viewAll();
                case 3 -> {
                    System.out.print("Enter name to search: ");
                    String n = sc.nextLine();
                    manager.searchByName(n);
                }
                case 4 -> {
                    System.out.print("Enter id to delete: ");
                    int id = sc.nextInt();
                    manager.deleteById(id);
                }
                case 5 -> { System.out.println("Exiting..."); return; }
                default -> System.out.println("Invalid choice!");
            }

        }

    }
}
