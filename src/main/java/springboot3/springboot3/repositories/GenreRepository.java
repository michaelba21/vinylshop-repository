

package springboot3.springboot3.repositories;

import springboot3.springboot3.entities.GenreEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
//interface for Genre repository
@Repository
public interface GenreRepository extends JpaRepository<GenreEntity, Long> {
}