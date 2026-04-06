package com.VillaBooking.early.infrastructure.adapter.output.persistence.postgres.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

@Entity
@Table(name = "Users")
@Data
@AllArgsConstructor @NoArgsConstructor
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    @Column(nullable = false, length = 30)
    String name;
    @Column(nullable = false, unique = true, length = 60)
    String email;
    @Column(nullable = false, length = 200)
    String password;
    @Column(nullable = false, updatable = false, name = "create_date")
    @DateTimeFormat(pattern = "dd/MM/yyyy HH:mm:ss")
    LocalDateTime createDate;


}
