package lab.library.exception;

public class PrestamoNoEncontradoException extends RuntimeException {
    public PrestamoNoEncontradoException(long id) { 
        super("No existe el prestamo con id: " + id); 
    }
}
