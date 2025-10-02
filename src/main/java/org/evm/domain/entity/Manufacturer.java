package org.evm.domain.entity;

import jakarta.persistence.*;
import lombok.*;
import org.evm.domain.constant.ManufacturerType;
import org.evm.lib.base.entity.BaseSequenceEntity;

import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = ("manufacturers"))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Manufacturer extends BaseSequenceEntity {

    @Column(nullable = false, length = 50, unique = true)
    private String code;

    @Column(nullable = false, length = 150)
    private String name;

    @Column(nullable = false, length = 80)
    private String country;

    @Column(nullable = false)
    private boolean active = true;

    @Enumerated(EnumType.STRING)
    private ManufacturerType type;

    @OneToMany(mappedBy = "manufacturer", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Dealer> dealers = new LinkedHashSet<>();

}
