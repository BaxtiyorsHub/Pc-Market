package com.example.pcmarket.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "monoblocks")
public class Monoblocks {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "name")
    private String name;

    @Column(name = "price")
    private Double price;

    @Column(name = "brand")
    private String brand;

    @Column(name = "ram")
    private String ram;

    @Column(name = "processor")
    private String processor;

    @Column(name = "screen_diagonal")
    private Double screenDiagonal;

    @Column(name = "ssd")
    private Integer ssd;

    @Column(name = "hard_disk")
    private Integer hardDisk;

}
