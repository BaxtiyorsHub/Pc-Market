package com.example.pcmarket.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "printer")
public class Printer {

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

    @Column(name = "print_color")
    private String printColor;

    @Column(name = "double_sided_printing")
    private Boolean doubleSidedPrinting;

    @Column(name = "device_functions")
    private String deviceFunctions;

    @Column(name = "maximum_format")
    private String maximumFormat;

    @Column(name = "black_and_white_print_speed")
    private Double blackAndWhitePrintSpeed;

    @Column(name = "color_print_speed")
    private Double colorPrintSpeed;

    @Column(name = "printing_technology")
    private String printingTechnology;

    @Column(name = "connectivity_options")
    private String connectivityOptions;

}
