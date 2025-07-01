package com.example.pcmarket.payload;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ComputerDto {

    private Long id;

    private String name;

    private Double price;

    private String brand;

    private String ram;

    private String cpu;

    private String ssd;

    private String videoMup;

    private String hardDisk;

    private String motherboard;

}
