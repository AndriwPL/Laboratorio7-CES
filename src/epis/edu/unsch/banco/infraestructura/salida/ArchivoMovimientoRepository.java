package epis.edu.unsch.banco.infraestructura.salida;

import epis.edu.unsch.banco.aplicacion.puertos.MovimientoRepository;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class ArchivoMovimientoRepository implements MovimientoRepository {
    private static final String ARCHIVO = "movimientos.txt";

    @Override
    public void guardar(String movimiento) {
        try (FileWriter archivo = new FileWriter(ARCHIVO, true)) {
            archivo.write(LocalDateTime.now() + " | " + movimiento + "\n");
        } catch (IOException e) {
            System.err.println("Error al guardar el movimiento: " + e.getMessage());
        }
    }
}
