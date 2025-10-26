//Acosta Guerrero Gabriel
//Alonso Ramos David
//López García Rey Arturo
//Pérez Velázquez David
//Téllez Soto Jhoan Isaac

package pck_dispositivos;

import java.io.Serializable;

public class Dispositivo implements Serializable{
    private static final long serialVersionUID = 1L;
    protected String idDispositivo;
    protected String marca;
    protected String modelo; 
    protected String sistemaOperativo;
    protected float peso;
    protected float precio;//

    public Dispositivo() {
        this(null,null,null,null,0.0f,0.0f);
    }

    public Dispositivo(String idDispositivo, String marca,String modelo, String sistemaOperativo, float peso, float precio) {
        this.idDispositivo = idDispositivo;
        this.marca = marca;
        this.modelo=modelo;
        this.sistemaOperativo = sistemaOperativo;
        this.peso = peso;
        this.precio = precio;
    }

    public void setIdDispositivo(String idDispositivo) {
        this.idDispositivo = idDispositivo;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }
    public void setModelo(String modelo){
        this.modelo=modelo;
    }
    public void setSistemaOperativo(String sistemaOperativo) {
        this.sistemaOperativo = sistemaOperativo;
    }

    public void setPeso(float peso) {
        this.peso = peso;
    }

    public void setPrecio(float precio) {
        this.precio = precio;
    }

    public String getIdDispositivo() {
        return idDispositivo;
    }

    public String getMarca() {
        return marca;
    }
    public String getModelo(){
        return modelo;
    }
    public String getSistemaOperativo() {
        return sistemaOperativo;
    }

    public float getPeso() {
        return peso;
    }

    public float getPrecio() {
        return precio;
    }
     public String getDatos(){
         return "IdDispositvo: "+ getIdDispositivo()+
                 "\nMarca: "+ getMarca()+
                 "\nModelo: "+ getModelo()+
                 "\nS.O.: "+ getSistemaOperativo()+
                 "\nPeso: "+ getPeso()+ "g" +
                 "\nPrecio: $"+ getPrecio();
     }

}