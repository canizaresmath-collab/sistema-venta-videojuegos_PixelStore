package com.pixelstore.dp;

import com.pixelstore.md.ClienteMD;
import com.pixelstore.md.VentaMD;
import com.pixelstore.md.VideojuegoMD;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

/**
 * Datos de ejemplo que se graban la primera vez que se abre el sistema.
 */
final class DatosDemoDP {

    private DatosDemoDP() {
    }

    static void grabar(VideojuegoMD videojuegoMD, ClienteMD clienteMD, VentaMD ventaMD) throws IOException {
        videojuegoMD.grabar(List.of(
                new VideojuegoDP(1, "PS5-001", "God of War Ragnarök", "PS5", "Acción / Aventura", "M", VideojuegoDP.CONDICION_NUEVO, new BigDecimal("69.99"), 8, true),
                new VideojuegoDP(2, "PS5-002", "Spider-Man 2", "PS5", "Acción", "T", VideojuegoDP.CONDICION_NUEVO, new BigDecimal("64.99"), 3, true),
                new VideojuegoDP(3, "NSW-001", "The Legend of Zelda: Tears of the Kingdom", "Nintendo Switch", "Aventura", "E10+", VideojuegoDP.CONDICION_NUEVO, new BigDecimal("59.99"), 5, true),
                new VideojuegoDP(4, "NSW-002", "Mario Kart 8 Deluxe", "Nintendo Switch", "Carreras", "E", VideojuegoDP.CONDICION_SEMINUEVO, new BigDecimal("42.50"), 2, true),
                new VideojuegoDP(5, "XBX-001", "Halo Infinite", "Xbox Series X", "Shooter", "T", VideojuegoDP.CONDICION_SEMINUEVO, new BigDecimal("35.00"), 6, true),
                new VideojuegoDP(6, "PS4-001", "The Last of Us Part II", "PS4", "Supervivencia", "M", VideojuegoDP.CONDICION_SEMINUEVO, new BigDecimal("29.99"), 1, true)));
        clienteMD.grabar(List.of(
                new ClienteDP(1, "1723456784", "Carlos Andrés", "Mendoza Ríos", "0991234567", "carlos.mendoza@email.com", "Av. 12 de Octubre y Patria"),
                new ClienteDP(2, "1719876540", "María Fernanda", "Salazar Vega", "0987654321", "maria.salazar@email.com", "Av. Amazonas N34-120")));
        ventaMD.grabar(List.of());
    }
}
