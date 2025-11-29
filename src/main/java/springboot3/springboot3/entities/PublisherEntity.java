
// ik heb nu hier automatisch:getId() van BaseEntity,getCreateDate() van BaseEntity, getEditDate() van BaseEntity
package springboot3.springboot3.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "publishers")
public class PublisherEntity extends BaseEntity {

    @Column(nullable = false)
    private String name;

    private String address;

    @Column(name = "contact_details")
    private String contactDetails;

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getContactDetails() {
        return contactDetails;
    }

    public void setContactDetails(String contactDetails) {
        this.contactDetails = contactDetails;
    }
    
}