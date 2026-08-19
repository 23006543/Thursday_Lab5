public class Percentages {
    public static void main(String[] args) {
        double face = 2;
        double maface = 5;

        computePercent(face, maface);
        computePercent(maface, face);
    }

    public static void computePercent(double face, double maface) {
        double percentage = (face / maface) * 100;
        System.out.println(face + " is " + percentage + " percent of " + maface);
    }
}