package lab.library.domain;

public final class ReglasPrestamo {
    private ReglasPrestamo() {}

    private static String testNullBlankLength(String entrada, int max, String message) {
        if(entrada == null) {
            throw new IllegalArgumentException(message);
        }
        
        String entradaCorta = entrada.strip();
        
        if(entradaCorta.isBlank() || entradaCorta.length() > max) {
            throw new IllegalArgumentException(message);
        }

        return entradaCorta;
    }
    
    public static String libro(String entrada) {
        return testNullBlankLength(entrada, 100, "Nombre de libro invalido");
    }
    
    public static String persona(String entrada) {
        return testNullBlankLength(entrada, 80, "Nombre de persona invalido");
    }

    public static void paginacion(int size, int page) {
        if(page < 0 || size < 1 || size > 100) {
            throw new IllegalArgumentException("Tamaño invalido de pagina");
        }
    }
}