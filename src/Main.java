import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        char choice;
        String result;

        System.out.println("Party Affilication Menu:");
        System.out.println("D = democrat");
        System.out.println("R = Republican");
        System.out.println("I = Independent");
        System.out.println("Enter your choice (D, R, or i): ");

        choice = input.next().charAt(0);

        if (choice == 'D') {
            result = "You get a Democratic Donkey. ";
        } else if (choice == 'R') {
            result = "You get a Republican Elephant.";
        } else if (choice == 'I') {
            result = "You get an Independent Person. ";
        } else {
            result = "You get Other. ";
        }
        System.out.println(result);
    }
}