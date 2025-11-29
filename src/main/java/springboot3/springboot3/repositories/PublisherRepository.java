
package springboot3.springboot3.repositories;
import springboot3.springboot3.entities.PublisherEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
//interface for Publisher repository
@Repository
public interface PublisherRepository extends JpaRepository<PublisherEntity, Long> {
}