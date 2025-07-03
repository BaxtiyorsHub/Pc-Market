package com.example.pcmarket.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Table(name = "conditioner")
@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class AirConditionerEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

}
