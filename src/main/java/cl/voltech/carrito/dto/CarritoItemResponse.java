package cl.voltech.carrito.dto;

import java.math.BigDecimal;

public record CarritoItemResponse(
    Integer id,
    Integer productoId,
    String nombre,
    BigDecimal precio,
    String imagenUrl,
    int cantidad,
    BigDecimal subtotal
) {

}
