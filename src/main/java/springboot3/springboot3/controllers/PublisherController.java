

package springboot3.springboot3.controllers;
import springboot3.springboot3.entities.PublisherEntity;
import springboot3.springboot3.services.PublisherService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/publishers")
public class PublisherController {

    private final PublisherService publisherService;

    // Spring automatically injects the PublisherService bean here
    public PublisherController(PublisherService publisherService) {
        this.publisherService = publisherService;
    }

    @GetMapping
    public List<PublisherEntity> getAllPublishers() {
        return publisherService.findAllPublishers();
    }

    @GetMapping("/{id}")
    public PublisherEntity getPublisherById(@PathVariable Long id) {
        return publisherService.findPublisherById(id);
    }

    @PostMapping
    public PublisherEntity createPublisher(@RequestBody PublisherEntity publisher) {
        return publisherService.createPublisher(publisher);
    }

    @PutMapping("/{id}")
    public PublisherEntity updatePublisher(@PathVariable Long id, @RequestBody PublisherEntity publisher) {
        return publisherService.updatePublisher(id, publisher);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePublisher(@PathVariable Long id) {
        publisherService.deletePublisher(id);
        return ResponseEntity.noContent().build();
    }
}