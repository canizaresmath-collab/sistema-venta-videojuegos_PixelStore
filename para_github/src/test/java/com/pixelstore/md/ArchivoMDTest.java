package com.pixelstore.md;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas de la ubicación de la carpeta de datos y la copia desde la carpeta antigua ./data.
 */
class ArchivoMDTest {

    @TempDir
    Path tempDir;

    @Test
    void copiaLosDatosAntiguosSiLaNuevaCarpetaEstaVacia() throws Exception {
        Path antigua = Files.createDirectories(tempDir.resolve("data"));
        Files.writeString(antigua.resolve("videojuegos.dat"), "juegos");
        Files.writeString(antigua.resolve("ventas.dat"), "ventas");
        Path nueva = tempDir.resolve("home/PixelStore/data");

        ArchivoMD.migrarSiHaceFalta(antigua, nueva);

        assertEquals("juegos", Files.readString(nueva.resolve("videojuegos.dat")));
        assertEquals("ventas", Files.readString(nueva.resolve("ventas.dat")));
        assertTrue(Files.exists(antigua.resolve("videojuegos.dat")), "no debe borrar los originales");
    }

    @Test
    void noSobrescribeSiLaNuevaCarpetaYaTieneDatos() throws Exception {
        Path antigua = Files.createDirectories(tempDir.resolve("data"));
        Files.writeString(antigua.resolve("videojuegos.dat"), "viejo");
        Path nueva = Files.createDirectories(tempDir.resolve("nueva"));
        Files.writeString(nueva.resolve("videojuegos.dat"), "actual");

        ArchivoMD.migrarSiHaceFalta(antigua, nueva);

        assertEquals("actual", Files.readString(nueva.resolve("videojuegos.dat")));
    }

    @Test
    void sePuedeElegirOtraCarpetaConUnaPropiedad() throws Exception {
        String anterior = System.getProperty(ArchivoMD.PROPIEDAD_DIRECTORIO);
        try {
            System.setProperty(ArchivoMD.PROPIEDAD_DIRECTORIO, tempDir.toString());
            assertEquals(tempDir, ArchivoMD.resolver());
        } finally {
            if (anterior == null) {
                System.clearProperty(ArchivoMD.PROPIEDAD_DIRECTORIO);
            } else {
                System.setProperty(ArchivoMD.PROPIEDAD_DIRECTORIO, anterior);
            }
        }
    }
}
