package model;

/**
 * Clase que represanta la composición
 * clase Persona tiene una (has-a) Dirección
 */
public class Persona {

    private String nombre;
    private int edad;

    //composición
    private Direccion direccion;

    //contructor con atributos
    public Persona(String nombre, int edad, String calle, String numero, String comuna){

        setNombre(nombre);
        setEdad(edad);
        //se crea el objeto Dirección dentro de Persona, si deja de existir persona, deja de existir su dirección
        this.direccion = new Direccion(calle, numero, comuna);
    }
    //setters con validación para que no queden vacíos
    public void setNombre(String nombre){
        if (nombre == null || nombre.trim().isEmpty()){
            throw new IllegalArgumentException("Nombre no puede estar vacío");
        }
        this.nombre = nombre.trim();
    }

    public void setEdad(int edad){
        if (edad <=0){
            throw new IllegalArgumentException("Edad debe ser un entero positivo");
        }
        this.edad = edad;
    }
    public void setDireccion(Direccion direccion) {
        if (direccion == null || direccion.getCalle().isEmpty() || getDireccion().getNumero().isEmpty() || direccion.getComuna().isEmpty()){
            throw new IllegalArgumentException("Dirección no puede estar vacía");
        }
        this.direccion = direccion;
    }
    //getters
    public String getNombre(){
        return nombre;
    }

    public int getEdad() {
        return edad;
    }
    public Direccion getDireccion() {
        return direccion;
    }

    @Override
    public String toString() {
        return "Persona: " +
                "\nNombre: " + nombre +
                "\nEdad: " + edad +
                "\nDireccion: " + direccion;
    }
}
