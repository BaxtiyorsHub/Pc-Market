package com.example.pcmarket.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Table(name = "conditioner")
@Entity
@Setter
@Getter

public class AirConditionerEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String conditionerId;



}
