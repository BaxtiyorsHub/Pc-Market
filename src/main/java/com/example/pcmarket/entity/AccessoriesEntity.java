package com.example.pcmarket.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Table(name = "accessories")
@Entity
@Setter
@Getter
public class AccessoriesEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String accessoriesId;

}
