CREATE DATABASE tienda_don_gaston;

USE tienda_don_gaston;

CREATE TABLE pedidos (
                         id INT AUTO_INCREMENT PRIMARY KEY,
                         cliente VARCHAR(150) NOT NULL,
                         subtotal DECIMAL(10,2) NOT NULL,
                         descuento DECIMAL(10,2) NOT NULL,
                         igv DECIMAL(10,2) NOT NULL,
                         total DECIMAL(10,2) NOT NULL,
                         fecha TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);