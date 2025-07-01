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
@Table(name = "monitors")
public class Monitors {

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

    @Column(name = "screen_refresh_rate")
    private Integer screenRefreshRate;

    @Column(name = "curved_screen")
    private Boolean curvedScreen;

    @Column(name = "screen_diagonal")
    private Double screenDiagonal;

    @Column(name = "screen_resolution")
    private String screenResolution;

    @Column(name = "display_matrix")
    private String displayMatrix;

    @Column(name = "video_connectors")
    private String videoConnectors;

    @Column(name = "response_time")
    private Double responseTime;

    @Column(name = "built-in-speakers")
    private Boolean builtInSpeakers;

}
