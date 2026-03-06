package es.iesjoseplanes.ed1dawdist.tarea4;

/**
 * Clase que representa a un mamífero.
 * Hereda de la clase Animal y define comportamientos
 * propios de los mamíferos, como su tipo de reproducción
 * y la forma en que se relacionan con otros animales.
 */
public class Mamifero extends Animal {

    /**
     * Constructor de la clase Mamifero.
     * Permite crear un mamífero indicando su nombre.
     *
     * @param nombre nombre del mamífero
     */
    public Mamifero(String nombre) {
        super(nombre);
    }

    /**
     * Método sobrescrito que describe el tipo de reproducción
     * de los mamíferos.
     */
    @Override
    void reproducir() {
        System.out.println("La reproduccion es vivípara");
    }

    /**
     * Método sobrescrito que representa la relación de un mamífero
     * con otro animal.
     *
     * @param m animal con el que se relaciona el mamífero
     */
    @Override
    void relacionar(Animal m) {
        System.out.println("Con el mamifero: " + m.getNombre());
    }
}