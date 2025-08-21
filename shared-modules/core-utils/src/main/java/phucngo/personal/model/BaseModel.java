package phucngo.personal.model;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@MappedSuperclass
public abstract class BaseModel {
    @Id
    @Column(name = "id", nullable = false, unique = true, updatable = false)
    private String id = UUID.randomUUID().toString();

    @CreationTimestamp // JPA sẽ auto set lúc insert
    private Instant createdAt;

    @UpdateTimestamp // JPA sẽ auto set lúc update
    private Instant updatedAt;

    protected BaseModel() {
    }
}
