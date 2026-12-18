package lab.library.repository;
import lab.library.model.Prestamo;
import lab.library.model.Estado;
import java.sql.PreparedStatement;
import java.util.*;
import org.springframework.jdbc.core.*;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.stereotype.Repository;

@Repository
public class PrestamoJdbcRepository implements PrestamoRepository {
    private final JdbcTemplate db;
    public PrestamoJdbcRepository(JdbcTemplate db) { this.db = db; }

    private static final RowMapper<Prestamo> FILA = (result, number) -> new Prestamo(
        result.getLong("id"), result.getString("libro"), result.getString("persona"), Estado.valueOf(result.getString("estado"))
    );

    @Override public Prestamo crear(String libro, String persona, Estado estado) {
        var keys = new GeneratedKeyHolder();

        db.update(c -> {
            PreparedStatement p = c.prepareStatement(
                "INSERT INTO prestamos(libro, persona, estado) VALUES (?, ?, ?)", new String[]{"ID"}
            );

            p.setString(1, libro);
            p.setString(2, persona);
            p.setString(3, estado.name());

            return p;
        }, keys);

        long id = Objects.requireNonNull(keys.getKey()).longValue();
        return new Prestamo(id, libro, persona, estado);
    }

    @Override 
    public Optional<Prestamo> buscar(long id) {
        return db.query("SELECT * FROM prestamos WHERE id = ?", FILA, id).stream().findFirst();
    }

    @Override 
    public List<Prestamo> listar(Estado estado, int tam, int numPag) {
        if(estado == null) {
            return db.query("SELECT * FROM prestamos ORDER BY id ASC LIMIT ? OFFSET ?", FILA, tam, (long) tam * numPag);
        }

        return db.query("SELECT * FROM prestamos WHERE estado = ? ORDER BY id ASC LIMIT ? OFFSET ?", FILA, estado.name(), tam, (long) tam * numPag);
    }

    @Override 
    public void cambiarEstado(long id, Estado estado) {
        db.update("UPDATE prestamos SET estado = ? WHERE id = ?", estado.name(), id);
    }
}