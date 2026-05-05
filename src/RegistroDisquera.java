import java.util.ArrayList;
import java.util.List;

public class RegistroDisquera {
    private static RegistroDisquera instanciaUnica;

    private List<String> artistas;


    private RegistroDisquera() {
        artistas = new ArrayList<>();
    }

    public static RegistroDisquera getInstance() {
        if (instanciaUnica == null) {
            instanciaUnica = new RegistroDisquera();
        }
        return instanciaUnica;
    }

    public void registrarArtista(String nombre) {
        artistas.add(nombre);
    }


    public void mostrarArtistas() {
        System.out.println("Artistas registrados en el catálogo maestro:");
        for (String artista : artistas) {
            System.out.println("- " + artista);
        }
    }
}