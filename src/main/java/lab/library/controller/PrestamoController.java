package lab.library.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;

import jakarta.validation.Valid;
import lab.library.dto.CrearPrestamoRequest;
import lab.library.model.Estado;
import lab.library.model.Prestamo;
import lab.library.service.PrestamoService;

@RestController
@RequestMapping("/prestamos")
public class PrestamoController {
    private final PrestamoService service;

    public PrestamoController(PrestamoService service) { this.service = service; }

    @PostMapping(consumes="application/json")
    public ResponseEntity<Prestamo> crear(@Valid @RequestBody CrearPrestamoRequest crearPrestamoRequest) {
        Prestamo prestamo = service.crear(crearPrestamoRequest.libro(), crearPrestamoRequest.persona());
        return ResponseEntity.created(URI.create("/prestamos/" + prestamo.id())).body(prestamo);
    }

    @GetMapping
    public List<Prestamo> listar(@RequestParam(required = false) Estado estado, @RequestParam(defaultValue = "10") int size, @RequestParam(defaultValue = "0") int page) {
        return service.listar(estado, size, page);
    }

    @GetMapping("/{id}")
    public Prestamo obtener(@PathVariable("id") long id) { 
        return service.obtener(id); 
    }

    @PutMapping("/{id}/devolucion")
    public Prestamo devolver(@PathVariable("id") long id) {
        return service.devolver(id);
    }
}
