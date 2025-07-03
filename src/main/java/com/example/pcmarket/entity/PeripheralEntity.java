package com.example.pcmarket.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Table(name = "peripheral")
@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class PeripheralEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
}
