package org.evm.domain.entity;

import jakarta.persistence.*;
import org.evm.domain.constant.CustomerType;
import org.evm.lib.base.entity.BaseUUIDEntity;
import lombok.*;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = ("customers"))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Customer extends BaseUUIDEntity {
    @Column(nullable = false)
    private String fullName;

    private String email;
    private String phone;
    private String address;
    private LocalDateTime dob;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CustomerType customerType;

    @OneToMany(mappedBy = "customer")
    @Builder.Default
    private Set<Agreement> agreements = new HashSet<>();
}
