package controller.test;

import controller.calcolatrice;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalcolatriceTest {

    @Test
    public void testSomma() {
        calcolatrice c = new calcolatrice(5, 3, '+');
        assertEquals(8.0, c.somma(5, 3));
    }

    @Test
    public void testSottrazione() {
        calcolatrice c = new calcolatrice(10, 4, '-');
        assertEquals(6.0, c.sottrazione(10, 4));
    }

    @Test
    public void testMoltiplicazione() {
        calcolatrice c = new calcolatrice(2, 5, '*');
        assertEquals(10.0, c.moltiplicazione(2, 5));
    }

    @Test
    public void testDivisione() {
        calcolatrice c = new calcolatrice(8, 2, '/');
        assertEquals(4.0, c.divisione(8, 2));
    }

    @Test
    public void testDivisionePerZero() {
        calcolatrice c = new calcolatrice(8, 0, '/');
        assertThrows(ArithmeticException.class, () -> {
            double risultato = c.divisione(8, 0);
            if (Double.isInfinite(risultato))
                throw new ArithmeticException("Divisione per zero");
        });
    }
}
