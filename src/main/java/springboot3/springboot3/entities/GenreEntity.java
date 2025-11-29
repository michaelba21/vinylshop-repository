

// ik heb nu hier automatisch:getId() van BaseEntity,getCreateDate() van BaseEntity, getEditDate() van BaseEntity
package springboot3.springboot3.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "genres")
public class GenreEntity extends BaseEntity {

    @Column(nullable = false)
    private String name;

    private String description;

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}