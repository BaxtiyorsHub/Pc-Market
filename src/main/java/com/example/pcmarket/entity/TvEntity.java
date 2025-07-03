package com.example.pcmarket.entity;

import com.example.pcmarket.entity.helper.AbcEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Table(name = "tv")
@Entity
@Setter
@Getter
public class TvEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    String tvId;

    @Column(name = "name")
    private String name;

}
