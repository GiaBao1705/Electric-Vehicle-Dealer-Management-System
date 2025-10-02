package org.evm.domain.entity;

import jakarta.persistence.*;
import lombok.*;
import org.evm.domain.constant.TestAppointmentStatus;
import org.evm.lib.base.entity.BaseUUIDEntity;

import java.time.LocalDateTime;

@Entity
@Table(name = ("test_appointments"))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TestAppointment extends BaseUUIDEntity {

    @ManyToOne
    @JoinColumn(name = ("customer_id"))
    private Customer customer;

    @ManyToOne
    @JoinColumn(name = ("vehicle_id"))
    private Vehicle vehicle;

    private LocalDateTime appointmentDate;

    @Enumerated(EnumType.STRING)
    private TestAppointmentStatus status;

}
