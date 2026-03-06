package es.iesjoseplanes.ed1dawdist.tarea4;

/**
 * Clase que representa a un gato dentro del sistema.
 * La clase Gato hereda de Mamifero y añade el atributo
 * que indica el número de pelos que tiene el animal.
 */
public class Gato extends Mamifero {

    /**
     * Número de pelos del gato.
     */
    private int pelos;

    /**
     * Constructor de la clase Gato.
     * Permite crear un objeto gato indicando su nombre y número de pelos.
     *
     * @param pelos número de pelos del gato
     * @param nombre nombre del gato
     */
    public Gato(int pelos, String nombre) {
        super(nombre);
        this.pelos = pelos;
    }

    /**
     * Método sobrescrito que describe cómo duerme un gato.
     * Muestra un mensaje indicando que los gatos pasan gran parte
     * del tiempo durmiendo.
     */
    @Override
    void dormir() {
        System.out.println("El gato se pasa todo el día durmiendo");
    }

    /**
     * Método que representa el sonido característico de los gatos.
     * Muestra un mensaje indicando que el gato maúlla.
     */
    void maullar() {
        System.out.println("Es lo que hacen los gatos");
    }

    /**
     * Método sobrescrito que representa la relación del gato con otro animal.
     *
     * @param p animal con el que el gato se relaciona
     */
    @Override
    void relacionar(Animal p) {
        System.out.println("Con el gato: " + p.getNombre());
    }

    /**
     * Devuelve el número de pelos del gato.
     *
     * @return número de pelos
     */
    public int getPelos() {
        return pelos;
    }

    /**
     * Modifica el número de pelos del gato.
     *
     * @param pelos nuevo número de pelos
     */
    public void setPelos(int pelos) {
        this.pelos = pelos;
    }

}
