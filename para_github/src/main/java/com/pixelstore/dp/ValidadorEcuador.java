package com.pixelstore.dp;

/**
 * Validaciones de Ecuador: cedula, RUC y telefono.
 */
public final class ValidadorEcuador {

    private ValidadorEcuador() {
    }

    /**
     * Valida una cédula ecuatoriana de 10 dígitos: código de provincia (01-24 o 30),
     * tercer dígito menor a 6 y dígito verificador según el algoritmo módulo 10.
     */
    public static boolean esCedulaValida(String cedula) {
        if (cedula == null || !cedula.matches("\\d{10}")) {
            return false;
        }
        int provincia = Integer.parseInt(cedula.substring(0, 2));
        if (!((provincia >= 1 && provincia <= 24) || provincia == 30)) {
            return false;
        }
        if (cedula.charAt(2) - '0' >= 6) {
            return false;
        }
        int suma = 0;
        for (int i = 0; i < 9; i++) {
            int valor = (cedula.charAt(i) - '0') * (i % 2 == 0 ? 2 : 1);
            suma += valor > 9 ? valor - 9 : valor;
        }
        int verificador = (10 - suma % 10) % 10;
        return verificador == cedula.charAt(9) - '0';
    }

    /**
     * Valida un RUC de 13 dígitos.
     * <ul>
     *     <li>Persona natural (tercer dígito 0-5): los 10 primeros dígitos deben ser una cédula válida.</li>
     *     <li>Sociedades públicas (6) o privadas (9): se valida provincia y establecimiento, sin dígito
     *     verificador, porque el SRI ya emite RUC de sociedades que no cumplen el módulo 11.</li>
     * </ul>
     * En todos los casos los 3 últimos dígitos (establecimiento) no pueden ser 000.
     */
    public static boolean esRucValido(String ruc) {
        if (ruc == null || !ruc.matches("\\d{13}") || ruc.endsWith("000")) {
            return false;
        }
        int tercero = ruc.charAt(2) - '0';
        if (tercero < 6) {
            return esCedulaValida(ruc.substring(0, 10));
        }
        if (tercero == 6 || tercero == 9) {
            int provincia = Integer.parseInt(ruc.substring(0, 2));
            return (provincia >= 1 && provincia <= 24) || provincia == 30;
        }
        return false;
    }

    /**
     * Acepta una cédula (10 dígitos) o un RUC (13 dígitos) válidos.
     */
    public static boolean esIdentificacionValida(String identificacion) {
        if (identificacion == null) {
            return false;
        }
        String limpia = identificacion.trim();
        return limpia.length() == 10 ? esCedulaValida(limpia) : esRucValido(limpia);
    }

    /**
     * Quita espacios, guiones y paréntesis de un número telefónico.
     */
    public static String normalizarTelefono(String telefono) {
        return telefono == null ? "" : telefono.replaceAll("[\\s()\\-]", "");
    }

    /**
     * Valida un teléfono ecuatoriano: celular 09XXXXXXXX (10 dígitos)
     * o convencional 0[2-7]XXXXXXX (9 dígitos, con código de provincia).
     */
    public static boolean esTelefonoValido(String telefono) {
        String t = normalizarTelefono(telefono);
        return t.matches("09\\d{8}") || t.matches("0[2-7]\\d{7}");
    }

    /**
     * Revisa la cedula/RUC y el telefono antes de ingresar o modificar un cliente y devuelve el
     * telefono sin espacios ni guiones. No se usa al cargar los archivos para no bloquear datos viejos.
     */
    public static String validarCliente(String cedula, String telefono) {
        if (!esIdentificacionValida(cedula)) {
            throw new IllegalArgumentException(
                    "[ADVERTENCIA] La cédula/RUC '" + cedula + "' no es válida. Revise los dígitos "
                            + "(cédula de 10 dígitos o RUC de 13 terminado en 001).");
        }
        if (!esTelefonoValido(telefono)) {
            throw new IllegalArgumentException(
                    "[ADVERTENCIA] El teléfono no es válido. Use un celular de 10 dígitos (09XXXXXXXX) "
                            + "o un convencional de 9 dígitos con código de provincia (02XXXXXXX).");
        }
        return normalizarTelefono(telefono);
    }
}
