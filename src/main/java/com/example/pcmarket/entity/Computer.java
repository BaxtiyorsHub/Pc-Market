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
@Table(name = "computer")
public class Computer extends AbcEntity {

    @Column(name = "motherboard")
    private String motherboard;

}
