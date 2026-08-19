import java.util.Scanner;

public class Percentages2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the first number: ");
        double face = input.nextDouble();

        System.out.print("Enter the second number: ");
        double maface = input.nextDouble();

        computePercent(face, maface);
        computePercent(maface, face);
    }

    public static void computePercent(double face, double maface) {
        double percentage = (face / maface) * 100;
        System.out.println(face + " is " + percentage + " percent of " + maface);
    }
}