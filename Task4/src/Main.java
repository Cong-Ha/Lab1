//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static double getAreaCircle(double pi, int radius){
        double result = pi * radius * radius;
        return result;
    }
    public static void main(String[] args) {
        double pi = 3.14159;
        int radius = 5;
        double area = getAreaCircle(pi, radius);

        System.out.println("The area of a circle with radius " + radius + " is " + area);
    }
}