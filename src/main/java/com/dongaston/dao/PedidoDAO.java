package com.dongaston.dao;

import com.dongaston.conexion.Conexion;
import com.dongaston.model.Pedido;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PedidoDAO {

    public List<Pedido> listar() throws SQLException {
        List<Pedido> lista = new ArrayList<>();
        String sql = "SELECT id, cliente, documento_cliente, cant_aceite, cant_leche, " +
                "cant_azucar, cant_fideos, subtotal, descuento, igv, total " +
                "FROM pedidos ORDER BY id DESC";

        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (cn == null) {
                throw new SQLException("No se pudo obtener conexión a la base de datos.");
            }

            while (rs.next()) {
                Pedido p = new Pedido();
                p.setId(rs.getInt("id"));
                p.setNombreCliente(rs.getString("cliente"));
                p.setDocumentoCliente(rs.getString("documento_cliente"));
                p.setCantAceite(rs.getInt("cant_aceite"));
                p.setCantLeche(rs.getInt("cant_leche"));
                p.setCantAzucar(rs.getInt("cant_azucar"));
                p.setCantFideos(rs.getInt("cant_fideos"));
                p.setSubtotal(rs.getDouble("subtotal"));
                p.setDescuento(rs.getDouble("descuento"));
                p.setIgv(rs.getDouble("igv"));
                p.setTotal(rs.getDouble("total"));
                lista.add(p);
            }
        }
        return lista;
    }

    public void guardar(Pedido p) throws SQLException {
        p.calcularTotales();
        String sql = "INSERT INTO pedidos (cliente, documento_cliente, cant_aceite, cant_leche, " +
                "cant_azucar, cant_fideos, subtotal, descuento, igv, total) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            if (cn == null) {
                throw new SQLException("No se pudo obtener conexión a la base de datos.");
            }

            ps.setString(1, p.getNombreCliente());
            ps.setString(2, p.getDocumentoCliente());
            ps.setInt(3, p.getCantAceite());
            ps.setInt(4, p.getCantLeche());
            ps.setInt(5, p.getCantAzucar());
            ps.setInt(6, p.getCantFideos());
            ps.setDouble(7, p.getSubtotal());
            ps.setDouble(8, p.getDescuento());
            ps.setDouble(9, p.getIgv());
            ps.setDouble(10, p.getTotal());
            ps.executeUpdate();
        }
    }

    public void actualizar(Pedido p) throws SQLException {
        p.calcularTotales();
        String sql = "UPDATE pedidos SET cliente = ?, documento_cliente = ?, cant_aceite = ?, " +
                "cant_leche = ?, cant_azucar = ?, cant_fideos = ?, subtotal = ?, " +
                "descuento = ?, igv = ?, total = ? WHERE id = ?";

        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            if (cn == null) {
                throw new SQLException("No se pudo obtener conexión a la base de datos.");
            }

            ps.setString(1, p.getNombreCliente());
            ps.setString(2, p.getDocumentoCliente());
            ps.setInt(3, p.getCantAceite());
            ps.setInt(4, p.getCantLeche());
            ps.setInt(5, p.getCantAzucar());
            ps.setInt(6, p.getCantFideos());
            ps.setDouble(7, p.getSubtotal());
            ps.setDouble(8, p.getDescuento());
            ps.setDouble(9, p.getIgv());
            ps.setDouble(10, p.getTotal());
            ps.setInt(11, p.getId());
            ps.executeUpdate();
        }
    }

    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM pedidos WHERE id = ?";

        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            if (cn == null) {
                throw new SQLException("No se pudo obtener conexión a la base de datos.");
            }

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}