package org.evm.domain.entity;

import lombok.*;
import org.evm.lib.base.entity.BaseUUIDEntity;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table(name = ("account_roles"))
@ToString(exclude = {"account", "role"})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccountRole extends BaseUUIDEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = ("account_id"))
    @JsonBackReference
    private Account account;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = ("role_id"))
    @JsonBackReference
    private Role role;
}