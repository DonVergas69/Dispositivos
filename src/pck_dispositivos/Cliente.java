//Acosta Guerrero Gabriel
//Alonso Ramos David
//López García Rey Arturo
//Pérez Velázquez David
//Téllez Soto Jhoan Isaac

package pck_dispositivos;

import pck_fecha.Fecha;
import java.io.Serializable;

public class Cliente implements Serializable{
    private static final long serialVersionUID = 1L;
    private int idCliente;
    private String nombre;
    private String direccion;
    private String identificacion;
    private String telefono;
    private String tipo;
    private Fecha fechaNacimiento;
    private String correoElectronico;

    public Cliente(){
        this(0,null,null,null,null,null,null,null);
    }
    
    public Cliente(Cliente c){
        this.idCliente = c.idCliente;
        this.nombre = c.nombre;
        this.direccion = c.direccion;
        this.identificacion = c.identificacion;
        this.telefono = c.telefono;
        this.tipo = c.tipo;
        this.fechaNacimiento = c.fechaNacimiento;
        this.correoElectronico = c.correoElectronico;
    }
    
    public Cliente(int idCliente, String nombre, String direccion, String identificacion, String telefono, String tipo, Fecha fechaNacimiento, String correoElectronico) {
        this.idCliente = idCliente;
        this.nombre = nombre;
        this.direccion = direccion;
        this.identificacion = identificacion;
        this.telefono = telefono;
        this.tipo = tipo;
        this.fechaNacimiento = fechaNacimiento;
        this.correoElectronico = correoElectronico;
    }

    public Cliente(int idCliente, String nombre, String direccion, String identificacion, String telefono, String tipo, int d, int m, int a, String correoElectronico) {
        this.idCliente = idCliente;
        this.nombre = nombre;
        this.direccion = direccion;
        this.identificacion = identificacion;
        this.telefono = telefono;
        this.tipo = tipo;
        this.fechaNacimiento = new Fecha(d,m,a);
        this.correoElectronico = correoElectronico;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public void setIdentificacion(String identificacion){
        this.identificacion = identificacion;
    }
    
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    
    public boolean setFechaNacimiento(int d, int m, int a){
        this.fechaNacimiento.setFecha(d, m, a);
        return fechaNacimiento.fechaCorrecta();
    }

    public void setFechaNacimiento(Fecha fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDireccion() {
        return direccion;
    }
    
    public String getIdentificador(){
        return identificacion;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getTipo() {
        return tipo;
    }

    public String getFechaNacimiento() {
        return fechaNacimiento.getFecha();
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }
    
    public String getDatos(){
        return "CLIENTE" +
                "\nIdCliente: " + idCliente +
                "\nNombre: " + nombre +
                "\nDirección: " + direccion +
                "\nIdentificación: " + identificacion +
                "\nTeléfono: " + telefono +
                "\nTipo: " + tipo +
                "\nFecha de Nacimiento: " + fechaNacimiento.getFecha() +
                "\nCorreo electrónico: " + correoElectronico;
    }
}
