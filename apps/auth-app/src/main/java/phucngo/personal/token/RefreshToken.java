package phucngo.personal.token;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;
import java.time.Instant;

@Entity
@Table(name = "refresh_tokens")
@NoArgsConstructor
@Getter
@Setter
public class RefreshToken {
    @Id
    private String id = UUID.randomUUID().toString();

    @Column(nullable=false, unique=true)
    private String jti;

    @Column(nullable=false)
    private String userId;

    @Column(nullable=false)
    private Instant expiresAt;

    private boolean revoked = false;
    private String replacedBy; // jti mới khi rotation

    private String userAgent;
    private String ip;
}
