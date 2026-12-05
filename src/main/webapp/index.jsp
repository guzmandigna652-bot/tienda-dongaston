<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Tienda Don Gastón - Catálogo de Productos</title>
    <!-- Bootstrap 5 CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body { background-color: #f8f9fa; font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; }
        .top-bar { background-color: #1a1a1a; font-size: 0.85rem; }
        .product-card { background: #ffffff; border: 1px solid #e0e0e0; transition: all 0.3s ease; height: 100%; border-radius: 8px; }
        .product-card:hover { box-shadow: 0 6px 20px rgba(0,0,0,0.08); transform: translateY(-3px); }
        .product-img-container { height: 150px; background-color: #ffffff; display: flex; align-items: center; justify-content: center; overflow: hidden; border-radius: 6px; padding: 10px; }
        .product-img-container img { max-height: 100%; max-width: 100%; object-fit: contain; }
        .promo-box { background-color: #c4ab7a; color: #fff; padding: 20px; text-align: center; border-radius: 8px; }
        .schedule-box { background-color: #ffffff; border: 1px solid #e0e0e0; padding: 20px; border-radius: 8px; margin-bottom: 20px; }
        .btn-custom { background-color: #b59966; color: white; border: none; }
        .btn-custom:hover { background-color: #9d8152; color: white; }
        .category-link { cursor: pointer; transition: color 0.2s; }
        .category-link:hover, .category-link.active { color: #b59966 !important; font-weight: bold; }
    </style>
</head>
<body>

    <!-- Barra Superior -->
    <div class="top-bar text-white py-1 px-4 text-end">
        <div class="container">
            <span class="text-muted text-uppercase" style="font-size: 0.75rem; letter-spacing: 1px;">SOPORTE Y PEDIDOS &bull; BODEGA DON GASTÓN</span>
        </div>
    </div>

    <!-- Cabecera Principal / Navegación -->
    <header class="bg-white border-bottom py-3 mb-4 sticky-top shadow-sm">
        <div class="container d-flex justify-content-between align-items-center">
            <div class="d-flex align-items-center">
                <div class="bg-dark text-white rounded-circle d-flex align-items-center justify-content-center me-2 shadow-sm" style="width: 42px; height: 42px; font-weight: bold; font-size: 1.2rem;">G</div>
                <span class="fs-4 text-dark fw-bold" style="letter-spacing: -0.5px;">Don Gastón</span>
            </div>
            <nav class="nav gap-4 text-uppercase fw-semibold align-items-center" style="font-size: 0.9rem;">
                <a class="text-dark text-decoration-none" href="index.jsp">Inicio</a>
                <a class="text-warning text-decoration-none" href="#catalogo">Tienda</a>
                <!-- Botón del Carrito con modal -->
                <button class="btn btn-dark position-relative py-1 px-3" data-bs-toggle="modal" data-bs-target="#cartModal">
                    🛒 Carrito <span class="position-absolute top-0 start-100 translate-middle badge rounded-pill bg-danger" id="cart-counter">0</span>
                </button>
            </nav>
        </div>
    </header>

    <!-- Contenido Principal -->
    <div class="container mb-5" id="catalogo">
        <div class="row">

            <!-- BARRA LATERAL (HORARIO, FILTROS Y CATEGORÍAS) -->
            <div class="col-lg-3">

                <!-- HORARIO DE ATENCIÓN -->
                <div class="schedule-box shadow-sm">
                    <h6 class="text-uppercase fw-bold mb-2 text-dark border-bottom pb-2">🕒 Horario de Atención</h6>
                    <p class="small mb-1 text-muted"><strong>Lunes a Sábado:</strong><br>07:00 a.m. - 10:00 p.m.</p>
                    <p class="small mb-0 text-muted"><strong>Domingos y Feriados:</strong><br>08:00 a.m. - 08:00 p.m.</p>
                </div>

                <div class="bg-white p-4 border rounded shadow-sm mb-4">
                    <h6 class="text-uppercase fw-bold mb-3 border-bottom pb-2">Filtrar por Precio</h6>
                    <div class="range-slider mb-3">
                        <input type="range" class="form-range" id="priceRange" min="0" max="15" step="0.5" value="15" oninput="filterByPrice(this.value)">
                        <div class="d-flex justify-content-between text-muted small">
                            <span>S/ 0.00</span>
                            <span id="priceLabel">Máx: S/ 15.00</span>
                        </div>
                    </div>
                </div>

                <div class="bg-white p-4 border rounded shadow-sm mb-4">
                    <h6 class="text-uppercase fw-bold mb-3 border-bottom pb-2">Categorías</h6>
                    <ul class="list-unstyled mb-0" style="font-size: 0.9rem;">
                        <li class="py-2 border-bottom d-flex justify-content-between text-muted category-link active" onclick="filterCategory('todos', this)"><span>Todos los productos</span> <span>(5)</span></li>
                        <li class="py-2 border-bottom d-flex justify-content-between text-muted category-link" onclick="filterCategory('viveres', this)"><span>Víveres y Arroz</span> <span>(1)</span></li>
                        <li class="py-2 border-bottom d-flex justify-content-between text-muted category-link" onclick="filterCategory('aceites', this)"><span>Aceites y Condimentos</span> <span>(1)</span></li>
                        <li class="py-2 border-bottom d-flex justify-content-between text-muted category-link" onclick="filterCategory('lacteos', this)"><span>Lácteos</span> <span>(1)</span></li>
                        <li class="py-2 border-bottom d-flex justify-content-between text-muted category-link" onclick="filterCategory('azucares', this)"><span>Azúcar y Dulces</span> <span>(1)</span></li>
                        <li class="py-2 border-bottom d-flex justify-content-between text-muted category-link" onclick="filterCategory('fideos', this)"><span>Fideos y Pastas</span> <span>(1)</span></li>
                    </ul>
                </div>

                <div class="promo-box shadow-sm">
                    <h5 class="fw-bold text-uppercase mb-2">Envío Gratis</h5>
                    <p class="small mb-0">Obtén <strong>10% de descuento</strong> y envío gratis en compras mayores a <strong>S/ 50.00</strong></p>
                </div>
            </div>

            <!-- CATÁLOGO Y FORMULARIO DE PEDIDOS -->
            <div class="col-lg-9">
                <div class="d-flex justify-content-between align-items-center mb-4 border-bottom pb-2">
                    <h2 class="h3 fw-light m-0">Catálogo de Abarrotes</h2>
                    <span class="text-muted small">Selecciona las unidades de tu preferencia</span>
                </div>

                <!-- Formulario hacia el Servlet -->
                <form action="ProcesarPedido" method="POST" id="pedidoForm">

                    <div class="card p-3 mb-4 shadow-sm border-0 bg-white">
                        <label for="cliente" class="form-label fw-bold text-uppercase small text-secondary">Nombre del Cliente:</label>
                        <input type="text" class="form-control" id="cliente" name="cliente" required placeholder="Ingrese su nombre completo">
                    </div>

                    <!-- Grilla de Productos con Fotografías Reales Verificadas -->
                    <div class="row row-cols-1 row-cols-md-3 g-4 mb-4">

                        <!-- 1. Arroz -->
                        <div class="col product-item" data-category="viveres" data-price="4.50" data-name="Arroz Superior (Kg)" data-price-val="4.50">
                            <div class="card product-card p-3 text-center">
                                <div class="product-img-container mb-2">
                                    <img src="https://images.unsplash.com/photo-1586201375761-83865001e31c?auto=format&fit=crop&w=500&q=80" alt="Arroz Superior">
                                </div>
                                <h6 class="fw-bold mb-1">Arroz Superior (Kg)</h6>
                                <p class="text-muted small mb-2">S/ 4.50 c/u</p>
                                <div class="mt-auto">
                                    <label class="form-label small text-muted mb-1">Cantidad:</label>
                                    <input type="number" class="form-control form-control-sm text-center fw-bold qty-input" name="cant_arroz" value="0" min="0" oninput="updateCart()">
                                </div>
                            </div>
                        </div>

                        <!-- 2. Aceite -->
                        <div class="col product-item" data-category="aceites" data-price="8.50" data-name="Aceite Vegetal (Litro)" data-price-val="8.50">
                            <div class="card product-card p-3 text-center">
                                <div class="product-img-container mb-2">
                                    <img src="https://images.unsplash.com/photo-1474979266404-7eaacbcd87c5?auto=format&fit=crop&w=500&q=80" alt="Aceite Vegetal">
                                </div>
                                <h6 class="fw-bold mb-1">Aceite Vegetal (Litro)</h6>
                                <p class="text-muted small mb-2">S/ 8.50 c/u</p>
                                <div class="mt-auto">
                                    <label class="form-label small text-muted mb-1">Cantidad:</label>
                                    <input type="number" class="form-control form-control-sm text-center fw-bold qty-input" name="cant_aceite" value="0" min="0" oninput="updateCart()">
                                </div>
                            </div>
                        </div>

                        <!-- 3. Leche -->
                        <div class="col product-item" data-category="lacteos" data-price="3.80" data-name="Leche Evaporada (Lata)" data-price-val="3.80">
                            <div class="card product-card p-3 text-center">
                                <div class="product-img-container mb-2">
                                    <img src="https://images.unsplash.com/photo-1550583724-b2692b85b150?auto=format&fit=crop&w=500&q=80" alt="Leche Evaporada">
                                </div>
                                <h6 class="fw-bold mb-1">Leche Evaporada (Lata)</h6>
                                <p class="text-muted small mb-2">S/ 3.80 c/u</p>
                                <div class="mt-auto">
                                    <label class="form-label small text-muted mb-1">Cantidad:</label>
                                    <input type="number" class="form-control form-control-sm text-center fw-bold qty-input" name="cant_leche" value="0" min="0" oninput="updateCart()">
                                </div>
                            </div>
                        </div>

                        <!-- 4. Azúcar (Enlace real y estable de azúcar rubia) -->
                        <div class="col product-item" data-category="azucares" data-price="3.80" data-name="Azúcar Rubia (Kg)" data-price-val="3.80">
                            <div class="card product-card p-3 text-center">
                                <div class="product-img-container mb-2">
                                    <img src="https://upload.wikimedia.org/wikipedia/commons/thumb/d/d4/Brown_sugar_close-up.jpg/500px-Brown_sugar_close-up.jpg" alt="Azúcar Rubia">
                                </div>
                                <h6 class="fw-bold mb-1">Azúcar Rubia (Kg)</h6>
                                <p class="text-muted small mb-2">S/ 3.80 c/u</p>
                                <div class="mt-auto">
                                    <label class="form-label small text-muted mb-1">Cantidad:</label>
                                    <input type="number" class="form-control form-control-sm text-center fw-bold qty-input" name="cant_azucar" value="0" min="0" oninput="updateCart()">
                                </div>
                            </div>
                        </div>

                        <!-- 5. Fideos -->
                        <div class="col product-item" data-category="fideos" data-price="2.80" data-name="Fideos Tallarín (Paquete)" data-price-val="2.80">
                            <div class="card product-card p-3 text-center">
                                <div class="product-img-container mb-2">
                                    <img src="https://images.unsplash.com/photo-1551183053-bf91a1d81141?auto=format&fit=crop&w=500&q=80" alt="Fideos Tallarín">
                                </div>
                                <h6 class="fw-bold mb-1">Fideos Tallarín (Paquete)</h6>
                                <p class="text-muted small mb-2">S/ 2.80 c/u</p>
                                <div class="mt-auto">
                                    <label class="form-label small text-muted mb-1">Cantidad:</label>
                                    <input type="number" class="form-control form-control-sm text-center fw-bold qty-input" name="cant_fideos" value="0" min="0" oninput="updateCart()">
                                </div>
                            </div>
                        </div>

                    </div>

                    <!-- Botón de Enviar Pedido -->
                    <div class="d-grid mt-4">
                        <button type="submit" class="btn btn-custom btn-lg py-3 text-uppercase fw-bold shadow-sm">Procesar Pedido y Ver Resumen Final 🛒</button>
                    </div>

                </form>

            </div>
        </div>
    </div>

    <!-- MODAL DEL CARRITO DE COMPRAS INTERACTIVO -->
    <div class="modal fade" id="cartModal" tabindex="-1" aria-labelledby="cartModalLabel" aria-hidden="true">
        <div class="modal-dialog modal-dialog-centered">
            <div class="modal-content">
                <div class="modal-header bg-dark text-white">
                    <h5 class="modal-title" id="cartModalLabel">🛍️ Tu Carrito de Compras</h5>
                    <button type="button" class="btn-close btn-close-white" data-bs-dismiss="modal" aria-label="Close"></button>
                </div>
                <div class="modal-body">
                    <ul class="list-group mb-3" id="cart-items-list">
                        <li class="list-group-item text-center text-muted">El carrito está vacío</li>
                    </ul>
                    <div class="d-flex justify-content-between fw-bold fs-5 px-2">
                        <span>Subtotal Estimado:</span>
                        <span id="cart-modal-subtotal">S/ 0.00</span>
                    </div>
                </div>
                <div class="modal-footer">
                    <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Seguir Comprando</button>
                    <button type="button" class="btn btn-success" data-bs-dismiss="modal" onclick="document.getElementById('pedidoForm').submit();">Continuar con el Pago</button>
                </div>
            </div>
        </div>
    </div>

    <!-- Scripts JavaScript de Interactividad -->
    <script>
        function updateCart() {
            const productElements = document.querySelectorAll('.product-item');
            let totalItems = 0;
            let estimatedSubtotal = 0;
            let cartListHtml = '';

            productElements.forEach(item => {
                const input = item.querySelector('.qty-input');
                const qty = parseInt(input.value);
                const name = item.getAttribute('data-name');
                const price = parseFloat(item.getAttribute('data-price-val'));

                if (!isNaN(qty) && qty > 0) {
                    totalItems += qty;
                    let itemSubtotal = qty * price;
                    estimatedSubtotal += itemSubtotal;

                    cartListHtml += `
                        <li class="list-group-item d-flex justify-content-between align-items-center">
                            <div>
                                <h6 class="my-0">\${name}</h6>
                                <small class="text-muted">Cantidad: \${qty} x S/ \${price.toFixed(2)}</small>
                            </div>
                            <span class="text-success fw-bold">S/ \${itemSubtotal.toFixed(2)}</span>
                        </li>
                    `;
                }
            });

            document.getElementById('cart-counter').innerText = totalItems;

            if (totalItems === 0) {
                document.getElementById('cart-items-list').innerHTML = '<li class="list-group-item text-center text-muted">El carrito está vacío</li>';
            } else {
                document.getElementById('cart-items-list').innerHTML = cartListHtml;
            }

            document.getElementById('cart-modal-subtotal').innerText = 'S/ ' + estimatedSubtotal.toFixed(2);
        }

        function filterCategory(category, element) {
            document.querySelectorAll('.category-link').forEach(el => el.classList.remove('active', 'text-dark', 'fw-bold'));
            element.classList.add('active', 'text-dark', 'fw-bold');

            document.querySelectorAll('.product-item').forEach(item => {
                if (category === 'todos' || item.getAttribute('data-category') === category) {
                    item.style.display = 'block';
                } else {
                    item.style.display = 'none';
                }
            });
        }

        function filterByPrice(maxPrice) {
            document.getElementById('priceLabel').innerText = 'Máx: S/ ' + parseFloat(maxPrice).toFixed(2);
            document.querySelectorAll('.product-item').forEach(item => {
                let price = parseFloat(item.getAttribute('data-price'));
                if (price <= parseFloat(maxPrice)) {
                    item.style.display = 'block';
                } else {
                    item.style.display = 'none';
                }
            });
        }
    </script>

    <!-- Bootstrap JS Bundle -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>