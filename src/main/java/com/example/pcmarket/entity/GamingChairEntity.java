package com.example.pcmarket.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Table(name = "gaming_chair")
@Entity
@Setter
@Getter
public class GamingChairEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String gamingChairId;
}
