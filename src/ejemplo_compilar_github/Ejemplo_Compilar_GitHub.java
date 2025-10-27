
package ejemplo_compilar_github;

import entidades.Persona;


public class Ejemplo_Compilar_GitHub {


    public static void main(String[] args) {
        // Crear objetos Persona
        Persona p1 = new Persona("Ana", 30);
        Persona p2 = new Persona("Carlos", 25);
        
        // Usar y mostrar los resultados
        System.out.println("--- PRUEBA DE CLASE PERSONA ---");
        System.out.println(p1.saludar());
        System.out.println(p2.getNombre() + " fue creado con exito.");
        System.out.println("--------------------------------");
    }
    
}
