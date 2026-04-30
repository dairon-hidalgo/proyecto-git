package pe.unas.demoapi.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

@Data
@AllArgsConstructor
@Schema(description = "Representa un producto del catálogo")
public class Producto {

    @Schema(description = "ID único del producto", example = "1")
    private Long id;

    @Schema(description = "Nombre del producto", example = "Laptop")
    private String nombre;

    @Schema(description = "Precio del producto", example = "2500.00")
    private Double precio;
}