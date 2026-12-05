package com.dongaston.model;

import java.io.Serializable;

public class Pedido implements Serializable {
    private int id;
    private String documentoCliente;
    private String nombreCliente;

    private int cantAceite;
    private int cantLeche;
    private int cantAzucar;
    private int cantFideos;

    private double precioAceite = 8.50;
    private double precioLeche = 4.20;
    private double precioAzucar = 3.80;
    private double precioFideos = 3.50;

    private double subtotal;
    private double descuento;
    private double igv;
    private double total;

    public Pedido() {
    }

    public Pedido(int id, String documentoCliente, String nombreCliente,
                  int cantAceite, int cantLeche, int cantAzucar, int cantFideos) {
        this.id = id;
        this.documentoCliente = documentoCliente;
        this.nombreCliente = nombreCliente;
        this.cantAceite = cantAceite;
        this.cantLeche = cantLeche;
        this.cantAzucar = cantAzucar;
        this.cantFideos = cantFideos;
        calcularTotales();
    }

    public void calcularTotales() {
        this.subtotal = (cantAceite * precioAceite)
                + (cantLeche * precioLeche)
                + (cantAzucar * precioAzucar)
                + (cantFideos * precioFideos);

        int totalUnidades = cantAceite + cantLeche + cantAzucar + cantFideos;
        this.descuento = (totalUnidades >= 10) ? subtotal * 0.05 : 0.0;

        double baseImponible = subtotal - descuento;
        this.igv = baseImponible * 0.18;
        this.total = baseImponible + igv;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getDocumentoCliente() { return documentoCliente; }
    public void setDocumentoCliente(String documentoCliente) { this.documentoCliente = documentoCliente; }

    public String getNombreCliente() { return nombreCliente; }
    public void setNombreCliente(String nombreCliente) { this.nombreCliente = nombreCliente; }

    public int getCantAceite() { return cantAceite; }
    public void setCantAceite(int cantAceite) { this.cantAceite = cantAceite; }

    public int getCantLeche() { return cantLeche; }
    public void setCantLeche(int cantLeche) { this.cantLeche = cantLeche; }

    public int getCantAzucar() { return cantAzucar; }
    public void setCantAzucar(int cantAzucar) { this.cantAzucar = cantAzucar; }

    public int getCantFideos() { return cantFideos; }
    public void setCantFideos(int cantFideos) { this.cantFideos = cantFideos; }

    public double getSubtotal() { return subtotal; }
    public void setSubtotal(double subtotal) { this.subtotal = subtotal; }

    public double getDescuento() { return descuento; }
    public void setDescuento(double descuento) { this.descuento = descuento; }

    public double getIgv() { return igv; }
    public void setIgv(double igv) { this.igv = igv; }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }
}