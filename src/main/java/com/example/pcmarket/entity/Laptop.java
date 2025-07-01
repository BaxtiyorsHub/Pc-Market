package com.example.pcmarket.entity;

import com.example.pcmarket.entity.helper.AbcEntity;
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
public class Laptop extends AbcEntity {

    @Column(name = "screen_diagonal")
    private Double screenDiagonal;

}
