package model;

/**
 * Clase que hereda características y atributos de la clase Persona
 * Empleado es una (is-a) Persona
 */

public class Empleado extends Persona {

    private String cargo;
    private int mesesTrabajando;

    //constructor con atributos
    public Empleado(String nombre, int edad, String calle, String numero, String comuna, String cargo, int mesesTrabajando) {
        //llamamos al constructor de la clase padre Persona
        super(nombre, edad, calle, numero, comuna);
        setCargo(cargo);
        setMesesTrabajando(mesesTrabajando);
    }

    public String getCargo() {
        return cargo;
    }

    public int getMesesTrabajando() {
        return mesesTrabajando;
    }

    //setter con validaciones
    public void setCargo(String cargo) {
        if (cargo == null || cargo.trim().isEmpty()){
            throw new IllegalArgumentException("Debe especificar cargo");
        }
        this.cargo = cargo.trim();
    }

    public void setMesesTrabajando(int mesesTrabajando) {
        if (mesesTrabajando < 0){
            throw new IllegalArgumentException("Meses de trabajo no puede ser menor a 0");
        }
        this.mesesTrabajando = mesesTrabajando;
    }

    @Override
    public String toString() {
        return "Empleado " +
                "\nNombre: "+getNombre()+
                "\nEdad: "+getEdad()+
                "\nCargo: " + cargo +
                "\nMeses Trabajando: " + mesesTrabajando
                +"\nDireccion: "+getDireccion();
    }
}
