package com.pixelstore.md;

import com.pixelstore.dp.VideojuegoDP;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import static com.pixelstore.md.ArchivoMD.SEP;
import static com.pixelstore.md.ArchivoMD.columnas;
import static com.pixelstore.md.ArchivoMD.desescapar;
import static com.pixelstore.md.ArchivoMD.errorDeLinea;
import static com.pixelstore.md.ArchivoMD.escapar;

/**
 * Manejo de datos de los videojuegos (archivo videojuegos.dat).
 */
public class VideojuegoMD {

    private final Path archivo;

    public VideojuegoMD(Path directorioDatos) {
        this.archivo = directorioDatos.resolve("videojuegos.dat");
    }

    /** Indica si el archivo ya existe (se usa para saber si es la primera vez que se abre el sistema). */
    public boolean existe() {
        return Files.exists(archivo);
    }

    /**
     * Consulta general: devuelve todos los videojuegos guardados.
     */
    public List<VideojuegoDP> consultar() throws IOException {
        List<VideojuegoDP> lista = new ArrayList<>();
        if (Files.notExists(archivo)) {
            return lista;
        }
        List<String> lineas = ArchivoMD.leerLineas(archivo);
        for (int n = 0; n < lineas.size(); n++) {
            String linea = lineas.get(n);
            if (linea.isBlank()) {
                continue;
            }
            try {
                String[] c = columnas(linea, 10);
                lista.add(new VideojuegoDP(
                        Integer.parseInt(c[0]),
                        desescapar(c[1]),
                        desescapar(c[2]),
                        desescapar(c[3]),
                        desescapar(c[4]),
                        desescapar(c[5]),
                        desescapar(c[6]),
                        new BigDecimal(c[7]),
                        Integer.parseInt(c[8]),
                        Boolean.parseBoolean(c[9])
                ));
            } catch (RuntimeException ex) {
                throw errorDeLinea(archivo, n, ex);
            }
        }
        return lista;
    }

    /**
     * Graba la lista completa de videojuegos. Se usa al insertar, modificar, reponer stock o desactivar.
     */
    public void grabar(List<VideojuegoDP> videojuegos) throws IOException {
        List<String> lineas = new ArrayList<>();
        for (VideojuegoDP v : videojuegos) {
            lineas.add(String.join(
                    SEP,
                    String.valueOf(v.getIdVideojuego()),
                    escapar(v.getCodigo()),
                    escapar(v.getTitulo()),
                    escapar(v.getPlataforma()),
                    escapar(v.getGenero()),
                    escapar(v.getClasificacionEsrb()),
                    escapar(v.getCondicion()),
                    v.getPrecioUnitario().toPlainString(),
                    String.valueOf(v.getStock()),
                    String.valueOf(v.isActivo())
            ));
        }
        ArchivoMD.escribirSeguro(archivo, lineas);
    }
}
