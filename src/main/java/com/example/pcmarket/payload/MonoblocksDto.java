package com.example.pcmarket.payload;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MonoblocksDto {

    private Long id;

    private String name;

    private Double price;

    private String ram;

    private String brand;

    private String processor;

    private Double screenDiagonal;

    private Integer ssd;

    private Integer hardDisk;

}
