package app;

/**
 * Main que ejecutará clases y métodos
 * se importa clase Empleado para utilizar sus clases y métodos
 */

import model.Empleado;

public class Main {

    public static void main (String[] args){

        /**
         * Al instanciar empleados, heredan características de su padre Persona
         * permitiendo asignarles nombre, edad, etc.
         * Persona, a su vez, crea una dirección única para cada uno de ellos.
         * Si desaparece el empleado (persona), su dirección también desaparece
         */

        Empleado empleado1 = new Empleado("Javier Flores", 28, "Colocolo", "3664", "Puerto Varas", "Ing. en Software", 7);
        Empleado empleado2 = new Empleado("Sebastián Valenzuela", 34, "Lautaro", "1527", "Puerto Montt", "Jefe Criadero", 18);
        Empleado empleado3 = new Empleado("Felipe Cabrera", 56, "Galvarino", "3387", "Puerto Varas", "Gerente de Operaciones", 36);

        System.out.println("");
        System.out.println("==== Departamento de Recursos Humanos ====");
        System.out.println("");
        System.out.println("Información de personal:");
        System.out.println("");
        System.out.println(empleado1);
        System.out.println("---------------------------------------");
        System.out.println(empleado2);
        System.out.println("---------------------------------------");
        System.out.println(empleado3);
        System.out.println("---------------------------------------");

    }
}