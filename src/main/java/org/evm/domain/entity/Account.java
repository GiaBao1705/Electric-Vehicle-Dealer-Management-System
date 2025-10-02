package org.evm.domain.entity;

import org.evm.lib.base.entity.BaseUUIDEntity;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;
import java.util.Set;

@Entity
@Table(name = ("accounts"))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Inheritance(strategy = InheritanceType.JOINED)
public class Account extends BaseUUIDEntity {

    @Column(name = ("email"), nullable = false, unique = true)
    private String email;

    @Column(name = ("username"), nullable = false)
    private String username;

    @Column(name = ("password"), nullable = false)
    private String hashPassword;

    @Column(name = ("phone_number"), nullable = false, unique = true)
    private String phoneNumber;

    @OneToMany(mappedBy = "account", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @JsonManagedReference
    private Set<AccountRole> accountRoles;

    @OneToOne(mappedBy = "account")
    private Staff staff;

}
