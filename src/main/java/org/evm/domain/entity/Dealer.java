package org.evm.domain.entity;

import jakarta.persistence.*;
import org.evm.lib.base.entity.BaseUUIDEntity;
import lombok.*;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = ("dealers"))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Dealer extends BaseUUIDEntity {

    @Column(nullable = false, length = 50)
    private String code;

    @Column(name = ("dealer_name"))
    private String name;

    @Column(length = 30)
    private String phone;

    @Column(length = 150)
    private String email;

    @Column(name = ("address"), length = 255)
    private String address;

    //    private String taxCode;
//
//    private BigDecimal creditLimit;
//
//    private String paymentTerms;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = ("promotion_id"), referencedColumnName = ("id"))
    private Promotion promotion;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = ("manufacturer_id"), nullable = false)
    private Manufacturer manufacturer;

    @Builder.Default
    @OneToMany(mappedBy = "dealer")
    private Set<Inventory> stocks = new HashSet<>();

    @OneToMany(mappedBy = "dealer")
    private List<Staff> staffs;

}
