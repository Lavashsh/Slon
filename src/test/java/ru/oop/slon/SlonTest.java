package ru.oop.slon;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class SlonTest {

    private final Slon slon = new Slon();

    @Test
    void helpReturnsHelpText() {
        assertEquals("""
                  /help  - показать это сообщение
                  /exit  - выйти из программы
                На любое другое сообщение будет дразнилка.""", slon.handle("/help"));
    }

    @Test
    void exitReturnsNull() {
        assertNull(slon.handle("/exit"));
    }

    @Test
    void ordinaryMessageIsRepeatedInTease() {
        assertEquals("Все говорят \"Купи жирафа\", а ты купи слона!", slon.handle("Купи жирафа"));
    }

    @Test
    void commandsAreCaseInsensitiveAndTrimmed() {
        assertEquals(slon.handle("/help"), slon.handle("  /HELP  "));
    }
}
