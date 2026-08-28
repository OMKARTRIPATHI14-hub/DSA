import java.util.*;

public class StudentResult {
    public static void main(String[] args) {
        HashMap<Integer, String> students = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        students.put(1, "Alice - 85");
        students.put(2, "Bob - 90");

        students.remove(1); // remove by roll no

        students.forEach((roll, details) ->
                System.out.println("Roll: " + roll + ", " + details));
    }
}
