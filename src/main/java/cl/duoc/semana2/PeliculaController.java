package cl.duoc.semana2;
 

// import cl.duoc.semana2.model.Pelicula;
// import cl.duoc.semana2.Pelicula.;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.List;
 

@RestController
@RequestMapping("/peliculas")
public class PeliculaController {

    private List<Pelicula> peliculas = new ArrayList<>();

    @PostConstruct
    public void init() {
        peliculas.add(new Pelicula(1L, "El Padrino", 1972, "Francis Ford Coppola", "Drama",
                "La historia de la familia Corleone, una de las más poderosas dinastías del crimen organizado en América."));
        peliculas.add(new Pelicula(2L, "El Señor de los Anillos: La Comunidad del Anillo", 2001, "Peter Jackson", "Fantasía",
                "Un joven hobbit debe emprender una peligrosa travesía para destruir un anillo de poder antes de que caiga en manos del mal."));
        peliculas.add(new Pelicula(3L, "Inception", 2010, "Christopher Nolan", "Ciencia Ficción",
                "Un ladrón especializado en el arte de la extracción de secretos del subconsciente es contratado para implantar una idea en la mente de un heredero corporativo."));
        peliculas.add(new Pelicula(4L, "Parásitos", 2019, "Bong Joon-ho", "Thriller",
                "Una familia de bajos recursos se infiltra en la vida de una familia adinerada, desencadenando una serie de eventos inesperados."));
        peliculas.add(new Pelicula(5L, "Interestelar", 2014, "Christopher Nolan", "Ciencia Ficción",
                "Un grupo de astronautas viaja a través de un agujero de gusano en busca de un nuevo hogar para la humanidad."));
    }

    @GetMapping
    public List<Pelicula> obtenerTodas() {
        return peliculas;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pelicula> obtenerPorId(@PathVariable Long id) {

         
        // Vengo de .net alla seria con LINQ, por lo que busque la siguiente es alternativa para buscar
        return peliculas.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
                
    }
}
