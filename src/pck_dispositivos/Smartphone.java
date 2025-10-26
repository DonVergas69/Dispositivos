//Acosta Guerrero Gabriel
//Alonso Ramos David
//López García Rey Arturo
//Pérez Velázquez David
//Téllez Soto Jhoan Isaac

package pck_dispositivos;

import java.io.Serializable;

public class Smartphone extends Dispositivo implements Serializable{
    private static final long serialVersionUID = 1L;
    private int memoriaRam;
    private int almacenamiento;
    private float tamanioPantalla;

    public Smartphone() {
        this(null,null,null,null,0.0f,0.0f,0,0,0.0f);
    }
    
    public Smartphone(Smartphone s){
        super(s.idDispositivo, s.marca, s.modelo, s.sistemaOperativo, s.peso, s.precio);
        this.memoriaRam = s.memoriaRam;
        this.almacenamiento = s.almacenamiento;
        this.tamanioPantalla = s.tamanioPantalla;
    }

    public Smartphone(int memoriaRam, int almacenamiento, float tamanioPantalla) {
        this.memoriaRam = memoriaRam;
        this.almacenamiento = almacenamiento;
        this.tamanioPantalla = tamanioPantalla;
    }

    public Smartphone(String idDispositivo, String marca, String modelo, String sistemaOperativo, float peso, float precio,int memoriaRam, int almacenamiento, float tamanioPantalla) {
        super(idDispositivo, marca, modelo, sistemaOperativo, peso, precio);
        this.memoriaRam = memoriaRam;
        this.almacenamiento = almacenamiento;
        this.tamanioPantalla = tamanioPantalla;
    }

    public void setMemoriaRam(int memoriaRam) {
        this.memoriaRam = memoriaRam;
    }

    public void setAlmacenamiento(int almacenamiento) {
        this.almacenamiento = almacenamiento;
    }

    public void setTamanioPantalla(float tamanioPantalla) {
        this.tamanioPantalla = tamanioPantalla;
    }

    public int getMemoriaRam() {
        return memoriaRam;
    }

    public int getAlmacenamiento() {
        return almacenamiento;
    }

    public float getTamanioPantalla() {
        return tamanioPantalla;
    }
    @Override
    public String getDatos(){
        return "   DETALLE DE UN SMARTPHONE   \n" +
                super.getDatos()+
                "\nMemoria Ram: " + getMemoriaRam()+ " GB" +
                "\nAlamacenamiento: "+ getAlmacenamiento()+ " GB" +
                "\nTamaño de pantalla: "+ getTamanioPantalla() + " pulgadas";
    }
}
