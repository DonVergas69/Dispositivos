//Acosta Guerrero Gabriel
//Alonso Ramos David
//López García Rey Arturo
//Pérez Velázquez David
//Téllez Soto Jhoan Isaac

package pck_dispositivos;

import javax.swing.JOptionPane;
import pck_fecha.Fecha;
import java.util.ArrayList;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;
import java.io.EOFException;
import java.io.FileNotFoundException;

public class TiendaDispositivos {
    public static void main(String[] args){
        
        String idDispositivo, marca, modelo, sisOp, procesador, tarjetaGrafica;
        float peso, precio, tamanioPantalla;
        int idVenta,memoriaRam, almacenamiento, op, d, m, a, dE, mE, aE, id, buscar;
        Fecha fechaNacimiento, fechaPedido, fechaEntrega;
        int idCliente;
        String nombre, direccion, identificacion, telefono, tipo, correoElectronico;
        boolean fechaCorrecta = false, encontrado = false;
        ArrayList<Dispositivo> dispositivos = new ArrayList<>();
        ArrayList<Cliente> clientes = new ArrayList<>();
        ArrayList<Venta> ventas = new ArrayList<>();
        Dispositivo dp = new Dispositivo(); //Para la lectura
        Cliente cl = new Cliente();         //de archivos
        Venta vt = new Venta();
        
        String menu = "------ TIENDA DE DISPOSITIVOS ------" +
                      "\n1) Alta de un smartphone" +
                      "\n2) Alta de una laptop" +
                      "\n3) Alta de un cliente" +
                      "\n4) Alta de una venta" +
                      "\n5) Listar smartphones" +
                      "\n6) Listar laptops" +
                      "\n7) Listar clientes" +
                      "\n8) Listar ventas" +
                      "\n9) Ver detalle de un smartphone" +
                      "\n10) Ver detalle de una laptop" +
                      "\n11) Ver detalle de un cliente" +
                      "\n12) Ver detalle de una venta" +
                      "\n13) Eliminar un smartphone" +
                      "\n14) Eliminar una laptop" +
                      "\n15) Eliminar un cliente" +
                      "\n16) Eliminar una venta" +
                      "\n17) Salir" +
                      "\nSeleccione una opcion: ";
        
        //Proceso de lectura de archivo
        FileInputStream finDisp = null;
        FileInputStream finCliente = null;
        FileInputStream finVenta = null;
        
        try{
            finDisp = new FileInputStream("Dispositivos.txt");
            ObjectInputStream entrada1 = new ObjectInputStream(finDisp);
            while(true){
                dp = (Dispositivo) entrada1.readObject();
                if(dp instanceof Smartphone sm){
                    dispositivos.add(new Smartphone(sm));
                }else if(dp instanceof Laptop lp){
                    dispositivos.add(new Laptop(lp));
                }
            }
        }catch(ClassNotFoundException e){
            JOptionPane.showMessageDialog(null,"No se enconrtró la clase. \n" +
                                        e.getMessage(),"Error de escritura.",2);
        }catch(FileNotFoundException e){
            JOptionPane.showMessageDialog(null,"Error al abrir el archivo para escribir...\n"+ e.getMessage(),"Error de escritura",2);
        }catch(EOFException e){
            //JOptionPane.showMessageDialog(null,"Se terminó de leer el archivo \n" +
            //                                e.getMessage() + ".");
        }catch(IOException e){
            JOptionPane.showMessageDialog(null, "Error de E/S\n" + e.getMessage(),"Error", 2);
            
        }finally{
            try{
                if(finDisp != null){
                    finDisp.close();
                }
            }catch(IOException e){
                JOptionPane.showMessageDialog(null,"Error al cerrar el archivo\n"+e.getMessage(),"Error de escritura", 2 );
            }
        }
        
        //Abrir archivo Clientes.txt
        try{
            finCliente = new FileInputStream("Clientes.txt");
            ObjectInputStream entrada2 = new ObjectInputStream(finCliente);
            
            while(true){
                cl = (Cliente) entrada2.readObject();
                clientes.add(new Cliente(cl));
            }
        }catch(ClassNotFoundException e){
            JOptionPane.showMessageDialog(null,"No se enconrtro la clase \n" +
                                        e.getMessage(),"Error de escritura",2);
        }catch(FileNotFoundException e){
            JOptionPane.showMessageDialog(null,"Error al abrir el archivo para escribir...\n"+ e.getMessage(),"Error de escritura",2);
        }catch(EOFException e){
            //JOptionPane.showMessageDialog(null,"Se terminó de leer el archivo \n" +
            //                                e.getMessage() + ".");
        }catch(IOException e){
            JOptionPane.showMessageDialog(null, "Error de E/S\n" + e.getMessage(),"Error", 2);
            
        }finally{
            try{
                if(finCliente != null){
                    finCliente.close();
                }
            }catch(IOException e){
                JOptionPane.showMessageDialog(null,"Error al cerrar el archivo\n"+e.getMessage(),"Error de escritura", 2 );
            }
        }
        
        //Abrir archivo Ventas.txt
        try{
            finVenta = new FileInputStream("Ventas.txt");
            ObjectInputStream entrada3 = new ObjectInputStream(finVenta);
            
            while(true){
                vt = (Venta) entrada3.readObject();
                ventas.add(new Venta(vt));
            }
        }catch(ClassNotFoundException e){
            JOptionPane.showMessageDialog(null,"No se enconrtro la clase \n" +
                                        e.getMessage(),"Error de escritura",2);
        }catch(FileNotFoundException e){
            JOptionPane.showMessageDialog(null,"Error al abrir el archivo para escribir...\n"+ e.getMessage(),"Error de escritura",2);
        }catch(EOFException e){
            //JOptionPane.showMessageDialog(null,"Se terminó de leer el archivo \n" +
            //                                e.getMessage() + ".");
        }catch(IOException e){
            JOptionPane.showMessageDialog(null, "Error de E/S\n" + e.getMessage(),"Error", 2);
            
        }finally{
            try{
                if(finVenta != null){
                    finVenta.close();
                }
            }catch(IOException e){
                JOptionPane.showMessageDialog(null,"Error al cerrar el archivo\n"+e.getMessage(),"Error de escritura", 2 );
            }
        }
        
        //Comienzo del menu
        
        do{
            idDispositivo=null;
            marca=null;
            modelo=null;
            sisOp=null;
            procesador=null;
            tarjetaGrafica=null;
            peso=0.0f;
            precio=0.0f;
            tamanioPantalla=0.0f;
            memoriaRam=0;
            almacenamiento=0;
            d=0; 
            m=0; 
            a=0; 
            dE=0;
            mE=0;
            aE=0;
            
            boolean cancelar=false;
            do{
                op = 0;               
                try{
                    op = Integer.parseInt(JOptionPane.showInputDialog(null,menu,
                            "Tienda de dispositivos",3));
                }catch(NumberFormatException e){
                    JOptionPane.showMessageDialog(null,"La opción debe ser numérica", "Error de entrada",0);
                }
            }while(op==0);
            
            switch(op){
                case 1:
                    cancelar = false;
                    
                    idDispositivo = null;
                    while (true){
                        idDispositivo = JOptionPane.showInputDialog(null,"Ingrese el ID del smartphone:", "Alta de un Smartphone",3);
                        if (idDispositivo == null){
                            JOptionPane.showMessageDialog(null, "Cancelando.","Cancelando proceso.",1);
                            cancelar =true;
                            break;
                        }
                        idDispositivo=idDispositivo.trim();
                        if (idDispositivo.length()== 0) {
                            JOptionPane.showMessageDialog(null,"El ID no puede estar vacío.","Error de entrada",0);
                        } else{
                            if (!idDispositivo.matches("^[a-zA-Z0-9]+$")) {
                                JOptionPane.showMessageDialog(null,"El ID sólo puede contener letras y números, sin espacios ni caracteres especiales",
                                        "Error de entrada",0);
                            }else{
                                boolean existe = false;
                                for (Dispositivo prueba : dispositivos) {
                                    String idExistente =prueba.getIdDispositivo();
                                    if (idExistente !=null && idExistente.equals(idDispositivo)) {
                                        existe =true;
                                        break;
                                    }
                                }
                                if (existe){
                                    JOptionPane.showMessageDialog(null,"El ID '" +idDispositivo +"' ya existe.","Error de entrada",2);
                                } else {
                                    break;
                                }
                            }
                        }
                    }
                    if (cancelar) {
                        break;
                    }
                    
                    marca = null;
                    while (true){
                        marca = JOptionPane.showInputDialog(null,"Ingrese la marca:","Alta de un Smartphone",3);
                        if (marca == null) {
                            JOptionPane.showMessageDialog(null, "Cancelando...","Cancelando proceso",1);
                            cancelar = true;
                            break;
                        }
                        marca = marca.trim();
                        if (marca.length() ==0) {
                            JOptionPane.showMessageDialog(null,"La marca no puede estar vacía","Error de entrada",0);
                        } else{
                            if (!marca.matches("^[a-zA-Z0-9]+$")){
                                JOptionPane.showMessageDialog(null,"La marca no puede contener caracteres especiales ni espacios.","Error de entrada",0);
                            } else{
                                break;
                            }
                        }
                    }
                    if (cancelar){
                        break;
                    }
                    
                    modelo =null;
                    while (true){
                        modelo =JOptionPane.showInputDialog(null,"Ingrese el modelo del smartphone:","Alta de un Smartphone",3);
                        if (modelo ==null) {
                            JOptionPane.showMessageDialog(null,"Cancelando.","Cancelar proceso",1);
                            cancelar =true;
                            break;
                        }
                        modelo= modelo.trim();
                        if (modelo.length() ==0) {
                            JOptionPane.showMessageDialog(null, "El modelo no puede estar vacío.","Error de entrada",0);
                        } else{
                            if (!modelo.matches("^[a-zA-Z0-9]+$")){
                                JOptionPane.showMessageDialog(null,"La marca no puede contener caracteres especiales ni espacios.","Error de entrada",0);
                            }else{
                            break;
                        }
                    }
                    }
                    if (cancelar){
                        break;
                    }
                    
                    sisOp =null;
                    while (true){
                        sisOp = JOptionPane.showInputDialog(null,"Ingrese el sistema operativo:", "Alta de un Smartphone",3);
                        if (sisOp == null) {
                            JOptionPane.showMessageDialog(null, "Cancelando.","Cancelar proceso",1);
                            cancelar = true;
                            break;
                        }
                        sisOp=sisOp.trim();
                        if (sisOp.length() ==0) {
                            JOptionPane.showMessageDialog(null, "El sistema operativo no puede estar vacío","Error de entrada",0);
                        } else{
                            if (!sisOp.matches("^[a-zA-Z0-9]+$")){
                                JOptionPane.showMessageDialog(null,"La marca no puede contener caracteres especiales ni espacios","Error de entrada",0);
                            }else{
                            break;
                        }
                    }
                    }
                    if (cancelar){
                        break;
                    }
                    
                    while (true){
                        try {
                            peso = Float.parseFloat(JOptionPane.showInputDialog(null,"Ingrese el peso en gramos:","Alta de un Smartphone",3));
                            if (peso <= 0.0f) {
                                JOptionPane.showMessageDialog(null,"El peso debe ser mayor a 0.", "Error", JOptionPane.ERROR_MESSAGE);
                            } else{
                                break;
                            }
                        } catch(NullPointerException e){
                            JOptionPane.showMessageDialog(null, "Operación cancelada","Cancelar proceso",1);
                            cancelar = true;
                            break;
                        } catch(NumberFormatException e){
                            JOptionPane.showMessageDialog(null,"Ingrese un valor numérico válido para el peso.", "Error", JOptionPane.ERROR_MESSAGE);
                        }
                    }
                    if (cancelar){ 
                        break; 
                    }

                    while (true){
                        try{
                            precio = Float.parseFloat(JOptionPane.showInputDialog(null,"Ingrese el precio (ej. 799.99):","Alta de un Smartphone",3));
                            if (precio <= 0.0f) {
                                JOptionPane.showMessageDialog(null, "El precio debe ser mayor a 0.", "Error", JOptionPane.ERROR_MESSAGE);
                            } else {
                                break;
                            }
                        }catch (NullPointerException e){
                            JOptionPane.showMessageDialog(null, "Operación cancelada.");
                            cancelar = true;
                            break;
                        }catch (NumberFormatException e){
                            JOptionPane.showMessageDialog(null, "Ingrese un valor numérico válido para el precio", "Error", JOptionPane.ERROR_MESSAGE);
                        }
                    }
                    if (cancelar) { break;
                    
                    }

                    while (true){
                        try{
                            memoriaRam = Integer.parseInt(JOptionPane.showInputDialog(null,"Ingrese la memoria RAM en GB (ej. 8):","Alta de un Smartphone",3));
                            if (memoriaRam <= 0){
                                JOptionPane.showMessageDialog(null,"La memoria RAM debe ser mayor a 0.","Error",JOptionPane.ERROR_MESSAGE);
                            } else{
                                break;
                            }
                        } catch (NullPointerException e){
                            JOptionPane.showMessageDialog(null, "Operación cancelada.","Cancelar proceso",1);
                            cancelar = true;
                            break;
                        } catch (NumberFormatException e){
                            JOptionPane.showMessageDialog(null, "Ingrese un valor entero válido para la memoria RAM.", "Error", JOptionPane.ERROR_MESSAGE);
                        }
                    }
                    if (cancelar){ 
                        break; 
                    }

                    while (true){
                        try{
                            almacenamiento = Integer.parseInt(JOptionPane.showInputDialog(null,"Ingrese el almacenamiento en GB (ej. 128):","Alta de un Smartphone",3));
                            if (almacenamiento <= 0) {
                                JOptionPane.showMessageDialog(null, "El almacenamiento debe ser mayor a 0.", "Error", JOptionPane.ERROR_MESSAGE);
                            } else {
                                break;
                            }
                        }catch (NullPointerException e) {
                            JOptionPane.showMessageDialog(null, "Operación cancelada.","Cancelar proceso",1);
                            cancelar = true;
                            break;
                        }catch (NumberFormatException e){
                            JOptionPane.showMessageDialog(null, "Ingrese un valor entero válido para el almacenamiento", "Error", JOptionPane.ERROR_MESSAGE);
                        }
                    }
                    if (cancelar){ 
                        break; 
                    }

                    while (true){
                        try{
                            tamanioPantalla =Float.parseFloat(JOptionPane.showInputDialog(null,"Ingrese el tamaño de pantalla en pulgadas (ej. 6.5):","Alta de un Smartphone",3));
                            if (tamanioPantalla <=0.0f) {
                                JOptionPane.showMessageDialog(null,"El tamaño de pantalla debe ser mayor a 0.", "Error", JOptionPane.ERROR_MESSAGE);
                            } else {
                                break;
                            }
                        } catch(NullPointerException e){
                            JOptionPane.showMessageDialog(null,"Operación cancelada.");
                            cancelar =true;
                            break;
                        } catch (NumberFormatException e){
                            JOptionPane.showMessageDialog(null, "Ingrese un valor numérico válido para el tamaño de pantalla.", "Error", JOptionPane.ERROR_MESSAGE);
                        }
                    }
                    if (cancelar){ 
                        break; 
                    }
                    
                    
                    Smartphone smartphone = new Smartphone(idDispositivo, marca, modelo, sisOp, peso, precio, memoriaRam, almacenamiento, tamanioPantalla);
                    dispositivos.add(smartphone);

                    
                    break;
/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////                    
                case 2:
                    cancelar = false;
                    
                    idDispositivo = null;
                    while (true){
                        idDispositivo = JOptionPane.showInputDialog(null,"Ingrese el ID de la laptop:","Alta de una laptop",3);
                        if (idDispositivo == null){
                            JOptionPane.showMessageDialog(null, "Cancelando.");
                            cancelar =true;
                            break;
                        }
                        idDispositivo=idDispositivo.trim();
                        if (idDispositivo.length()== 0) {
                            JOptionPane.showMessageDialog(null,"El ID no puede estar vacío","Error de entrada",0);
                        } else{
                            if (!idDispositivo.matches("^[a-zA-Z0-9]+$")) {
                                JOptionPane.showMessageDialog(null,"El ID sólo puede contener letras y números, sin espacios ni caracteres especiales.","Error de entrada",0);
                            }else{
                                boolean existe = false;
                                for (Dispositivo prueba : dispositivos) {
                                    String idExistente =prueba.getIdDispositivo();
                                    if (idExistente !=null && idExistente.equals(idDispositivo)) {
                                        existe =true;
                                        break;
                                    }
                                }
                                if (existe){
                                    JOptionPane.showMessageDialog(null,"El ID '" +idDispositivo +"' ya existe.","Error de entrada",2);
                                } else {
                                    break;
                                }
                            }
                        }
                    }
                    if (cancelar) {
                        break;
                    }
                    
                    marca = null;
                    while (true){
                        marca = JOptionPane.showInputDialog(null,"Ingrese la marca:","Alta de una laptop",3);
                        if (marca == null) {
                            JOptionPane.showMessageDialog(null, "Cancelando.");
                            cancelar = true;
                            break;
                        }
                        marca = marca.trim();
                        if (marca.length() ==0) {
                            JOptionPane.showMessageDialog(null,"La marca no puede estar vacía.","Error de entrada",0);
                        } else{
                            if (!marca.matches("^[a-zA-Z0-9]+$")){
                                JOptionPane.showMessageDialog(null,"La marca no puede contener caracteres especiales ni espacios","Error de entrada",0);
                            } else{
                                break;
                            }
                        }
                    }
                    if (cancelar){
                        break;
                    }
                    
                    modelo =null;
                    while (true){
                        modelo =JOptionPane.showInputDialog(null,"Ingrese el modelo de la laptop:","Alta de una laptop",3);
                        if (modelo ==null) {
                            JOptionPane.showMessageDialog(null,"Cancelando");
                            cancelar =true;
                            break;
                        }
                        modelo= modelo.trim();
                        if (modelo.length() ==0) {
                            JOptionPane.showMessageDialog(null, "El modelo no puede estar vacío.","Error de entrada",0);
                        } else{
                            if (!modelo.matches("^[a-zA-Z0-9]+$")){
                                JOptionPane.showMessageDialog(null,"La marca no puede contener caracteres especiales ni espacios.","Error de entrada",0);
                            }else{
                            break;
                        }
                    }
                    }
                    if (cancelar){
                        break;
                    }
                    
                    sisOp =null;
                    while (true){
                        sisOp = JOptionPane.showInputDialog(null,"Ingrese el sistema operativo:","Alta de una laptop",3);
                        if (sisOp == null) {
                            JOptionPane.showMessageDialog(null, "Cancelando.");
                            cancelar = true;
                            break;
                        }
                        sisOp=sisOp.trim();
                        if (sisOp.length() ==0) {
                            JOptionPane.showMessageDialog(null, "El sistema operativo no puede estar vacío.","Error de entrada",0);
                        } else{
                            if (!sisOp.matches("^[a-zA-Z0-9]+$")){
                                JOptionPane.showMessageDialog(null,"La marca no puede contener caracteres especiales ni espacios.","Error de entrada",0);
                            }else{
                            break;
                        }
                    }
                    }
                    if (cancelar){
                        break;
                    }
                    
                    while (true){
                        try {
                            peso = Float.parseFloat(JOptionPane.showInputDialog(null,"Ingrese el peso en gramos:","Alta de una laptop",3));
                            if (peso <= 0.0f) {
                                JOptionPane.showMessageDialog(null,"El peso debe ser mayor a 0.", "Error", JOptionPane.ERROR_MESSAGE);
                            } else{
                                break;
                            }
                        } catch(NullPointerException e){
                            JOptionPane.showMessageDialog(null, "Operación cancelada.");
                            cancelar = true;
                            break;
                        } catch(NumberFormatException e){
                            JOptionPane.showMessageDialog(null,"Ingrese un valor numérico válido para el peso.", "Error", JOptionPane.ERROR_MESSAGE);
                        }
                    }
                    if (cancelar){ 
                        break; 
                    }

                    while (true){
                        try{
                            precio = Float.parseFloat(JOptionPane.showInputDialog(null,"Ingrese el precio (ej. 799.99):","Alta de una laptop",3));
                            if (precio <= 0.0f) {
                                JOptionPane.showMessageDialog(null, "El precio debe ser mayor a 0.", "Error", JOptionPane.ERROR_MESSAGE);
                            } else {
                                break;
                            }
                        }catch (NullPointerException e){
                            JOptionPane.showMessageDialog(null, "Operación cancelada");
                            cancelar = true;
                            break;
                        }catch (NumberFormatException e){
                            JOptionPane.showMessageDialog(null, "Ingrese un valor numérico válido para el precio.", "Error", JOptionPane.ERROR_MESSAGE);
                        }
                    }
                    if (cancelar) { 
                        break;
                    }
                    
                    while (true){
                        try{
                            memoriaRam = Integer.parseInt(JOptionPane.showInputDialog(null,"Ingrese la memoria RAM en GB (ej. 8):","Alta de una laptop",3));
                            if (memoriaRam <= 0){
                                JOptionPane.showMessageDialog(null,"La memoria RAM debe ser mayor a 0.","Error",JOptionPane.ERROR_MESSAGE);
                            } else{
                                break;
                            }
                        } catch (NullPointerException e){
                            JOptionPane.showMessageDialog(null, "Operación cancelada.");
                            cancelar = true;
                            break;
                        } catch (NumberFormatException e){
                            JOptionPane.showMessageDialog(null, "Ingrese un valor entero válido para la memoria RAM.", "Error", JOptionPane.ERROR_MESSAGE);
                        }
                    }
                    if (cancelar){ 
                        break; 
                    }
                    
                    procesador =null;
                    while (true){
                        procesador =JOptionPane.showInputDialog(null,"Ingrese el procesador de la laptop:","Alta de una laptop",3);
                        if (modelo ==null) {
                            JOptionPane.showMessageDialog(null,"Cancelando.");
                            cancelar =true;
                            break;
                        }
                        procesador= procesador.trim();
                        if (procesador.length() ==0) {
                            JOptionPane.showMessageDialog(null, "El procesador no puede estar vacío.","Error de entrada",0);
                        } else{
                            if (!procesador.matches("^[a-zA-Z0-9]+$")){
                                JOptionPane.showMessageDialog(null,"El procesador no puede contener caracteres especiales ni espacios.","Error de entrada",0);
                            }else{
                            break;
                        }
                    }
                    }
                    if (cancelar){
                        break;
                    }
                    
                    tarjetaGrafica =null;
                    while (true){
                        tarjetaGrafica =JOptionPane.showInputDialog(null,"Ingrese el nombre de la tarjeta de la laptop:","Alta de una laptop",3);
                        if (modelo ==null) {
                            JOptionPane.showMessageDialog(null,"Cancelando.");
                            cancelar =true;
                            break;
                        }
                        tarjetaGrafica= tarjetaGrafica.trim();
                        if (tarjetaGrafica.length() ==0) {
                            JOptionPane.showMessageDialog(null, "La tarjeta no puede estar vacía","Error de entrada",0);
                        } else{
                            if (!tarjetaGrafica.matches("^[a-zA-Z0-9]+$")){
                                JOptionPane.showMessageDialog(null,"El nombre de la tarjeta no puede contener caracteres especiales ni espacios","Error de entrada",0);
                            }else{
                            break;
                        }
                    }
                    }
                    if (cancelar){
                        break;
                    }
                    
                    Laptop laptop = new Laptop(idDispositivo, marca, modelo, sisOp, peso, precio, memoriaRam, procesador, tarjetaGrafica);
                    dispositivos.add(laptop);

                    break;
/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////                 
                case 3:
                    cancelar = false;
                    idCliente = 0;

                    while (true){
                        String entradaId = JOptionPane.showInputDialog(null,"Ingrese el ID del cliente (entero, mayor a 0):","Alta de un Cliente",3);
                        if (entradaId == null){ 
                            cancelar = true;
                            break;
                        }
                        entradaId = entradaId.trim();
                        if (entradaId.isEmpty()){
                            JOptionPane.showMessageDialog(null,"El ID no puede estar vacío.","Alta de un Cliente",3);
                            continue;
                        }
                        try {
                            idCliente = Integer.parseInt(entradaId);
                            if (idCliente <=0) {
                                JOptionPane.showMessageDialog(null,"El ID debe ser mayor a 0.","Error de entrada",0);
                                continue;
                            }
                            boolean existe = false;
                            for (Cliente prueba : clientes){
                                if ((prueba != null) && (prueba.getIdCliente() == idCliente)) {
                                    existe = true;
                                    break;
                                }
                            }
                            if (existe) {
                                JOptionPane.showMessageDialog(null,"El ID " + idCliente + " ya existe.","Error de entrada",0);
                                continue;
                            }
                            break;
                        } catch (NumberFormatException e){
                            JOptionPane.showMessageDialog(null, "Ingrese un ID numérico válido.", "Error de entrada", JOptionPane.ERROR_MESSAGE);
                        }
                    }
                    if (cancelar) {
                        break;
                    }

                    nombre = null;
                    while (true) {
                        nombre = JOptionPane.showInputDialog(null,"Ingrese el nombre del cliente:","Alta de un Cliente",3);
                        if (nombre == null){
                            cancelar = true;
                            break;
                        }
                        nombre = nombre.trim();
                        if (nombre.isEmpty()){
                            JOptionPane.showMessageDialog(null, "El nombre no puede estar vacío.","Error de entrada",0);
                            continue;
                        }
                        if (!nombre.matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+$")){
                            JOptionPane.showMessageDialog(null, "El nombre no puede contener caracteres especiales ni números.","Error de entrada",0);
                            continue;
                        }
                        break;
                    }
                    if (cancelar){
                        break;
                    }

                    direccion = null;
                    while (true){
                        direccion = JOptionPane.showInputDialog(null,"Ingrese la dirección del cliente:","Alta de un Cliente",3);
                        if (direccion == null){
                            cancelar = true;
                            break;
                        }
                        direccion = direccion.trim();
                        if (direccion.isEmpty()){
                            JOptionPane.showMessageDialog(null, "La dirección no puede estar vacía","Error de entrada",0);
                            continue;
                        }
                        if (!direccion.matches("^[a-zA-Z0-9áéíóúÁÉÍÓÚñÑ\\s\\.,#-]+$")){
                            JOptionPane.showMessageDialog(null, "La dirección contiene caracteres no permitidos.","Error de entrada",0);
                            continue;
                        }
                        break;
                    }
                    if (cancelar){
                        break;
                    }

                    identificacion = null;
                    while(true){
                        identificacion = JOptionPane.showInputDialog(null,"Ingrese la identificación del cliente:","Alta de un Cliente",3);
                        if(identificacion == null){
                            cancelar =true;
                            break;
                        }
                        identificacion = identificacion.trim();
                        if(identificacion.isEmpty()){
                            JOptionPane.showMessageDialog(null, "La identificación no puede estar vacía.","Error de entrada",0);
                            continue;
                        }
                        if(!identificacion.matches("^[a-zA-Z0-9]+$")){
                            JOptionPane.showMessageDialog(null, "La identificación no puede contener espacios ni caracteres especiales.","Error de entrada",0);
                            continue;
                        }
                        break;
                    }
                    if (cancelar){
                       break;
                    }

                    telefono = null;
                    while(true){
                        telefono =JOptionPane.showInputDialog(null,"Ingrese el teléfono del cliente (solo dígitos):","Alta de un Cliente",3);
                        if (telefono == null){
                            cancelar = true;
                            break;
                        }
                        telefono = telefono.trim();
                        if(telefono.isEmpty()){
                            JOptionPane.showMessageDialog(null, "El teléfono no puede estar vacío.","Error de entrada",0);
                            continue;
                        }
                        if(!telefono.matches("^[0-9]+$")){
                            JOptionPane.showMessageDialog(null, "El teléfono sólo puede contener dígitos","Error de entrada",0);
                            continue;
                        }
                        if(telefono.length()<10 || telefono.length()>15){
                            JOptionPane.showMessageDialog(null, "El teléfono debe tener de 10 a 15 dígitos.","Error de entrada",0);
                            continue;
                        }
                        break;
                    }
                    if(cancelar){
                        break;
                    }

                    tipo = null;
                    while(true){
                        tipo = JOptionPane.showInputDialog(null,"Ingrese el tipo del cliente (ej. 'Regular' ):","Alta de un Cliente",3);
                        if(tipo == null){
                            cancelar =true;
                            break;
                        }
                        tipo = tipo.trim();
                        if(tipo.isEmpty()){
                            JOptionPane.showMessageDialog(null, "El tipo de cliente no puede estar vacío.","Error de entrada",0);
                            continue;
                        }
                        if(!tipo.matches("^[a-zA-Z0-9áéíóúÁÉÍÓÚñÑ\\s]+$")){
                            JOptionPane.showMessageDialog(null, "El tipo de cliente contiene caracteres no permitidos.","Error de entrada",0);
                            continue;
                        }
                        break;
                    }
                    if(cancelar){
                        break;
                    }

                    fechaNacimiento = new Fecha();
                    while(true){
                        d =0; m =0; a =0;
                        String sd = JOptionPane.showInputDialog(null, "Ingrese día de nacimiento:", "Fecha de nacimiento", 3);
                        if (sd == null){ 
                            cancelar =true;
                            break; 
                        }
                        String sm = JOptionPane.showInputDialog(null, "Ingrese mes de nacimiento:", "Fecha de nacimiento", 3);
                        if (sm == null){ 
                            cancelar = true; 
                            break; 
                        }
                        String sa = JOptionPane.showInputDialog(null, "Ingrese año de nacimiento:", "Fecha de nacimiento", 3);
                        if (sa == null) { 
                            cancelar = true; 
                            break; 
                        }
                        try {
                            d = Integer.parseInt(sd.trim());
                            m = Integer.parseInt(sm.trim());
                            a = Integer.parseInt(sa.trim());
                            fechaNacimiento.setFecha(d, m, a);
                            if(!fechaNacimiento.fechaCorrecta()){
                                JOptionPane.showMessageDialog(null, "La fecha ingresada no es correcta.\nIntente nuevamente.","Error de entrada",0);
                                continue;
                            }
                            if(!mayorEdad(d,m,a)){
                                JOptionPane.showMessageDialog(null, "El cliente debe ser mayor de edad.\nIntente nuevamente.","Error de entrada",0);
                                continue;
                            }
                            break;
                        } catch (NumberFormatException e){
                            JOptionPane.showMessageDialog(null, "Los datos de la fecha deben ser numéricos. Intente nuevamente.","Error de entrada",0);
                        }
                    }
                    if (cancelar){
                        break;
                    }

                    correoElectronico = null;
                    while (true){
                        correoElectronico = JOptionPane.showInputDialog(null,"Ingrese el correo electrónico del cliente:","Alta de un Cliente",3);
                        if (correoElectronico == null) {
                            cancelar = true;
                            break;
                        }
                        correoElectronico = correoElectronico.trim();
                        if (correoElectronico.isEmpty()) {
                            JOptionPane.showMessageDialog(null,"El correo no puede estar vacío.","Error de entrada",0);
                            continue;
                        }
                        if (!correoElectronico.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
                            JOptionPane.showMessageDialog(null,"Ingrese un correo electrónico válido.","Error de entrada",2);
                            continue;
                        }
                        break;
                    }
                    if (cancelar){
                        break;
                    }

                    Cliente cliente = new Cliente(idCliente, nombre, direccion, identificacion, telefono, tipo, fechaNacimiento, correoElectronico);
                    clientes.add(cliente);
                    JOptionPane.showMessageDialog(null,"Cliente registrado correctamente.","Alta de un Cliente",1);
                    break;
/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////                    
                case 4:
                    encontrado = false;
                    do{
                        idVenta = 0;
                        try{
                            idVenta = Integer.parseInt(JOptionPane.showInputDialog(null,"ID de la venta:","Alta de una venta",3));
                            if(idVenta <= 0){
                                JOptionPane.showMessageDialog(null, "El ID de la venta debe ser positivo.", "Error de entrada",2);
                            }else{
                                for(Venta i : ventas){
                                    if(idVenta == i.getIdVenta()){
                                        encontrado = true;
                                        JOptionPane.showMessageDialog(null, "El ID de la venta ya existe, ingrese otro.", "Alta de una venta",0);
                                    }
                                }
                            }
                        }catch(NumberFormatException e){
                            JOptionPane.showMessageDialog(null, "El ID debe ser numérico.", "Error de entrada",0);
                        }
                    }while(idVenta<=0 || encontrado);
                    
                    do{
                        idDispositivo = null;
                        buscar = -1;
                        try{
                            idDispositivo = JOptionPane.showInputDialog(null, "ID del dispositivo:", "Alta de una venta",3);
                            if(idDispositivo.isBlank() || idDispositivo.isEmpty()){
                                JOptionPane.showMessageDialog(null, "El ID del dispositivo no puede estar vacío.", "Alta de una venta",0);
                            }else{
                                buscar = buscarIdDispositivo(dispositivos,idDispositivo,1);
                                if(buscar==-1){
                                    JOptionPane.showMessageDialog(null, "El ID del dispositivo no existe.", "Alta de una venta",2);
                                }
                            }
                        }catch(NullPointerException e){
                            JOptionPane.showMessageDialog(null, "El ID del dispositivo no puede ser nulo", "Alta de una venta",0);
                        }
                    }while(idDispositivo == null || idDispositivo.isBlank() || idDispositivo.isEmpty() || buscar==-1);
                    
                    do{
                        idCliente = 0;
                        encontrado = false;
                        try{
                            idCliente = Integer.parseInt(JOptionPane.showInputDialog(null,"ID del cliente:","Alta de una venta",3));
                            if(idCliente <= 0){
                                JOptionPane.showMessageDialog(null, "El ID del cliente debe ser positivo.", "Error de entrada",0);
                            }else{
                                for(Cliente i : clientes){
                                    if(idCliente == i.getIdCliente()){
                                        encontrado = true;
                                        break;
                                    }
                                }
                                if(!encontrado){
                                    JOptionPane.showMessageDialog(null, "El ID del cliente no existe, ingrese otro.", "Alta de una venta",2);
                                }
                            }
                        }catch(NumberFormatException e){
                            JOptionPane.showMessageDialog(null, "El ID debe ser numérico.", "Error de entrada",0);
                        }
                    }while(idCliente<=0 || !encontrado);
                    
                    //Fecha pedido
                    do{
                        fechaCorrecta = false;
                        do{
                            d = 0;
                            try{
                                d = Integer.parseInt(JOptionPane.showInputDialog(null, "Día del pedido:", "Fecha del pedido",3));
                                if(d<1 || d>31){
                                    JOptionPane.showMessageDialog(null, "El día debe ser entre [1-31].", "Error de entrada",2);
                                }
                            }catch(NumberFormatException e){
                                JOptionPane.showMessageDialog(null, "El día debe ser numérico.", "Error de entrada",0);
                            }
                        }while(d<1 || d>31);

                        do{
                            m = 0;
                            try{
                                m = Integer.parseInt(JOptionPane.showInputDialog(null, "Mes del pedido:", "Fecha del pedido",3));
                                if(m<1 || m>12){
                                    JOptionPane.showMessageDialog(null, "El mes debe estar entre [1-12].", "Error de entrada",2);
                                }
                            }catch(NumberFormatException e){
                                JOptionPane.showMessageDialog(null, "El mes debe ser numérico.", "Error de entrada",0);
                            }
                        }while(m<1 || m>12);

                        do{
                            a = 0;
                            fechaPedido = new Fecha();
                            try{
                                a = Integer.parseInt(JOptionPane.showInputDialog(null, "Año del pedido:", "Fecha del pedido",3));
                                if(a<2020 || a>2025){
                                    JOptionPane.showMessageDialog(null, "El año del pedido debe estar entre [2020-2025].", "Error de entrada",2);
                                }
                            }catch(NumberFormatException e){
                                JOptionPane.showMessageDialog(null, "El año debe ser numérico.", "Error de entrada",0);
                            }
                        }while(a<2020 || a>2025);
                        
                        fechaPedido.setFecha(d,m,a);
                        fechaCorrecta = fechaPedido.fechaCorrecta();
                        if(!fechaCorrecta){
                            JOptionPane.showMessageDialog(null, "Algunos datos de la fecha son incorrectos.");
                        }
                    }while(!fechaCorrecta);
                    
                    //Fecha entrega
                    do{
                        fechaCorrecta = false;
                        do{
                            dE = 0;
                            try{
                                dE = Integer.parseInt(JOptionPane.showInputDialog(null, "Día de entrega:", "Fecha de entrega",3));
                                if(dE<1 || dE>31){
                                    JOptionPane.showMessageDialog(null, "El día debe estar entre [1-31].", "Error de entrada",2);
                                }
                            }catch(NumberFormatException e){
                                JOptionPane.showMessageDialog(null, "El día debe ser numérico.", "Error de entrada",2);
                            }
                        }while(dE<1 || dE>31);

                        do{
                            mE = 0;
                            try{
                                mE = Integer.parseInt(JOptionPane.showInputDialog(null, "Mes de entrega:", "Fecha de entrega",3));
                                if(mE<1 || mE>12){
                                    JOptionPane.showMessageDialog(null, "El mes debe estar entre [1-12].", "Error de entrada",2);
                                }
                            }catch(NumberFormatException e){
                                JOptionPane.showMessageDialog(null, "El mes debe ser numérico.", "Error de entrada",0);
                            }
                        }while(mE<1 || mE>12);

                        do{
                            aE = 0;
                            fechaEntrega = new Fecha();
                            try{
                                aE = Integer.parseInt(JOptionPane.showInputDialog(null, "Año de entrega:", "Fecha de entrega",3));
                                if(aE<2020 || aE>2025){
                                    JOptionPane.showMessageDialog(null, "El año del pedido debe estar entre [2020-2025].", "Error de entrada",2);
                                }
                            }catch(NumberFormatException e){
                                JOptionPane.showMessageDialog(null, "El año debe ser numérico.", "Error de entrada",0);
                            }
                        }while(aE<2020 || aE>2025);
                        
                        fechaEntrega.setFecha(dE,mE,aE);
                        fechaCorrecta = fechaEntrega.fechaCorrecta();
                        if(!fechaCorrecta){
                            JOptionPane.showMessageDialog(null, "Algunos datos de la fecha son incorrectos.", "Error de entrada",0);
                        }else{
                            fechaCorrecta = verificaFecha(d,dE,m,mE,a,aE);
                            if(!fechaCorrecta){
                                JOptionPane.showMessageDialog(null, "La fecha de entrega no puede ser menor a la de pedido.", "Error de entrada",2);
                            }
                        }
                    }while(!fechaCorrecta);
                    
                    ventas.add(new Venta(idVenta,idDispositivo,idCliente,fechaPedido,fechaEntrega));
                    JOptionPane.showMessageDialog(null,"Venta registrada correctamente.","Alta de una Venta",1);
                    break;
/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
                case 5:
                    if(!dispositivos.isEmpty()){
                        boolean hay = false;
                        String mensajeS = "         LISTA DE SMARTPHONES\n" +
                                "IdDispositivo     Marca     Modelo             Sistema     Precio     RAM     TamPantalla" +"\n"+
                                "--------------------------------------------------------------------------------------------------------------------------\n";
                        for (Dispositivo disp : dispositivos) {
                            if (disp instanceof Smartphone) {
                                hay = true;
                                Smartphone celular = (Smartphone) disp;
                                mensajeS+=celular.getIdDispositivo() + "                "+
                                        celular.getMarca() + "      "+
                                        celular.getModelo() + "  "+
                                        celular.getSistemaOperativo() + "        $"+
                                        celular.getPrecio() + "        "+
                                        celular.getMemoriaRam() + " GB        "+
                                        celular.getTamanioPantalla()+" in.\n";
                            }
                        }
                        if (!hay) {
                            JOptionPane.showMessageDialog(null, "No hay smartphones registrados.", "Listar smartphones", 3);
                        } else {

                            JOptionPane.showMessageDialog(null, mensajeS, "Listar smartphones", JOptionPane.INFORMATION_MESSAGE);
                        }
                    }else{
                        JOptionPane.showMessageDialog(null,"No hay registro de ningún dispositivo aún.","Error de consulta",2);
                    }
                    break;
/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////                    
                case 6:
                    if(!dispositivos.isEmpty()){
                        boolean hayL = false;
                        String mensajeL = "         LISTA DE LAPTOPS\n" +
                                "IdDispositivo     Marca     Modelo     Sistema               Precio            RAM     Procesador" +"\n"+
                                "----------------------------------------------------------------------------------------------------------------------\n";
                        for (Dispositivo disp : dispositivos) {
                            if (disp instanceof Laptop) {
                                hayL = true;
                                Laptop lap = (Laptop) disp;
                                mensajeL+=lap.getIdDispositivo() + "                "+
                                        lap.getMarca() + "    "+
                                        lap.getModelo() + "       "+
                                        lap.getSistemaOperativo() + "        $"+
                                        lap.getPrecio() + "        "+
                                        lap.getMemoriaRam() + " GB        "+
                                        lap.getProcesador()+" in.\n";
                            }
                        }
                        if (!hayL) {
                            JOptionPane.showMessageDialog(null, "No hay laptops registradas.", "Listar laptops", 3);
                        } else {

                            JOptionPane.showMessageDialog(null, mensajeL, "Listar laptops", JOptionPane.INFORMATION_MESSAGE);
                        }
                    }else{
                        JOptionPane.showMessageDialog(null,"No hay registro de ningún dispositivo aún...","Error de consulta",2);
                    }
                    break;
/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////                    
                case 7:
                    if(!clientes.isEmpty()){
                        String datos = "           LISTADO DE CLIENTES          \n" +
                                "IdCliente    Nombre     Identificación     Tipo        Teléfono      Fecha de Nacimiento\n" +
                                "------------------------------------------------------------------------------------------\n";
                        
                        for(Cliente i : clientes){
                            datos += i.getIdCliente() + "     " + i.getNombre() + "     " + i.getIdentificador() + "      " +
                                    i.getTipo() + "      " + i.getTelefono() + "   " + i.getFechaNacimiento() + "\n";
                        }
                        
                        JOptionPane.showMessageDialog(null, datos, "Listar clientes",1);
                    }else{
                        JOptionPane.showMessageDialog(null, "No se han registrado clientes aún...", "Error de consulta", 2);
                    }
                    break;
/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////                    
                case 8:
                    if(ventas == null || ventas.size()== 0){
                        JOptionPane.showMessageDialog(null,"No hay ventas registradas.", "Ventas", JOptionPane.INFORMATION_MESSAGE);
                        break;
                    }

                    String mensajeVentas = "";
                    mensajeVentas += "        LISTADO DE VENTAS"+"\n"+
                                    "IdVenta     IdDispositivo     IdCliente     Fecha Pedido     Fecha Entrega" + "\n"
                                  + "-----------------------------------------------------------------------------------------------------------------------\n";

                    for (Venta vent : ventas) {
                        mensajeVentas+= vent.getIdVenta() + "                " +
                                         vent.getIdArticulo() + "      " +
                                         vent.getIdCliente() + "           " +
                                         vent.getFechaPedido() + "        " +
                                         vent.getFechaEntrega() + "        " + "\n";
                    }

                    JOptionPane.showMessageDialog(null,mensajeVentas,"Ventas",3);
                
                    break;
/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////                    
                case 9:
                    if(dispositivos.isEmpty()){
                        JOptionPane.showMessageDialog(null,"No se ha registrado ningún dispositivo.","Error de consulta",2);
                    }else{
                        cancelar = false;
                        String idBuscar = null;
                        while (true) {
                            idBuscar = JOptionPane.showInputDialog(null,"Ingrese el ID del smartphone a buscar:","Ver detalle de un smartphone",3);
                            if (idBuscar == null) {
                                JOptionPane.showMessageDialog(null, "Cancelando.");
                                cancelar = true;
                                break;
                            }
                            idBuscar = idBuscar.trim();
                            if (idBuscar.length() == 0) {
                                JOptionPane.showMessageDialog(null, "El ID no puede estar vacío","Error de entrada",0);
                            } else {
                                break;
                            }
                        }
                        if (cancelar){
                            break;
                        }

                        int resultado = buscarIdDispositivo(dispositivos, idBuscar, 2);

                        if(resultado == -1) {
                            JOptionPane.showMessageDialog(null,"No se encontró un dispositivo con ese ID.", "Buscar smartphone",2);
                        }else if(resultado == -2) {
                            JOptionPane.showMessageDialog(null,"El ID ingresado corresponde a una laptop, no a un smartphone.", "Buscar smartphone", JOptionPane.WARNING_MESSAGE);
                        }else{
                            JOptionPane.showMessageDialog(null,dispositivos.get(resultado).getDatos(), "Ver detalle de un smartphone", 1);
                        }
                    }
                    break;
/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////                    
                case 10:
                    if(dispositivos.isEmpty()){
                        JOptionPane.showMessageDialog(null,"No se ha registrado ningún dispositivo.","Error de consulta",2);
                    }else{
                        cancelar = false;
                        String idBuscarL = null;
                        while (true) {
                            idBuscarL = JOptionPane.showInputDialog(null,"Ingrese el ID de la laptop a buscar:","Ver detalle de una laptop",3);
                            if (idBuscarL == null) {
                                JOptionPane.showMessageDialog(null, "Cancelando.");
                                cancelar = true;
                                break;
                            }
                            idBuscarL = idBuscarL.trim();
                            if (idBuscarL.length() == 0) {
                                JOptionPane.showMessageDialog(null, "El ID no puede estar vacío","Error de entrada",0);
                            } else {
                                break;
                            }
                        }
                        if (cancelar) {
                            break;
                        }

                        int resultadoL = buscarIdDispositivo(dispositivos, idBuscarL, 1);

                        if (resultadoL == -1) {
                            JOptionPane.showMessageDialog(null,"No se encontró un dispositivo con ese ID.", "Error de consulta",2);
                        }else if (resultadoL == -2) {
                            JOptionPane.showMessageDialog(null,"El ID ingresado corresponde a un smartphone, no a una laptop.", "Error de consulta",
                                    JOptionPane.WARNING_MESSAGE);
                        }else{
                            JOptionPane.showMessageDialog(null,dispositivos.get(resultadoL).getDatos(), "Ver detalle de una laptop", 1);
                        }
                    }
                    break;
/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////                    
                case 11:
                    if(clientes ==null || clientes.size()== 0){
                        JOptionPane.showMessageDialog(null, "No hay clientes registrados.", "Clientes", 2);
                        break;
                    }

                    cancelar = false;
                    int idBuscarCli =0;
                    while (true){
                        String entradaId =JOptionPane.showInputDialog(null,"Ingrese el ID del cliente a buscar:","Ver detalle de un cliente",3);
                        if (entradaId == null) {
                            JOptionPane.showMessageDialog(null,"Cancelando");
                            cancelar = true;
                            break;
                        }
                        entradaId = entradaId.trim();
                        if (entradaId.length() == 0) {
                            JOptionPane.showMessageDialog(null,"El ID no puede estar vacío.","Error de entrada",0);
                            continue;
                        }
                        try {
                            idBuscarCli = Integer.parseInt(entradaId);
                            break;
                        } catch (NumberFormatException e) {
                            JOptionPane.showMessageDialog(null,"Ingrese un número entero válido para el ID.","Error de entrada",JOptionPane.ERROR_MESSAGE);
                        }
                    }
                    if (cancelar){
                        break;
                    }

                    int indiceCli = -1;
                    for (int i = 0; i<clientes.size(); i++) {
                        Cliente cli = clientes.get(i);
                        if ((cli != null) && (cli.getIdCliente()==idBuscarCli)) {
                            indiceCli= i;
                            break;
                        }
                    }

                    if (indiceCli == -1) {
                        JOptionPane.showMessageDialog(null, "No se encontró un cliente con el ID." + idBuscarCli, "Buscar cliente", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        Cliente cEncontrado = clientes.get(indiceCli);
                        JOptionPane.showMessageDialog(null, cEncontrado.getDatos(), "Detalle cliente", JOptionPane.INFORMATION_MESSAGE);
                    }
                    break;
/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////                    
                case 12:
                    if (ventas ==null || ventas.size()== 0) {
                        JOptionPane.showMessageDialog(null, "No hay ventas registradas.", "Error de consulta",2);
                        break;
                    }

                    cancelar = false;
                    int idBuscarVenta = 0;
                    while (true){
                        String entradaIdV= JOptionPane.showInputDialog(null,"Ingrese el ID de la venta a mostrar:","Ver detalle de una venta",3);
                        if (entradaIdV == null) {
                            cancelar = true;
                            break;
                        }
                        entradaIdV = entradaIdV.trim();
                        if(entradaIdV.length() ==0){
                            JOptionPane.showMessageDialog(null, "El ID no puede estar vacío.","Error de entrada",0);
                            continue;
                        }
                        try{
                            idBuscarVenta = Integer.parseInt(entradaIdV);
                            break;
                        } catch(NumberFormatException e){
                            JOptionPane.showMessageDialog(null,"Ingrese un número entero válido para el ID.","Error de entrada",JOptionPane.ERROR_MESSAGE);
                        }
                    }
                    if (cancelar) {
                        break;
                    }
                    Venta ventaEncontrada = null;
                    for (Venta v : ventas) {
                        if (v != null && v.getIdVenta() ==idBuscarVenta) {
                            ventaEncontrada = v;
                            break;
                        }
                    }

                    if (ventaEncontrada == null) {
                        JOptionPane.showMessageDialog(null, "No se encontró una venta con el ID." + idBuscarVenta, "Error de consulta",2);
                    } else {
                        String mensajeVentaDetalle = "           DETALLE DE UNA VENTA\n";

                        String idDispVenta = ventaEncontrada.getIdArticulo();
                        if (idDispVenta != null) {//lap
                            int idDisp = buscarIdDispositivo(dispositivos, idDispVenta, 1);
                            if (idDisp >= 0) {
                                mensajeVentaDetalle += dispositivos.get(idDisp).getDatos()+"\n";
                            } else {//celu
                                int idSm =buscarIdDispositivo(dispositivos,idDispVenta,2);
                                if (idSm >=0) {
                                    mensajeVentaDetalle += dispositivos.get(idSm).getDatos() + "\n";
                                }
                            }
                        }

                        mensajeVentaDetalle += "\n";

                        int idClienteVenta = ventaEncontrada.getIdCliente();
                        for (Cliente c : clientes) {
                            if ((c != null) && (c.getIdCliente() == idClienteVenta)) {
                                mensajeVentaDetalle += c.getDatos()+"\n";
                                break;
                            }
                        }

                        mensajeVentaDetalle +="\n";
                        mensajeVentaDetalle += "DATOS DE LA VENTA\n";
                        mensajeVentaDetalle += "Fecha del pedido: " + ventaEncontrada.getFechaPedido() +"\n";
                        mensajeVentaDetalle += "Fecha de entrega: " + ventaEncontrada.getFechaEntrega() +"\n";

                        JOptionPane.showMessageDialog(null, mensajeVentaDetalle, "Ver detalle de una venta",1);
                    }
                    break;
/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////                    
                case 13:
                    boolean haySmart = false;
                    if(dispositivos.isEmpty()){
                        JOptionPane.showMessageDialog(null,"No hay dispositivos registrados aún.","Error de eliminacion",2);
                    }else{
                        for(Dispositivo i : dispositivos){
                            if(i instanceof Smartphone)
                                haySmart = true;
                        }
                    }
                    
                    if(haySmart){
                        do{
                            idDispositivo = null;
                            try{
                                idDispositivo = JOptionPane.showInputDialog(null, "ID del smartphone a eliminar:","Eliminar smartphone",3);
                                if(!idDispositivo.matches("^[a-zA-Z0-9]+$")){
                                    JOptionPane.showMessageDialog(null,"El ID no debe tener caracteres especiales ni espacios...","Error de entrada",2);
                                }
                            }catch(NullPointerException e){
                                JOptionPane.showMessageDialog(null,"El ID no debe ser nulo...","Error de entrada",0);
                            }
                        }while(!idDispositivo.matches("^[a-zA-Z0-9]+$") || idDispositivo == null);

                        buscar = buscarIdDispositivo(dispositivos,idDispositivo,2);

                        if(buscar == -2){
                            JOptionPane.showMessageDialog(null,"El ID no corresponde a un smartphone...","Error de eliminacion",2);
                        }else if(buscar == -1){
                            JOptionPane.showMessageDialog(null,"El ID no se encuentra...","Error de entrada",2);
                        }else{
                            int res = JOptionPane.showConfirmDialog(null,dispositivos.get(buscar).getDatos() +
                                                    "\n\n¿Estás seguro que deseas eliminar este registro?", "Eliminar smartphone",JOptionPane.YES_NO_OPTION); 

                            if(res == JOptionPane.YES_OPTION){
                                dispositivos.remove(buscar);
                                JOptionPane.showMessageDialog(null,"Smartphone eliminado correctamente.","Eliminar smartphone",1);     
                            }
                            
                        }
                    }else{
                        JOptionPane.showMessageDialog(null,"No hay smartphones registrados aún.","Error de eliminacion",2);
                    }
                    break;
/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////                    
                case 14:
                    boolean hayLap = false;
                    if(dispositivos.isEmpty()){
                        JOptionPane.showMessageDialog(null,"No hay dispositivos registrados aún.","Error de eliminacion",2);
                    }else{
                        for(Dispositivo i : dispositivos){
                            if(i instanceof Laptop)
                                hayLap = true;
                        }
                    }
                    
                    if(hayLap){
                        do{
                            idDispositivo = null;
                            try{
                                idDispositivo = JOptionPane.showInputDialog(null, "ID de la laptop a eliminar:","Eliminar laptop",3);
                                if(!idDispositivo.matches("^[a-zA-Z0-9]+$")){
                                    JOptionPane.showMessageDialog(null,"El ID no debe tener caracteres especiales ni espacios...","Error de entrada",2);
                                }
                            }catch(NullPointerException e){
                                JOptionPane.showMessageDialog(null,"El ID no debe ser nulo...","Error de entrada",0);
                            }
                        }while(!idDispositivo.matches("^[a-zA-Z0-9]+$") || idDispositivo == null);

                        buscar = buscarIdDispositivo(dispositivos,idDispositivo,1);

                        if(buscar == -2){
                            JOptionPane.showMessageDialog(null,"El ID no corresponde a una Laptop...","Error de eliminacion",2);
                        }else if(buscar == -1){
                            JOptionPane.showMessageDialog(null,"El ID no se encuentra...","Error de entrada",2);
                        }else{
                            int res = JOptionPane.showConfirmDialog(null,dispositivos.get(buscar).getDatos() +
                                                    "\n\n¿Estás seguro que deseas eliminar este registro?:", "Eliminar smartphone",JOptionPane.YES_NO_OPTION); 

                            if(res == JOptionPane.YES_OPTION){
                                dispositivos.remove(buscar);
                                JOptionPane.showMessageDialog(null,"Laptop eliminada correctamente","Eliminar laptop",1);
                            }
                             
                        }
                        
                    }else{
                        JOptionPane.showMessageDialog(null,"No hay laptop registradas aún.","Error de eliminacion",2);
                    }
                        break;
/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////                    
                case 15:
                    
                    if(clientes.isEmpty()){
                        JOptionPane.showMessageDialog(null,"No hay clientes registrados aún.","Error de eliminacion",2);
                    }else{
                        encontrado = false;
                        do{
                            id = 0;
                            try{
                                id = Integer.parseInt(JOptionPane.showInputDialog(null, "ID del cliente a eliminar:","Eliminar cliente",3));
                                if(id <= 0){
                                    JOptionPane.showMessageDialog(null,"El ID debe ser positivo...","Error de entrada",2);
                                }
                            }catch(NumberFormatException e){
                                JOptionPane.showMessageDialog(null,"El ID debe ser numérico...","Error de entrada",0);
                            }
                        }while(id<=0);


                        for(int i=0; i<clientes.size(); i++){
                            if(id == clientes.get(i).getIdCliente()){
                                encontrado = true;
                                int res = JOptionPane.showConfirmDialog(null,clientes.get(i).getDatos() +
                                                    "\n\n¿Estás seguro que deseas eliminar este registro?:", "Eliminar cliente",
                                                    JOptionPane.YES_NO_OPTION); 

                                if(res == JOptionPane.YES_OPTION){
                                    clientes.remove(i);
                                    JOptionPane.showMessageDialog(null,"Cliente eliminado correctamente.","Eliminar cliente",1);
                                }
                                break;
                            }
                        }
                        if(!encontrado){
                            JOptionPane.showMessageDialog(null,"No se encontró el cliente a eliminar.","Eliminar venta",2);
                        }
                    }
                    break;
/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////                    
                case 16:
                    if(ventas.isEmpty()){
                        JOptionPane.showMessageDialog(null,"No hay ventas registradas aún.","Error de eliminacion",2);
                    }else{
                        encontrado = false;
                        do{
                            id = 0;
                            try{
                                id = Integer.parseInt(JOptionPane.showInputDialog(null, "ID de la venta a eliminar:","Eliminar Venta",3));
                                if(id <= 0){
                                    JOptionPane.showMessageDialog(null,"El ID debe ser positivo...","Error de entrada",2);
                                }
                            }catch(NumberFormatException e){
                                JOptionPane.showMessageDialog(null,"El ID debe ser numérico...","Error de entrada",0);
                            }
                        }while(id<=0);


                        for(int i=0; i<ventas.size(); i++){
                            if(id == ventas.get(i).getIdVenta()){
                                encontrado = true;
                                int res = JOptionPane.showConfirmDialog(null,ventas.get(i).getDatos() +
                                                    "\n\n¿Estás seguro que seseas eliminar este registro?:", "Eliminar Venta",
                                                    JOptionPane.YES_NO_OPTION); 

                                if(res == JOptionPane.YES_OPTION){
                                    ventas.remove(i);
                                    JOptionPane.showMessageDialog(null,"Venta eliminada correctamente.","Eliminar venta",1);
                                }
                            }
                        }
                        if(!encontrado){
                            JOptionPane.showMessageDialog(null,"No se encontró el ID de la venta.","Eliminar venta",2);   
                        }
                        
                    }
                    break;
/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////                    
                case 17:
                    JOptionPane.showMessageDialog(null,"Gracias por usar este programa. :)\n" +
                            "Desarrolladores:\n" +
                            "Acosta Guerrero Gabriel.\n" +
                            "Alonso Ramos David.\n" +
                            "López García Rey Arturo.\n" +
                            "Pérez Velázquez David.\n" +
                            "Téllez Soto Jhoan Isaac.","Copyright 2025",1);
                    
                    //Proceso de escritura de archivo Dispositivos.txt
                    FileOutputStream foutDisp = null;
                    try{
                            foutDisp = new FileOutputStream("Dispositivos.txt");
                            ObjectOutputStream salida = new ObjectOutputStream(foutDisp);
                            for(Dispositivo di : dispositivos){
                                salida.writeObject(di);
                            }
                            //JOptionPane.showMessageDialog(null, "Dispositivos guardados con éxito.");
                    }catch(FileNotFoundException e){
                        JOptionPane.showMessageDialog(null,"Error al abrir el archivo para escribir...\n"+ e.getMessage(),"Error de escritura",2);
                    }catch(IOException e){
                        JOptionPane.showMessageDialog(null, "Error de E/S\n" + e.getMessage(),"Error", 2);
                    }finally{
                        try{
                            if(foutDisp != null){
                                foutDisp.close();
                            }
                        }catch(IOException e){
                            JOptionPane.showMessageDialog(null,"Error al cerrar el archivo\n"+e.getMessage(),"Error de escritura", 2 );
                        }
                    }
                    
                    //Proceso de ecritura de archivo Clientes.txt
                    FileOutputStream foutCliente = null;
                    try{
                        foutCliente = new FileOutputStream("Clientes.txt");
                        ObjectOutputStream salida = new ObjectOutputStream(foutCliente);
                        for(Cliente cli : clientes){
                            salida.writeObject(cli);
                        }
                        //JOptionPane.showMessageDialog(null, "Clientes guardados con éxito.");
                    }catch(FileNotFoundException e){
                        JOptionPane.showMessageDialog(null,"Error al abrir el archivo para escribir...\n"+ e.getMessage(),"Error de escritura",2);
                    }catch(IOException e){
                        JOptionPane.showMessageDialog(null, "Error de E/S\n" + e.getMessage(),"Error", 2);
                    }finally{
                        try{
                            if(foutCliente != null){
                                foutCliente.close();
                            }
                        }catch(IOException e){
                            JOptionPane.showMessageDialog(null,"Error al cerrar el archivo\n"+e.getMessage(),"Error de escritura", 2 );
                        }
                    }
                    
                    //Proceso de escitura de archivo Ventas.txt
                    FileOutputStream foutVentas = null;
                    try{
                        foutVentas = new FileOutputStream("Ventas.txt");
                        ObjectOutputStream salida = new ObjectOutputStream(foutVentas);
                        for(Venta vnt : ventas){
                            salida.writeObject(vnt);
                        }
                        //JOptionPane.showMessageDialog(null, "Ventas guardadas con éxito.");
                    }catch(FileNotFoundException e){
                        JOptionPane.showMessageDialog(null,"Error al abrir el archivo para escribir...\n"+ e.getMessage(),"Error de escritura",2);
                    }catch(IOException e){
                        JOptionPane.showMessageDialog(null, "Error de E/S\n" + e.getMessage(),"Error", 2);
                    }finally{
                        try{
                            if(foutVentas != null){
                                foutVentas.close();
                            }
                        }catch(IOException e){
                            JOptionPane.showMessageDialog(null,"Error al cerrar el archivo\n"+e.getMessage(),"Error de escritura", 2 );
                        }
                    }
                    break;
/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////                    
                default:
                    JOptionPane.showMessageDialog(null, "Entrada no válida.\nVerifique.", "Error de entrada",2);
                    break;
            }
            
        }while(op != 17);
    }
    
    public static int buscarIdDispositivo(ArrayList<Dispositivo> disp,String idDisp,int tipo){
        //Laptop = 1    Smartphone = 2
        
        int cont = 0;
        for(Dispositivo i : disp){
            if(idDisp.equals(i.getIdDispositivo())){
                if(tipo == 1){
                    if(i instanceof Laptop)
                        return cont;
                    else
                        return -2;
                }else if(tipo == 2){
                    if(i instanceof Smartphone)
                        return cont;
                    else
                        return -2;
                }
            }
            cont++;
        }
        
        return -1;
    }
    
    public static boolean verificaFecha(int diaP, int diaE, int mesP, int mesE, int anioP, int anioE){
        if(anioP<anioE)
            return true;
        else if(anioP==anioE && mesP<mesE)
            return true;
        else if(anioP==anioE && mesP==mesE && diaP<=diaE)
            return true;
        
        return false;
    }
    
    public static boolean mayorEdad(int d, int m, int a){
        if(a<2007){
            return true;
        }else if(a==2007 && m<10){
            return true;
        }else if(a==2007 && m==10 && d<=13)
            return true;
        
        return false;
    }
}