package candidatos;

import java.util.regex.Pattern;

/**
 * Expresiones regulares para validar DNI, teléfono y CP.
 *
 * @author leo-calvo
 */
public class Validaciones {

    // DNI: 8 números y 1 letra
    private static final Pattern DNI = Pattern.compile("^[0-9]{8}[A-Za-z]$");
    // Teléfono: 9 números, empieza por 6, 7, 8 o 9
    private static final Pattern TELEFONO = Pattern.compile("^[6-9][0-9]{8}$");
    // CP: 5 números, los dos primeros entre 01 y 52 (provincias de España)
    private static final Pattern CP = Pattern.compile("^(0[1-9]|[1-4][0-9]|5[0-2])[0-9]{3}$");

    public static boolean dniValido(String dni) {
        return DNI.matcher(dni).matches();
    }

    public static boolean telefonoValido(String telefono) {
        return TELEFONO.matcher(telefono).matches();
    }

    public static boolean cpValido(String cp) {
        return CP.matcher(cp).matches();
    }
}
