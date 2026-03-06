package es.iesjoseplanes.ed1dawdist.tarea4;

/**
 * Clase que representa a un perro.
 * Hereda de la clase Mamifero y define comportamientos
 * característicos de este animal como ladrar o gruñir.
 */
public class Perro extends Mamifero {

    /**
     * Constructor de la clase Perro.
     * Permite crear un perro indicando su nombre.
     *
     * @param nombre nombre del perro
     */
    public Perro(String nombre) {
        super(nombre);
    }

    /**
     * Método sobrescrito que describe el comportamiento
     * de descanso de un perro.
     */
    @Override
    void dormir() {
        System.out.println("El perro debe dormir en funcion del ejercicio que realiza");
    }

    /**
     * Método que representa el ladrido del perro.
     * Muestra un mensaje indicando que el ladrido puede
     * servir como función de vigilancia o aviso.
     */
    void ladrar() {
        System.out.println("Es una labor social de guarda");
    }

    /**
     * Método que representa el gruñido del perro.
     * Describe el sonido característico que emiten
     * cuando muestran advertencia o defensa.
     */
    void gruñir() {
        System.out.println("Es un sonido ronco y sostenido");
    }

    /**
     * Método sobrescrito que representa la relación
     * de un perro con otro animal.
     *
     * @param p animal con el que el perro se relaciona
     */
    @Override
    void relacionar(Animal p) {
        System.out.println("Con el perro: " + p.getNombre());
    }

}
