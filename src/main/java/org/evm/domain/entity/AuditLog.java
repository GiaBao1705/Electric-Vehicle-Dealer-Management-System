package org.evm.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import org.evm.lib.base.entity.BaseUUIDEntity;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = ("audit_logs"))
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuditLog extends BaseUUIDEntity {
    private String entity;
    private UUID entityId;
    private String action;
    @ManyToOne
    @JoinColumn(name = ("account_id"))
    private Account account;
    @Column(nullable = false)
    private LocalDateTime at = LocalDateTime.now();

    @Lob
    @Column(columnDefinition = "text")
    private String detailJson; // store as text/JSON
}