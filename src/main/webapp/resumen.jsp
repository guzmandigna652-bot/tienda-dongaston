<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Resumen del Pedido</title>
    <!-- Bootstrap 5 CSS para diseño responsivo -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

    <div class="container mt-5" style="max-width: 650px;">
        <div class="card shadow-sm">
            <div class="card-header bg-dark text-white text-center">
                <h2 class="h4 mb-0">Resumen de la Compra</h2>
            </div>
            <div class="card-body p-4">

                <p class="fs-5 mb-4"><strong>Cliente:</strong> <span class="text-primary"><c:out value="${pedido.cliente}"/></span></p>

                <div class="table-responsive">
                    <table class="table table-bordered table-striped">
                        <thead class="table-secondary">
                            <tr>
                                <th>Producto</th>
                                <th class="text-center">Cantidad</th>
                            </tr>
                        </thead>
                        <tbody>
                            <tr>
                                <td>Arroz</td>
                                <td class="text-center"><c:out value="${pedido.cantArroz}"/></td>
                            </tr>
                            <tr>
                                <td>Aceite</td>
                                <td class="text-center"><c:out value="${pedido.cantAceite}"/></td>
                            </tr>
                            <tr>
                                <td>Leche</td>
                                <td class="text-center"><c:out value="${pedido.cantLeche}"/></td>
                            </tr>
                            <tr>
                                <td>Azúcar</td>
                                <td class="text-center"><c:out value="${pedido.cantAzucar}"/></td>
                            </tr>
                            <tr>
                                <td>Fideos</td>
                                <td class="text-center"><c:out value="${pedido.cantFideos}"/></td>
                            </tr>
                        </tbody>
                    </table>
                </div>

                <div class="bg-white p-3 border rounded mb-4">
                    <p class="mb-2 d-flex justify-content-between"><span>Subtotal:</span> <strong>S/ <fmt:formatNumber value="${pedido.subtotal}" minFractionDigits="2" maxFractionDigits="2"/></strong></p>
                    <p class="mb-2 d-flex justify-content-between text-success"><span>Descuento (10%):</span> <strong>- S/ <fmt:formatNumber value="${pedido.descuento}" minFractionDigits="2" maxFractionDigits="2"/></strong></p>
                    <p class="mb-2 d-flex justify-content-between"><span>IGV (18%):</span> <strong>S/ <fmt:formatNumber value="${pedido.igv}" minFractionDigits="2" maxFractionDigits="2"/></strong></p>
                    <hr>
                    <p class="mb-0 d-flex justify-content-between fs-5 text-dark"><span>Total a Pagar:</span> <strong class="text-primary">S/ <fmt:formatNumber value="${pedido.total}" minFractionDigits="2" maxFractionDigits="2"/></strong></p>
                </div>

                <div class="d-grid">
                    <a href="index.jsp" class="btn btn-primary btn-lg">Realizar otro pedido</a>
                </div>

            </div>
        </div>
    </div>

    <!-- Bootstrap JS Bundle -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>