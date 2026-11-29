package com.pixelstore.md;

import com.pixelstore.dp.ClienteDP;

import java.io.IOException;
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
 * Manejo de datos de los clientes (archivo clientes.dat).
 */
public class ClienteMD {

    private final Path archivo;

    public ClienteMD(Path directorioDatos) {
        this.archivo = directorioDatos.resolve("clientes.dat");
    }

    public boolean existe() {
        return Files.exists(archivo);
    }

    /**
     * Consulta general: devuelve todos los clientes guardados.
     */
    public List<ClienteDP> consultar() throws IOException {
        List<ClienteDP> lista = new ArrayList<>();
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
                String[] c = columnas(linea, 7);
                lista.add(new ClienteDP(
                        Integer.parseInt(c[0]),
                        desescapar(c[1]),
                        desescapar(c[2]),
                        desescapar(c[3]),
                        desescapar(c[4]),
                        desescapar(c[5]),
                        desescapar(c[6])
                ));
            } catch (RuntimeException ex) {
                throw errorDeLinea(archivo, n, ex);
            }
        }
        return lista;
    }

    /**
     * Graba la lista completa de clientes. Se usa al insertar y al modificar.
     */
    public void grabar(List<ClienteDP> clientes) throws IOException {
        List<String> lineas = new ArrayList<>();
        for (ClienteDP cl : clientes) {
            lineas.add(String.join(
                    SEP,
                    String.valueOf(cl.getIdCliente()),
                    escapar(cl.getCedula()),
                    escapar(cl.getNombres()),
                    escapar(cl.getApellidos()),
                    escapar(cl.getTelefono()),
                    escapar(cl.getCorreo()),
                    escapar(cl.getDireccion())
            ));
        }
        ArchivoMD.escribirSeguro(archivo, lineas);
    }
}
