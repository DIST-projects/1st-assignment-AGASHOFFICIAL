import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Map;


public class RMIClient {

    public static void main(String[] args) {
        try {
            
            Registry registry =
                LocateRegistry.getRegistry("16.171.116.254", 1099);

            
            StudentService service =
                (StudentService) registry.lookup("StudentService");

            System.out.println(
                service.addStudent("CS101", "Andrew", 82)
            );

            Map<String, Object> student =
                service.getStudent("CS101");

            System.out.println("Student Details: " + student);
            System.out.println(
                "Grade: " + service.calculateGrade("CS101")
            );

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
