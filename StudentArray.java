import java.util.Scanner;

public class StudentArray {
    public static void main(String[] args) {
        String[] students = { "Christian", "Michael", "Camila", "Sienna", "tanya", "connor", "zachariah", "mallory",
                "zoe", "emily" };
        Scanner scanner = new Scanner(System.in);
        System.out.print("enter name's student: ");
        String input_name = scanner.nextLine();
        // duyet mang tim gia tri nhap vao
        boolean isExist = false;
        for (int i = 0; i < students.length; i++) {
            if (students[i].equals(input_name)) {
                System.out.println("position of the students in the list " + input_name + " is " + i);
                isExist = true;
                break;
            }
        }
        if (!isExist) {
            System.out.print("not found " + input_name + " in list");
        }
    }// end main
}