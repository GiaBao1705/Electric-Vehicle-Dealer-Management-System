package org.evm.domain.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.evm.lib.base.entity.BaseUUIDEntity;

import java.time.LocalDateTime;

@Entity
@Table(name = ("test_appointments"))
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TestAppointment extends BaseUUIDEntity {

    //customer id
    // vehicle id
    private LocalDateTime appointmentDate;

    private String status; // scheduled, completed, cancelled


}
