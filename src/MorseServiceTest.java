import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;


class MorseServiceTest {
    @Test
    void testTextToMorse_HELLO() {
        System.setIn(new ByteArrayInputStream("HELLO\n".getBytes()));
        String result = morseService.MorsekodConverter("1");
        assertEquals("......-...-..---", result);
    }

    @Test
    void testTextToMorse_HI() {
        System.setIn(new ByteArrayInputStream("HI\n".getBytes()));
        String result = morseService.MorsekodConverter("1");
        assertTrue(result.contains("......"));
    }

    @Test
    void testMorseToText_HELLO() {
        System.setIn(new ByteArrayInputStream(".... . .-.. .-.. ---\n".getBytes()));
        String result = morseService.MorsekodConverter("2");

        assertEquals("H E L L O", result.trim());
    }

    @Test
    void testMorseToText_withSpace() {
        System.setIn(new ByteArrayInputStream(".... .. - .... . .-. .\n".getBytes()));
        String result = morseService.MorsekodConverter("2");
        assertEquals("H I T H E R E", result.trim());
    }

    @Test
    void testTextToMorse_fullAlphabet() {
        System.setIn(new ByteArrayInputStream("ABCDEFGHIJKLMNOPQRSTUVWXYZ\n".getBytes()));
        String result = morseService.MorsekodConverter("1");
        assertTrue(result.startsWith(".-"));
        assertTrue(result.endsWith("--.."));
    }

    //Felhanteringar
    @Test
    void testTextToMorse_invalidCharacter() {
        System.setIn(new ByteArrayInputStream("HEJ%\n".getBytes()));
        String result = morseService.MorsekodConverter("1");
        assertEquals("", result);
    }

    @Test
    void testMorseToText_invalidMorse() {
        System.setIn(new ByteArrayInputStream("..--..\n".getBytes()));
        String result = morseService.MorsekodConverter("2");
        assertEquals("", result);
    }
}
