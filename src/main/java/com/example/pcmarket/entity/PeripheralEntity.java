package com.example.pcmarket.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Table(name = "peripheral")
@Entity
@Setter
@Getter
public class PeripheralEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String peripheralId;
}
