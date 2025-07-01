package com.example.pcmarket.payload;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MonitorsDto {

    private Long id;

    private String name;

    private Double price;

    private String brand;

    private Integer screenRefreshRate;

    private Boolean curvedScreen;

    private Double screenDiagonal;

    private String screenResolution;

    private String displayMatrix;

    private String videoConnectors;

    private Double responseTime;

    private Boolean builtInSpeakers;

}
