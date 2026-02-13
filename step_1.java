import java.util.Scanner;

public class step {

    public static void main(String[] args) {

        Scanner reader = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = reader.nextInt();
        int a=5;
        int c=a+number;
        System.out.println("You entered: " + c);
        reader.close();
    }
}