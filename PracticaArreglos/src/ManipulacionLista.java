public class ManipulacionLista {

    public static void main(String[] args) {
        int[] coleccion = {5, 12, 7, 20, 33, 8, 15, 27, 40, 3};

        System.out.println("--- Arreglo inicial ---");
        verContenido(coleccion);

        voltearOrden(coleccion);

        System.out.println("\n--- Arreglo al reves ---");
        verContenido(coleccion);

        System.out.println("\n--- Busquedas ---");
        int sitioVeinte = localizarDato(coleccion, 20);
        if (sitioVeinte != -1) {
            System.out.println("El 20 quedo en la posicion " + sitioVeinte);
        } else {
            System.out.println("El 20 no esta en el arreglo (" + sitioVeinte + ")");
        }

        int sitioNoventa = localizarDato(coleccion, 99);
        if (sitioNoventa != -1) {
            System.out.println("El 99 quedo en la posicion " + sitioNoventa);
        } else {
            System.out.println("El 99 no esta en el arreglo (" + sitioNoventa + ")");
        }
    }

    public static void verContenido(int[] bloque) {
        for (int k = 0; k < bloque.length; k++) {
            System.out.print(bloque[k]);
            if (k < bloque.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }

    public static void voltearOrden(int[] bloque) {
        int puntaIzq = 0;
        int puntaDer = bloque.length - 1;
        int respaldo;

        while (puntaIzq < puntaDer) {
            respaldo = bloque[puntaIzq];
            bloque[puntaIzq] = bloque[puntaDer];
            bloque[puntaDer] = respaldo;

            puntaIzq++;
            puntaDer--;
        }
    }

    public static int localizarDato(int[] bloque, int objetivo) {
        int m = 0;
        while (m < bloque.length) {
            if (bloque[m] == objetivo) {
                return m + 1;
            }
            m++;
        }
        return -1;
    }
}