//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        String inputOne = System.console().readLine("Enter first number: ");
        String inputTwo = System.console().readLine("Enter second number: ");


        System.out.println("""
                1. Addition
                2. Subtraction
                3. Multiplication
                4. Division
                """);
        String choiceInput = System.console().readLine("Enter your choice: ");

        int choice = Integer.parseInt(choiceInput);

        switch (choice){
            case 1:
                int inOne = Integer.parseInt(inputOne);
                int inTwo = Integer.parseInt(inputTwo);
                int addResult = inOne + inTwo;
                System.out.println("Addition result = " + addResult);
                break;

            case 2:
                int inOneSub = Integer.parseInt(inputOne);
                int inTwoSub = Integer.parseInt(inputTwo);
                int subResult = inOneSub - inTwoSub;
                System.out.println("Subtraction result = " + subResult);
                break;

            case 3:
                int inOneMult = Integer.parseInt(inputOne);
                int inTwoMult = Integer.parseInt(inputTwo);
                int multResult = inOneMult * inTwoMult;
                System.out.println("Multiplication result = " + multResult);
                break;

            case 4:
                int inOneDiv = Integer.parseInt(inputOne);
                int inTwoDiv = Integer.parseInt(inputTwo);
                int divResult = inOneDiv * inTwoDiv;
                System.out.println("Multiplication result = " + divResult);
                break;

                default: System.out.println("Invalid choice.");
        }

    }
}