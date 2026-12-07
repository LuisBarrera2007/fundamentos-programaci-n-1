package bot;
public class LogicaBot {


    String[] nombres = new String[30];
    double[] precios = new double[30];
    int[] existencias = new int[30];
    int cuantosHay = 0;


    boolean botActivo = false;
    int turno = 0;


    String tempArticulo = "";
    double tempCosto = 0;
    int indiceVenta = -1;

    public String responder(String entrada) {
        entrada = entrada.trim();


        if (entrada.equalsIgnoreCase("hola")) {
            botActivo = true;
            turno = 0;
            return "Que onda! Bienvenido al inventario:\n" + listaOpciones();
        }


        if (!botActivo) {
            return "";
        }


        if (entrada.equalsIgnoreCase("menu")) {
            turno = 0;
            return "Menu principal:\n" + listaOpciones();
        }


        if (entrada.equalsIgnoreCase("cancelar")) {
            turno = 0;
            return "Accion cancelada.\n" + listaOpciones();
        }


        if (turno == 0) {
            switch (entrada) {
                case "1":
                    if (cuantosHay >= 30) {
                        return "Ya se llenaron los 30 espacios disponibles.\n" + listaOpciones();
                    }
                    turno = 1;
                    return "Dime el nombre del producto:";

                case "2":
                    return redactarInventario() + "\n" + listaOpciones();

                case "3":
                    turno = 4;
                    return "Cual producto quieres buscar?";

                case "4":
                    turno = 5;
                    return "Que producto vas a vender?";

                case "5":
                    return redactarCorte() + "\n" + listaOpciones();

                case "6":
                    botActivo = false;
                    turno = 0;
                    return "Listo, nos vemos. Escribe hola cuando me vuelvas a ocupar.";

                default:
                    return "No reconozco esa opcion, pon un numero del 1 al 6.\n" + listaOpciones();
            }
        }


        if (turno == 1) {
            tempArticulo = entrada;
            turno = 2;
            return "Que precio tiene?";
        }


        if (turno == 2) {
            double valor = Double.parseDouble(entrada);
            if (valor <= 0) {
                return "El precio tiene que ser mayor a 0, ponlo otra vez:";
            }
            tempCosto = valor;
            turno = 3;
            return "Cuantas piezas entraron?";
        }


        if (turno == 3) {
            int stock = Integer.parseInt(entrada);
            if (stock < 0) {
                return "No se permiten existencias negativas, intenta de nuevo:";
            }
            nombres[cuantosHay] = tempArticulo;
            precios[cuantosHay] = tempCosto;
            existencias[cuantosHay] = stock;
            cuantosHay++;
            turno = 0;
            return "Registrado con exito.\n" + listaOpciones();
        }


        if (turno == 4) {
            int hallado = ubicarArticulo(entrada);
            turno = 0;
            if (hallado == -1) {
                return "Ese producto no esta registrado.\n" + listaOpciones();
            }
            return nombres[hallado] + " -> $" + precios[hallado] + " | Quedan: " + existencias[hallado] + "\n" + listaOpciones();
        }


        if (turno == 5) {
            indiceVenta = ubicarArticulo(entrada);
            if (indiceVenta == -1) {
                turno = 0;
                return "Ese producto no esta registrado.\n" + listaOpciones();
            }
            turno = 6;
            return "Cuantas piezas se van a vender?";
        }


        if (turno == 6) {
            int pedido = Integer.parseInt(entrada);
            turno = 0;
            if (pedido > existencias[indiceVenta]) {
                return "No alcanza el inventario, solo quedan " + existencias[indiceVenta] + " piezas. No se hizo la venta.\n" + listaOpciones();
            }
            existencias[indiceVenta] = existencias[indiceVenta] - pedido;
            return "Venta realizada. Ahora quedan " + existencias[indiceVenta] + " piezas.\n" + listaOpciones();
        }

        return listaOpciones();
    }


    public int ubicarArticulo(String buscado) {
        int k = 0;
        while (k < cuantosHay) {
            if (nombres[k].equalsIgnoreCase(buscado)) {
                return k;
            }
            k++;
        }
        return -1;
    }


    public String redactarInventario() {
        if (cuantosHay == 0) {
            return "El inventario esta vacio.";
        }
        String listado = "Lista de productos:\n";
        int k = 0;
        while (k < cuantosHay) {
            listado += (k + 1) + ") " + nombres[k] + " - $" + precios[k] + " (" + existencias[k] + " pzas)\n";
            k++;
        }
        return listado;
    }


    public String redactarCorte() {
        if (cuantosHay == 0) {
            return "No hay productos para calcular el reporte.";
        }
        double sumaDinero = 0;
        int lugarCaro = 0;
        int k = 0;

        while (k < cuantosHay) {
            sumaDinero += precios[k] * existencias[k];
            if (precios[k] > precios[lugarCaro]) {
                lugarCaro = k;
            }
            k++;
        }
        return "Valor total del inventario: $" + sumaDinero + "\nProducto mas caro: " + nombres[lugarCaro] + " ($" + precios[lugarCaro] + ")";
    }


    public String listaOpciones() {
        return "1. Agregar producto\n2. Mostrar inventario\n3. Buscar producto\n4. Vender\n5. Reporte\n6. Salir";
    }
}