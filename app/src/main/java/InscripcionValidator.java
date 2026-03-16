public class InscripcionValidator {

    public static boolean esValida(int edad, boolean tieneDocumento) {
        return edad >= 16 && tieneDocumento;
    }

}