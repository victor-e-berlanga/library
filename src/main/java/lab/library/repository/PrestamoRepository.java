package lab.library.repository;
import lab.library.model.Prestamo;
import lab.library.model.Estado;
import java.util.List;
import java.util.Optional;

public interface PrestamoRepository {
    Prestamo crear(String libro, String persona, Estado estado);
    Optional<Prestamo> buscar(long id);
    List<Prestamo> listar(Estado estado, int tam, int numPag);
    void cambiarEstado(long id, Estado estado);
}
