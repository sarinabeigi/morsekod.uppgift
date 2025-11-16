import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class morseService {
    private static HashMap<Character, String> characterToMorsekod = new HashMap<>();
    private static HashMap<String, Character> MorsekodToCharacter = new HashMap<>();

    static {
        characterToMorsekod.put('A', ".-");
        characterToMorsekod.put('B', "-...");
        characterToMorsekod.put('C', "-.-.");
        characterToMorsekod.put('D', "-..");
        characterToMorsekod.put('E', ".");
        characterToMorsekod.put('F', "..-.");
        characterToMorsekod.put('G', "--.");
        characterToMorsekod.put('H', "....");
        characterToMorsekod.put('I', "..");
        characterToMorsekod.put('J', ".---");
        characterToMorsekod.put('K', "-.-");
        characterToMorsekod.put('L', ".-..");
        characterToMorsekod.put('M', "--");
        characterToMorsekod.put('N', "-.");
        characterToMorsekod.put('O', "---");
        characterToMorsekod.put('P', ".--.");
        characterToMorsekod.put('Q', "--.-");
        characterToMorsekod.put('R', ".-.");
        characterToMorsekod.put('S', "...");
        characterToMorsekod.put('T', "-");
        characterToMorsekod.put('U', "..-");
        characterToMorsekod.put('V', "...-");
        characterToMorsekod.put('W', ".--");
        characterToMorsekod.put('X', "-..-");
        characterToMorsekod.put('Y', "-.--");
        characterToMorsekod.put('Z', "--..");

        characterToMorsekod.put(' ', "/");

        for (Map.Entry<Character, String> entry : characterToMorsekod.entrySet()) {
            MorsekodToCharacter.put(entry.getValue(), entry.getKey());
        }
    }

    public static String MorsekodConverter (String input) {

        Scanner sc = new Scanner(System.in);

        if (input.equals("1")) {
            System.out.println("Enter Sentence:");
            String sentence = sc.nextLine().trim().toUpperCase();
            StringBuilder result = new StringBuilder();

            for (char c : sentence.toCharArray()) {
                String morse = characterToMorsekod.get(c);
                if (morse == null) {
                    System.out.println("Error: '" + c + "' cannot be translated");
                    return "";
                }
                result.append(morse);

            }
            return result.toString();

        } else if (input.equals("2")) {
            System.out.println("Enter morse code");
            String sentence = sc.nextLine().trim();
            StringBuilder result = new StringBuilder();

            String[] morseParts = sentence.split(" ");

            for (String part : morseParts) {
                Character ch = MorsekodToCharacter.get(part);
                if (ch == null) {
                    System.out.println("Invalid Morse code. Please try again.");
                    return "";
                }
                result.append(ch).append(" ");
            }
            return result.toString().trim();
        } else {
            System.out.println("bad input");
            return "";

        }
    }
}
