
package entidades;


public class Persona {
    private String nombre;
    private int edad;

    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public String saludar() {
        return "Hola, mi nombre es " + this.nombre + " y tengo " + this.edad + " años.";
    }

    public String getNombre() {
        return nombre;
    }
    
}
