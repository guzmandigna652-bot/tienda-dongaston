package com.dongaston.service;

import com.dongaston.model.PedidoDTO;

public class PedidoFacade {

    private static final double PRECIO_ARROZ = 4.50;
    private static final double PRECIO_ACEITE = 8.50;
    private static final double PRECIO_LECHE = 3.80;
    private static final double PRECIO_AZUCAR = 3.80;
    private static final double PRECIO_FIDEOS = 2.80;

    private static final double LIMITE_DESCUENTO = 50.0;
    private static final double TASA_DESCUENTO = 0.10;
    private static final double TASA_IGV = 0.18;

    public void procesarCalculos(PedidoDTO pedido) {
        double subtotal = (pedido.getCantArroz() * PRECIO_ARROZ) +
                (pedido.getCantAceite() * PRECIO_ACEITE) +
                (pedido.getCantLeche() * PRECIO_LECHE) +
                (pedido.getCantAzucar() * PRECIO_AZUCAR) +
                (pedido.getCantFideos() * PRECIO_FIDEOS);

        double descuento = (subtotal > LIMITE_DESCUENTO) ? (subtotal * TASA_DESCUENTO) : 0.0;
        double subtotalConDescuento = subtotal - descuento;
        double igv = subtotalConDescuento * TASA_IGV;
        double total = subtotalConDescuento + igv;

        pedido.setSubtotal(subtotal);
        pedido.setDescuento(descuento);
        pedido.setIgv(igv);
        pedido.setTotal(total);
    }
}