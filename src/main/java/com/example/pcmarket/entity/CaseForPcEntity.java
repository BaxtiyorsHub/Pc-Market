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
public class CaseForPcEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    @Column(name = "name")
    private String name;
    @Column(name = "price")
    private Double price;
    private String brand;
    private String type;
    private String colorUz;
    private String colorRu;
    private String colorEn;
    private String descriptionUz;
    private String descriptionRu;
    private String descriptionEn;

    /*@JoinColumn(name = "commentary")
    @ManyToOne(fetch = FetchType.LAZY)
    private Commentary commentary;*/
}
