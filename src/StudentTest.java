import java.util.Scanner;
public class StudentTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double totalMarks = 0;
        int count = 0;
        double temp = 0;
        System.out.print("Enter Mark "+ (count + 1)+" or -1 to Stop: ");
        temp = scanner.nextDouble();

        if(temp == -1){
            System.out.print("Cancelled!");
            return;
        }

        while (temp != -1){
            totalMarks += temp;
            count++;

            System.out.print("Enter Mark "+ (count + 1)+" or -1 to Stop: ");
            temp = scanner.nextDouble();
        }

        System.out.print("Average of Your Marks is: "+ totalMarks/count);
    }
}
