package org.evm.domain.entity;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "contract_signatures")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ContractSignature {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(name = "contract_id", nullable = false)
    private UUID contractId;

    @Column(name = "signer_role", nullable = false, length = 16)
    private String signerRole; // BUYER/SELLER

    @Column(name = "signer_name", nullable = false)
    private String signerName;

    @Column(name = "signer_id_no")
    private String signerIdNo;

    @Column(name = "signature_meta", columnDefinition = "jsonb")
    @JdbcTypeCode(SqlTypes.JSON)
    private String signatureMeta;

    @Column(name = "signed_at", nullable = false)
    private Instant signedAt;

    @PrePersist
    void onCreate() {
        if (signedAt == null) {
            signedAt = Instant.now();
        }
    }
}