package com.dongaston.bean;

import com.dongaston.dao.PedidoDAO;
import com.dongaston.model.Pedido;
import com.dongaston.service.ApiConsultaService;

import javax.annotation.PostConstruct;
import javax.enterprise.context.SessionScoped;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import javax.inject.Named;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Named("pedidoBean")
@SessionScoped
public class PedidoBean implements Serializable {

    private static final long serialVersionUID = 1L;

    private Pedido pedido = new Pedido();
    private List<Pedido> listaPedidos = new ArrayList<>();
    private PedidoDAO pedidoDAO = new PedidoDAO();
    private ApiConsultaService apiConsultaService = new ApiConsultaService();

    @PostConstruct
    public void init() {
        cargarPedidos();
    }

    public void cargarPedidos() {
        try {
            this.listaPedidos = pedidoDAO.listar();
        } catch (Exception e) {
            System.out.println("Error al cargar la lista de pedidos desde MySQL: " + e.getMessage());
            this.listaPedidos = new ArrayList<>();
        }
    }

    public void consultarApiCliente() {
        FacesContext context = FacesContext.getCurrentInstance();
        Map<String, String> params = context.getExternalContext().getRequestParameterMap();
        String docIngresado = params.get("formPedido:txtDocumento");
        if (docIngresado == null || docIngresado.trim().isEmpty()) {
            docIngresado = params.get("doc");
        }
        if (docIngresado == null || docIngresado.trim().isEmpty()) {
            docIngresado = pedido.getDocumentoCliente();
        }

        if (docIngresado == null || docIngresado.trim().isEmpty()) {
            context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_WARN,
                    "Ingrese un RUC o DNI antes de consultar la API.", null));
            return;
        }

        pedido.setDocumentoCliente(docIngresado.trim());

        try {
            String nombreEncontrado = apiConsultaService.consultarCliente(pedido.getDocumentoCliente());
            if (nombreEncontrado != null && !nombreEncontrado.trim().isEmpty()) {
                pedido.setNombreCliente(nombreEncontrado.trim());
                context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO,
                        "Datos del cliente encontrados.", null));
            } else {
                context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_WARN,
                        "No se encontraron datos para el documento ingresado.", null));
            }
        } catch (Exception e) {
            context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR,
                    "Error al consultar la API: " + e.getMessage(), null));
        }
    }

    public String guardar() {
        try {
            if (pedido.getId() == 0) {
                pedidoDAO.guardar(pedido);
            } else {
                pedidoDAO.actualizar(pedido);
            }
            limpiar();
            cargarPedidos();
        } catch (Exception e) {
            System.out.println("Error al guardar el pedido: " + e.getMessage());
        }
        return "index?faces-redirect=true";
    }

    public String guardarOActualizar() {
        return guardar();
    }

    public void editar(Pedido p) {
        this.pedido = p;
    }

    public void prepararEdicion(Pedido p) {
        editar(p);
    }

    public String eliminar(int id) {
        try {
            pedidoDAO.eliminar(id);
            cargarPedidos();
        } catch (Exception e) {
            System.out.println("Error al eliminar el pedido: " + e.getMessage());
        }
        return "index?faces-redirect=true";
    }

    public void limpiar() {
        this.pedido = new Pedido();
    }

    public double getTotalSubtotal() {
        return listaPedidos.stream().mapToDouble(Pedido::getSubtotal).sum();
    }

    public double getTotalDescuento() {
        return listaPedidos.stream().mapToDouble(Pedido::getDescuento).sum();
    }

    public double getTotalIgv() {
        return listaPedidos.stream().mapToDouble(Pedido::getIgv).sum();
    }

    public double getTotalGeneral() {
        return listaPedidos.stream().mapToDouble(Pedido::getTotal).sum();
    }

    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    public Pedido getPedidoActual() {
        return this.pedido;
    }

    public void setPedidoActual(Pedido pedidoActual) {
        this.pedido = pedidoActual;
    }

    public List<Pedido> getListaPedidos() {
        return listaPedidos;
    }

    public void setListaPedidos(List<Pedido> listaPedidos) {
        this.listaPedidos = listaPedidos;
    }
}