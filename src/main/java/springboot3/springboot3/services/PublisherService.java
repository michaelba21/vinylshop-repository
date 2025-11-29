
package springboot3.springboot3.services;
import springboot3.springboot3.entities.PublisherEntity;
import springboot3.springboot3.repositories.PublisherRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PublisherService {

    private final PublisherRepository publisherRepository;

    // Spring automatically injects the PublisherRepository bean here
    public PublisherService(PublisherRepository publisherRepository) {
        this.publisherRepository = publisherRepository;
    }

    public List<PublisherEntity> findAllPublishers() {
        return publisherRepository.findAll();
    }

    public PublisherEntity findPublisherById(Long id) {
        Optional<PublisherEntity> publisher = publisherRepository.findById(id);
        return publisher.orElse(null);
    }

    public PublisherEntity createPublisher(PublisherEntity input) {
        return publisherRepository.save(input);
    }

    public PublisherEntity updatePublisher(Long id, PublisherEntity input) {
        PublisherEntity existing = findPublisherById(id);
        if (existing == null) return null;

        existing.setName(input.getName());
        existing.setAddress(input.getAddress());
        existing.setContactDetails(input.getContactDetails());
        return publisherRepository.save(existing);
    }

    public void deletePublisher(Long id) {
        publisherRepository.deleteById(id);
    }
}