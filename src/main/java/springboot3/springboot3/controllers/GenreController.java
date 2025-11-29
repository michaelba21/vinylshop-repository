

package springboot3.springboot3.controllers;

import springboot3.springboot3.entities.GenreEntity;
import springboot3.springboot3.services.GenreService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/genres")
public class GenreController {

    private final GenreService genreService;

 
    public GenreController(GenreService genreService) {
        this.genreService = genreService;
    }

    @GetMapping
    public List<GenreEntity> getAllGenres() {
        return genreService.findAllGenres();
    }

    @GetMapping("/{id}")
    public GenreEntity getGenreById(@PathVariable Long id) {
        return genreService.findGenreById(id);
    }

    @PostMapping
    public GenreEntity createGenre(@RequestBody GenreEntity genre) {
        return genreService.createGenre(genre);
    }

    @PutMapping("/{id}")
    public GenreEntity updateGenre(@PathVariable Long id, @RequestBody GenreEntity genre) {
        return genreService.updateGenre(id, genre);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGenre(@PathVariable Long id) {
        genreService.deleteGenre(id);
        return ResponseEntity.noContent().build();
    }
}