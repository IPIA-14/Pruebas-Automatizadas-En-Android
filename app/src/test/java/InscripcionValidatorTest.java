import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Assert.*;
import org.junit.Test;

public class InscripcionValidatorTest {

    @Test
    public void edadMenorA16RetornaFalso() {
        boolean resultado = InscripcionValidator.esValida(15, true);
        assertFalse(resultado);
    }

    @Test
    public void edadCorrectaYDocumentoRetornaVerdadero() {
        boolean resultado = InscripcionValidator.esValida(18, true);
        assertTrue(resultado);
    }

}