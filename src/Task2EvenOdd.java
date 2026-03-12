import java.util.Random;

public class Task2EvenOdd {

    static int randomNumberTouati;
    static Random randomTouati = new Random();

    public static void main(String[] args) {

        randomNumberTouati = randomTouati.nextInt(100) + 1;

        System.out.println("Generated random number between 1 and 100: " + randomNumberTouati);

        if (randomNumberTouati % 2 == 0) {
            System.out.println("The number is EVEN (divisible by 2).");
        } else {
            System.out.println("The number is ODD (not divisible by 2).");
        }
    }
}