public class Main {

    public static void main(String[] args) {

        // Crear instancia del grafo
        Grafo grafo = new Grafo();


        // ===============================
        // Construcción del grafo
        //
        // Cada ruta representa:
        // Ciudad origen,
        // ciudad destino,
        // y distancia.
        // ===============================
        grafo.agregarRuta("A","B", 5);
        grafo.agregarRuta("B","C", 4);
        grafo.agregarRuta("C","D", 8);
        grafo.agregarRuta("D","C", 8);
        grafo.agregarRuta("D","E", 6);
        grafo.agregarRuta("A","D", 5);
        grafo.agregarRuta("C","E", 2);
        grafo.agregarRuta("E","B", 3);
        grafo.agregarRuta("A","E", 7);


        // ===============================
        // Output #1
        // Distancia de la ruta:
        // A -> B -> C
        // ===============================
        imprimirResultado(
                1,
                grafo.calcularDistanciaDeLaRuta(
                        new String[]{"A","B","C"}
                )
        );


        // ===============================
        // Output #2
        // Distancia de la ruta:
        // A -> D
        // ===============================
        imprimirResultado(
                2,
                grafo.calcularDistanciaDeLaRuta(
                        new String[]{"A","D"}
                )
        );


        // ===============================
        // Output #3
        // Distancia de la ruta:
        // A -> D -> C
        // ===============================
        imprimirResultado(
                3,
                grafo.calcularDistanciaDeLaRuta(
                        new String[]{"A","D","C"}
                )
        );


        // ===============================
        // Output #4
        // Distancia de la ruta:
        // A -> E -> B -> C -> D
        // ===============================
        imprimirResultado(
                4,
                grafo.calcularDistanciaDeLaRuta(
                        new String[]{"A","E","B","C","D"}
                )
        );


        // ===============================
        // Output #5
        // Distancia de la ruta:
        // A -> E -> D
        // ===============================
        imprimirResultado(
                5,
                grafo.calcularDistanciaDeLaRuta(
                        new String[]{"A","E","D"}
                )
        );


        // ===============================
        // Output #6
        // Número de viajes desde C hasta C
        // con máximo 3 paradas
        // ===============================
        imprimirResultado(
                6,
                grafo.contarViajesMaxParadas("C", "C", 3)
        );


        // ===============================
        // Output #7
        // Número de viajes desde A hasta C
        // con exactamente 4 paradas
        // ===============================
        imprimirResultado(
                7,
                grafo.contarViajesExactos("A", "C", 4)
        );


        // ===============================
        // Output #8
        // Ruta más corta desde
        // A hasta C
        // ===============================
        imprimirResultado(
                8,
                grafo.rutaMasCorta("A", "C")
        );


        // ===============================
        // Output #9
        // Ruta más corta desde
        // B hasta B (ciclo)
        // ===============================
        imprimirResultado(
                9,
                grafo.rutaMasCortaCiclo("B", "B")
        );


        // ===============================
        // Output #10
        // Número de rutas diferentes
        // desde C hasta C con una
        // distancia menor a 30
        // ===============================
        imprimirResultado(
                10,
                grafo.contarRutasPorDistancia("C", "C", 30)
        );
    }


    // ===============================
    // Metodo auxiliar para mostrar
    // resultados en consola
    //
    // Si la ruta no existe,
    // muestra:
    // "NO SUCH ROUTE"
    // ===============================
    public static void imprimirResultado(int salidaNumero,
                                         int resultado) {

        if (resultado == -1){

            System.out.println(
                    "Output #" +
                            salidaNumero +
                            ": NO SUCH ROUTE"
            );
        }
        else {

            System.out.println(
                    "Output #" +
                            salidaNumero +
                            ": " +
                            resultado
            );
        }
    }
}