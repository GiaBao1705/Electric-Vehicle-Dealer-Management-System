package org.evm.domain.entity;

import lombok.*;
import org.evm.lib.base.entity.BaseSequenceEntity;
import jakarta.persistence.*;

@Entity
@Table(name = ("roles"))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Role extends BaseSequenceEntity {
    @Column(name = ("code"), unique = true, nullable = false, length = 20)
    private String code;
    @Column(name = ("name"), unique = true, nullable = false)
    private String name;
    @Column(name = ("description"), nullable = false)
    private String description;
    @Column(name = ("is_active"), columnDefinition = "BOOLEAN DEFAULT TRUE")
    private boolean isActive;
}