package com.dongaston.controller;

import com.dongaston.model.PedidoDTO;
import com.dongaston.service.PedidoFacade;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/ProcesarPedido")
public class PedidoServlet extends HttpServlet {

    private final PedidoFacade pedidoFacade = new PedidoFacade();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        // 1. Recolectar parámetros de la vista
        PedidoDTO pedido = new PedidoDTO();
        pedido.setCliente(request.getParameter("cliente"));
        pedido.setCantArroz(parseQty(request.getParameter("cant_arroz")));
        pedido.setCantAceite(parseQty(request.getParameter("cant_aceite")));
        pedido.setCantLeche(parseQty(request.getParameter("cant_leche")));
        pedido.setCantAzucar(parseQty(request.getParameter("cant_azucar")));
        pedido.setCantFideos(parseQty(request.getParameter("cant_fideos")));

        // 2. Procesar reglas mediante la fachada (Façade)
        pedidoFacade.procesarCalculos(pedido);

        // 3. Adjuntar el DTO como atributo para la vista
        request.setAttribute("pedido", pedido);

        // 4. Redireccionar hacia el JSP de resumen
        request.getRequestDispatcher("/resumen.jsp").forward(request, response);
    }

    private int parseQty(String val) {
        if (val == null || val.trim().isEmpty()) return 0;
        try {
            return Integer.parseInt(val.trim());
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}