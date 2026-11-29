package epis.edu.unsch.banco.infraestructura.salida;

import epis.edu.unsch.banco.aplicacion.puertos.MovimientoRepository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class MemoriaMovimientoRepository implements MovimientoRepository {
    private final List<String> movimientos = new ArrayList<>();

    @Override
    public void guardar(String movimiento) {
        movimientos.add(LocalDateTime.now() + " | " + movimiento);
    }

    public List<String> listarMovimientos() {
        return List.copyOf(movimientos);
    }
}