import java.util.Random;

public class EvenOrOdd {

    public static void main(String[] args) {

        Random rand = new Random();
        int randomNumber = rand.nextInt(100) + 1;

        System.out.println("Generated random number: " + randomNumber);

        if (randomNumber % 2 == 0) {
            System.out.println("The number is EVEN (divisible by 2).");
        } else {
            System.out.println("The number is ODD (not divisible by 2).");
        }
    }
}
