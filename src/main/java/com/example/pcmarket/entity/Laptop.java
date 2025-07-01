package com.example.pcmarket.entity.helper;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

@EqualsAndHashCode(callSuper = true)
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "laptop")
public class Laptop extends AbcEntity{

    @Column(name = "brand")
    private String brand;

    @Column(name = "screen_diagonal")
    private Double screenDiagonal;

}
