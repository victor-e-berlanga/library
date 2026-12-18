package lab.library.service;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lab.library.repository.PrestamoRepository;
import lab.library.model.Prestamo;
import lab.library.domain.ReglasPrestamo;
import lab.library.exception.PrestamoNoEncontradoException;
import lab.library.model.Estado;

@Service
public class PrestamoService {
    private final PrestamoRepository data;
    
    public PrestamoService(PrestamoRepository data) {
        this.data = data;
    }

    @Transactional
    public Prestamo crear(String libro, String persona) {
        return data.crear(ReglasPrestamo.libro(libro), ReglasPrestamo.persona(persona), Estado.ACTIVO);
    }
    
    @Transactional(readOnly = true)
    public Prestamo obtener(long id) {
        return data.buscar(id).orElseThrow(() -> new PrestamoNoEncontradoException(id));
    }
    
    @Transactional(readOnly = true)
    public List<Prestamo> listar(Estado estado, int tam, int numPag) {
        ReglasPrestamo.paginacion(tam, numPag);
        return data.listar(estado, tam, numPag);
    }
    
    @Transactional
    public Prestamo devolver(long id) {
        Prestamo prestamo = obtener(id);
        if(prestamo.estado() == Estado.DEVUELTO) {
            return prestamo;
        }

        data.cambiarEstado(id, Estado.DEVUELTO);
        return obtener(id);
    }
}