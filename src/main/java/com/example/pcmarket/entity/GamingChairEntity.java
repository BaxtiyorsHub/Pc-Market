package com.example.pcmarket.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Table(name = "gaming_chair")
@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class GamingChairEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
}
