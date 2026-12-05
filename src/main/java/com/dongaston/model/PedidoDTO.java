package com.dongaston.model;

public class PedidoDTO {
    private String cliente;
    private int cantArroz;
    private int cantAceite;
    private int cantLeche;
    private int cantAzucar;
    private int cantFideos;

    private double subtotal;
    private double descuento;
    private double igv;
    private double total;

    // Constructores, Getters y Setters
    public PedidoDTO() {}

    public String getCliente() { return cliente; }
    public void setCliente(String cliente) { this.cliente = cliente; }

    public int getCantArroz() { return cantArroz; }
    public void setCantArroz(int cantArroz) { this.cantArroz = cantArroz; }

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