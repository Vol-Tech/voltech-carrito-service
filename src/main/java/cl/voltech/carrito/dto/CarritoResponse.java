package cl.voltech.carrito.dto;

import java.math.BigDecimal;
import java.util.List;

public record CarritoResponse(
    Integer usuarioId,
    List<CarritoItemResponse> items,
    BigDecimal total,
    int cantidadTotal
) {

}
