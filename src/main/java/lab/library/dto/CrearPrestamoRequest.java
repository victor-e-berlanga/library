package lab.library.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CrearPrestamoRequest(@NotBlank @Size(max=100) String libro, @NotBlank @Size(max=80) String persona) {
    
}