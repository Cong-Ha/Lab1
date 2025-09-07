//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        String nameInput = System.console().readLine("Enter your name: ");
        String ageInput = System.console().readLine("Enter your age: ");
        int age = Integer.parseInt(ageInput);

        System.out.printf("Hello " + nameInput + "\n");
        if(age >= 18){
            System.out.printf("You are eligible to vote");
        }
        else {
            System.out.printf("You are not eligible to vote");
        }


    }
}