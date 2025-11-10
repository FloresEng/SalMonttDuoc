package model;

/**
 * Clase para definir la dirección de cada persona
 */

public class Direccion {

    private String calle;
    private String numero;
    private String comuna;

    //constructor con atributos
    public Direccion(String calle, String numero, String comuna){

        setCalle(calle);
        setNumero(numero);
        setComuna(comuna);
    }

    //métodos setter con validaciones para evitar que queden vacíos
    public void setCalle(String calle) {
        if (calle == null || calle.trim().isEmpty()){
            throw new IllegalArgumentException("Calle no puede estar vacía");
        }
        this.calle = calle.trim();
    }

    public void setNumero(String numero) {
        if (numero == null || numero.trim().isEmpty()){
            throw new IllegalArgumentException("Numero no puede estar vacío");
        }
        this.numero = numero.trim();
    }

    public void setComuna(String comuna) {
        if (comuna == null || comuna.trim().isEmpty()){
            throw new IllegalArgumentException("Comuna no puede estar vacía");
        }
        this.comuna = comuna.trim();
    }

    //getters para obtener acceso a los atributos privados
    public String getCalle(){
        return calle;
    }

    public String getNumero() {
        return numero;
    }

    public String getComuna() {
        return comuna;
    }

    @Override
    public String toString() {
        return calle +" "+numero+", "+comuna;
    }
}

