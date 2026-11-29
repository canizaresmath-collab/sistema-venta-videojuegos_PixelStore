package com.pixelstore.md;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.List;

/**
 * Funciones comunes de las clases MD: donde se guardan los archivos, como se leen y como se escriben.
 */
public final class ArchivoMD {

    /** Propiedad opcional para usar otra carpeta: java -Dpixelstore.datos=C:\ruta -jar sistema.jar */
    public static final String PROPIEDAD_DIRECTORIO = "pixelstore.datos";

    static final String SEP = "|";
    static final String SEP_REGEX = "\\|";
    static final String[] ARCHIVOS = {"videojuegos.dat", "clientes.dat", "ventas.dat", "detalles_venta.dat"};

    private ArchivoMD() {
    }

    /**
     * Carpeta de datos: {@code <carpeta del usuario>/PixelStore/data}, o la que diga la propiedad
     * {@value #PROPIEDAD_DIRECTORIO}. Si hay datos viejos en {@code ./data} se copian la primera vez.
     */
    public static Path resolver() throws IOException {
        String personalizada = System.getProperty(PROPIEDAD_DIRECTORIO);
        if (personalizada != null && !personalizada.isBlank()) {
            return Path.of(personalizada);
        }
        Path destino = Path.of(System.getProperty("user.home"), "PixelStore", "data");
        migrarSiHaceFalta(Path.of("data"), destino);
        return destino;
    }

    /**
     * Copia los archivos de la carpeta antigua a la nueva solo si la nueva no tiene datos.
     * Los originales no se borran.
     */
    static void migrarSiHaceFalta(Path antigua, Path nueva) throws IOException {
        boolean hayDatosAntiguos = Files.exists(antigua.resolve("videojuegos.dat"))
                || Files.exists(antigua.resolve("clientes.dat"));
        boolean nuevaVacia = Files.notExists(nueva.resolve("videojuegos.dat"))
                && Files.notExists(nueva.resolve("clientes.dat"));
        if (!hayDatosAntiguos || !nuevaVacia
                || antigua.toAbsolutePath().normalize().equals(nueva.toAbsolutePath().normalize())) {
            return;
        }
        Files.createDirectories(nueva);
        for (String archivo : ARCHIVOS) {
            Path origen = antigua.resolve(archivo);
            if (Files.exists(origen)) {
                Files.copy(origen, nueva.resolve(archivo), StandardCopyOption.REPLACE_EXISTING);
            }
        }
    }

    static List<String> leerLineas(Path archivo) throws IOException {
        return Files.readAllLines(archivo, StandardCharsets.UTF_8);
    }

    /**
     * Escribe en un archivo .tmp y despues lo cambia por el original de una sola vez,
     * asi si algo falla a la mitad el archivo original no queda cortado.
     */
    static void escribirSeguro(Path destino, List<String> lineas) throws IOException {
        Files.createDirectories(destino.toAbsolutePath().getParent());
        Path temporal = destino.resolveSibling(destino.getFileName() + ".tmp");
        Files.write(temporal, lineas, StandardCharsets.UTF_8);
        try {
            Files.move(temporal, destino, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
        } catch (AtomicMoveNotSupportedException ex) {
            Files.move(temporal, destino, StandardCopyOption.REPLACE_EXISTING);
        }
    }

    /** Cambia \ , | y saltos de linea para que no rompan el formato del archivo. */
    static String escapar(String texto) {
        if (texto == null) {
            return "";
        }
        return texto.replace("\\", "\\\\").replace("|", "\\p").replace("\n", "\\n").replace("\r", "");
    }

    /** Hace lo contrario de escapar, leyendo caracter por caracter. */
    static String desescapar(String texto) {
        if (texto == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder(texto.length());
        for (int i = 0; i < texto.length(); i++) {
            char ch = texto.charAt(i);
            if (ch == '\\' && i + 1 < texto.length()) {
                char siguiente = texto.charAt(++i);
                switch (siguiente) {
                    case 'n' -> sb.append('\n');
                    case 'p' -> sb.append('|');
                    case '\\' -> sb.append('\\');
                    default -> sb.append('\\').append(siguiente);
                }
            } else {
                sb.append(ch);
            }
        }
        return sb.toString();
    }

    /** Divide una linea y avisa si le faltan columnas en vez de saltarla. */
    static String[] columnas(String linea, int minimo) {
        String[] c = linea.split(SEP_REGEX, -1);
        if (c.length < minimo) {
            throw new IllegalStateException("se esperaban " + minimo + " columnas y hay " + c.length);
        }
        return c;
    }

    static IOException errorDeLinea(Path archivo, int indiceLinea, RuntimeException causa) {
        return new IOException("Datos dañados en " + archivo.getFileName() + ", línea " + (indiceLinea + 1)
                + ": " + causa.getMessage() + ". Corrija o restaure el archivo antes de continuar"
                + " (no se modificó nada para no perder información).", causa);
    }
}
