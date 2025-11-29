

package springboot3.springboot3.services;
import springboot3.springboot3.entities.GenreEntity;
import springboot3.springboot3.repositories.GenreRepository; 
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class GenreService {

    private final GenreRepository genreRepository;
//constructor injection
    public GenreService(GenreRepository genreRepository) {
        this.genreRepository = genreRepository;
    }

    public List<GenreEntity> findAllGenres() {
        return genreRepository.findAll();
    }

    public GenreEntity findGenreById(Long id) {
        Optional<GenreEntity> genre = genreRepository.findById(id);
        return genre.orElse(null);
    }

    public GenreEntity createGenre(GenreEntity input) {
        return genreRepository.save(input);
    }

    public GenreEntity updateGenre(Long id, GenreEntity input) {
        GenreEntity existing = findGenreById(id);
        if (existing == null) return null;

        existing.setName(input.getName());
        existing.setDescription(input.getDescription());
        return genreRepository.save(existing);
    }

    public void deleteGenre(Long id) {
        genreRepository.deleteById(id);
    }
}