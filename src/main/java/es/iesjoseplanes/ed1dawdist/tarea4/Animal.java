package es.iesjoseplanes.ed1dawdist.tarea4;

/**
 * Clase que representa un animal del sistema.
 * Contiene el nombre del animal y métodos básicos asociados.
 */

public class Animal {
/**
 * Nombre del animal.
 */
    private String nombre;

    /**
 * Constructor de la clase Animal.
 * @param nombre nombre del animal
 */
    public Animal(String nombre) {
        this.nombre = nombre;
    }
/**
 * Método que representa la acción de comer de un animal.
 * Muestra un mensaje indicando que los animales necesitan alimentarse
 * diariamente para poder sobrevivir.
 */
    void comer() {
        System.out.println("Necesita comer diariamente para sobrevivir");
    }
/**
 * Método que representa la acción de dormir de un animal.
 * Muestra un mensaje indicando que el descanso es necesario para recuperar energía.
 */
    void dormir() {
        System.out.println("Dormir es indispensable para descansar");
    }
/**
 * Método que representa la capacidad de reproducción de los seres vivos.
 * Muestra un mensaje indicando la función reproductiva de los animales.
 */
    void reproducir() {
        System.out.println("Originar nuevos seres vivos");
    }
/**
 * Método que representa la relación entre animales.
 * Recibe otro objeto de tipo Animal y muestra su nombre.
 *
 * @param a animal con el que se establece la relación
 */
    void relacionar(Animal a) {
        System.out.println("Con el animal: " + a.getNombre());
    }
/**
 * Devuelve una representación en texto del animal.
 * @return información del animal en formato texto
 */
    String ToString() {
        return this.nombre;
    }
/**
 * Devuelve el nombre del animal.
 * @return nombre del animal
 */
    public String getNombre() {
        return nombre;
    }
/**
 * Modifica el nombre del animal.
 * @param nombre nuevo nombre del animal
 */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
