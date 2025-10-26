//Acosta Guerrero Gabriel
//Alonso Ramos David
//López García Rey Arturo
//Pérez Velázquez David
//Téllez Soto Jhoan Isaac

package pck_dispositivos;

import pck_fecha.Fecha;
import java.io.Serializable;

public class Venta implements Serializable{
    private static final long serialVersionUID = 1L;
    private int idVenta;
    private String idDispositivo;
    private int idCliente;
    private Fecha fechaPedido;
    private Fecha fechaEntrega;
    
    public Venta() {
        this.idVenta = 0;
        this.idDispositivo = null;
        this.idCliente = 0;
        this.fechaPedido = new Fecha();
        this.fechaEntrega = new Fecha();
    }
    
    public Venta(Venta v){
        this.idVenta = v.idVenta;
        this.idDispositivo = v.idDispositivo;
        this.idCliente = v.idCliente;
        this.fechaPedido = v.fechaPedido;
        this.fechaEntrega = v.fechaEntrega;
    }
    
    public Venta(int idVenta, String idDispositivo, int idCliente, Fecha fechaPedido, Fecha fechaEntrega) {
        this.idVenta = idVenta;
        this.idDispositivo = idDispositivo;
        this.idCliente = idCliente;
        this.fechaPedido = fechaPedido;
        this.fechaEntrega = fechaEntrega;
    }
    
    public Venta(int idVenta, String idDispositivo, int idCliente, 
                 int diaPedido, int mesPedido, int anioPedido,
                 int diaEntrega, int mesEntrega, int anioEntrega) {
        this.idVenta = idVenta;
        this.idDispositivo = idDispositivo;
        this.idCliente = idCliente;
        this.fechaPedido = new Fecha(diaPedido, mesPedido, anioPedido);
        this.fechaEntrega = new Fecha(diaEntrega, mesEntrega, anioEntrega);
    }
    
   
    public void setIdVenta(int idVenta) {
        this.idVenta = idVenta;
    }
    
    public void setIdArticulo(String idDispositivo) {
        this.idDispositivo = idDispositivo;
    }
    
    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }
    
    public boolean setFechaPedido(int d, int m, int a){
        this.fechaPedido.setFecha(d, m, a);
        return fechaPedido.fechaCorrecta();
    }
    
    public void setFechaPedido(Fecha fechaPedido) {
        this.fechaPedido = fechaPedido;
    }
    
    public boolean setFechaEntrega(int d, int m, int a){
        this.fechaEntrega.setFecha(d, m, a);
        return fechaEntrega.fechaCorrecta();
    }
    
    public void setFechaEntrega(Fecha fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }
    
    public int getIdVenta() {
        return idVenta;
    }
    
    public String getIdArticulo() {
        return idDispositivo;
    }
    
    public int getIdCliente() {
        return idCliente;
    }

    public String getFechaPedido() {
        return fechaPedido.getFecha();
    }

    public String getFechaEntrega() {
        return fechaEntrega.getFecha();
    }
    
    public String getDatos() {
        return "---- VENTA ----\n" +
                "ID Venta: " + idVenta + 
               "\nID Artículo: " + idDispositivo + 
               "\nID Cliente: " + idCliente + 
               "\nFecha Pedido: " + getFechaPedido() + 
               "\nFecha Entrega: " + getFechaEntrega();
    }
}
