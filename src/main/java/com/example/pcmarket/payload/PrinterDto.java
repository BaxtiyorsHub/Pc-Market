package com.example.pcmarket.payload;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PrinterDto {

    private Long id;

    private String name;

    private Double price;

    private String brand;

    private String printColor;

    private Boolean doubleSidedPrinting;

    private String deviceFunctions;

    private String maximumFormat;

    private Double blackAndWhitePrintSpeed;

    private Double colorPrintSpeed;

    private String printingTechnology;

    private String connectivityOptions;

}
