package com.example.pcmarket.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "playstation")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class PlayStationEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
}
