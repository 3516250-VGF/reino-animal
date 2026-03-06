package es.iesjoseplanes.ed1dawdist.tarea4;

/**
 * Clase principal del programa.
 * Contiene el método main desde el cual se ejecuta la aplicación.
 * En esta clase se crean distintos objetos de tipo Animal y sus
 * subclases (Mamifero, Perro y Gato) para demostrar el uso de
 * herencia, polimorfismo y casting en Java.
 */
public class Principal {

    /**
     * Método principal del programa.
     * En él se crean diferentes objetos de las clases del sistema
     * y se almacenan en un array de tipo Animal para comprobar
     * su comportamiento mediante el uso de instanceof y casting.
     *
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {

        /*
        Esquema de clases de reino-animal        
                      Animal
                        |
                        |
                    Mamifero
                    /       \
                   /         \        
              Perro          Gato
        */

        Animal animal = new Animal("uno");

        Mamifero mamifero = new Mamifero("dos");

        Perro toby = new Perro("tres");

        Gato isidoro = new Gato(5,"cuatro");
        isidoro.setPelos(4);

        animal = isidoro;

        Gato g;
        g = (Gato) animal;
        System.out.println("pelos de gato: " + g.getPelos());

        Animal array[] = new Animal[4];

        array[0] = animal;
        array[1] = mamifero;
        array[2] = toby;
        array[3] = isidoro;

        for (int i = 0; i < array.length; i++) {
            if (array[i] instanceof Perro) {
                System.out.println("El objeto " + i + " es un perro");

                Perro p = (Perro) array[i];
                p.ladrar();
            }

            if (array[i] instanceof Gato) {
                System.out.println("El objeto " + i + " es un gato");

                Gato anigato = (Gato) array[i];
                anigato.maullar();
            }
        }

    }
}
