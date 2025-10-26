//Acosta Guerrero Gabriel
//Alonso Ramos David
//López García Rey Arturo
//Pérez Velázquez David
//Téllez Soto Jhoan Isaac

package pck_dispositivos;

import java.io.Serializable;

public class Laptop extends Dispositivo implements Serializable{
    private static final long serialVersionUID = 1L;
    private int memoriaRam;
    private String procesador;
    private String tarjetaGrafica;
    
    public Laptop(){
        this(null,null,null,null,0.0f,0.0f,0,null,null);
    }
    
    public Laptop(Laptop l){
        super(l.idDispositivo, l.marca, l.modelo, l.sistemaOperativo, l.peso, l.precio);
        this.memoriaRam = l.memoriaRam;
        this.procesador = l.procesador;
        this.tarjetaGrafica = l.tarjetaGrafica;
    }
    
    public Laptop(int memoriaRam, String procesador, String tarjetaGrafica) {
        this.memoriaRam = memoriaRam;
        this.procesador = procesador;
        this.tarjetaGrafica = tarjetaGrafica;
    }

    public Laptop( String idDispositivo, String marca, String modelo, String sistemaOperativo, float peso, float precio,int memoriaRam, String procesador, String tarjetaGrafica) {
        super(idDispositivo, marca, modelo, sistemaOperativo, peso, precio);
        this.memoriaRam = memoriaRam;
        this.procesador = procesador;
        this.tarjetaGrafica = tarjetaGrafica;
    }

    public void setMemoriaRam(int memoriaRam) {
        this.memoriaRam = memoriaRam;
    }

    public void setProcesador(String procesador) {
        this.procesador = procesador;
    }

    public void setTarjetaGrafica(String tarjetaGrafica) {
        this.tarjetaGrafica = tarjetaGrafica;
    }

    public int getMemoriaRam() {
        return memoriaRam;
    }

    public String getProcesador() {
        return procesador;
    }

    public String getTarjetaGrafica() {
        return tarjetaGrafica;
    }
    @Override
    public String getDatos(){
        return "   DETALLE DE UNA LAPTOP    \n" +
                super.getDatos()+
                "\nMemoria Ram: "+ getMemoriaRam()+ " GB" +
                "\nProcesador: "+ getProcesador()+
                "\nTarjeta Grafica: "+ getTarjetaGrafica();
    }
}