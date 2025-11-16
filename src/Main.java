import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        morseService mService = new morseService();
        Scanner sc = new Scanner(System.in);

        System.out.println("Morsecode Converter");
        System.out.println("Choose your conversion");
        System.out.println("1) Text");
        System.out.println("2) Morse code");

        String choice = sc.nextLine();
        String output = morseService.MorsekodConverter(choice);

        System.out.println("Your input " + choice + " Is converted to = " + output);
    }
}
