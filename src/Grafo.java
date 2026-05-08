import java.util.ArrayList;
import java.util.HashMap;

public class Grafo {

    // ===============================
    // GRAFO REPRESENTADO COMO
    // LISTA DE ADYACENCIA
    //
    // Estructura utilizada:
    // HashMap + ArrayList
    //
    // Cada ciudad almacena las rutas
    // salientes hacia otras ciudades.
    // ===============================
    HashMap<String, ArrayList<Ruta>> rutas = new HashMap<>();


    // ===============================
    // Agregar rutas al grafo
    //
    // Estructura utilizada:
    // HashMap + ArrayList
    //
    // Lógica:
    // Agrega conexiones dirigidas
    // entre ciudades.
    // ===============================
    public void agregarRuta(String inicio, String destino, int distancia){

        // Si la ciudad no existe en el mapa, crear lista
        rutas.putIfAbsent(inicio, new ArrayList<>());

        // Agregar la nueva ruta
        rutas.get(inicio).add(new Ruta(destino, distancia));
    }


    // ===============================
    // Calcular distancia de una ruta
    //
    // Algoritmo:
    // Recorrido secuencial
    //
    // Lógica:
    // Recorre ciudad por ciudad
    // verificando si existe conexión
    // entre ellas.
    // ===============================
    public int calcularDistanciaDeLaRuta(String[] path) {

        int distanciaTotal = 0;

        // Recorrer ciudad por ciudad
        for (int i = 0; i < path.length - 1; i++) {

            String ciudadActual = path[i];
            String siguienteCiudad = path[i + 1];

            boolean rutaExiste = false;

            // Buscar rutas que salen desde la ciudad actual
            for (Ruta ruta : rutas.get(ciudadActual)) {

                // Verificar conexión hacia la siguiente ciudad
                if(ruta.destino.equals(siguienteCiudad)) {

                    distanciaTotal += ruta.distancia;
                    rutaExiste = true;
                    break;
                }
            }

            // Si no existe conexión
            if (!rutaExiste) {
                return -1;
            }
        }

        return distanciaTotal;
    }


    // ===============================
    // Contar viajes con máximo
    // número de paradas
    //
    // Algoritmo:
    // DFS (Depth First Search)
    //
    // Técnica:
    // Recursividad + Backtracking
    //
    // Lógica:
    // Explora todos los caminos
    // posibles mientras no exceda
    // el número máximo de paradas.
    // ===============================
    public int contarViajesMaxParadas(String inicio,
                                      String destino,
                                      int maxParadas) {

        return dfsMaxParadas(inicio, destino, 0, maxParadas);
    }


    // ===============================
    // DFS recursivo para máximo
    // número de paradas
    // ===============================
    private int dfsMaxParadas(String actual,
                              String destino,
                              int paradas,
                              int maxParadas) {

        int contador = 0;

        // Si excede el máximo, detener
        if (paradas > maxParadas) {
            return 0;
        }

        // Si llegamos al destino y no es la ciudad inicial
        if (paradas > 0 && actual.equals(destino)) {
            contador++;
        }

        // Explorar rutas posibles
        if (rutas.containsKey(actual)) {

            for (Ruta ruta : rutas.get(actual)) {

                contador += dfsMaxParadas(
                        ruta.destino,
                        destino,
                        paradas + 1,
                        maxParadas
                );
            }
        }

        return contador;
    }


    // ===============================
    // Contar viajes con exactamente
    // N paradas
    //
    // Algoritmo:
    // DFS (Depth First Search)
    //
    // Técnica:
    // Recursividad + Backtracking
    //
    // Lógica:
    // Explora todos los caminos
    // posibles y cuenta únicamente
    // los que tienen exactamente
    // el número indicado de paradas.
    // ===============================
    public int contarViajesExactos(String inicio,
                                   String destino,
                                   int paradasExactas) {

        return dfsExacto(inicio, destino, 0, paradasExactas);
    }


    // ===============================
    // DFS recursivo para contar
    // viajes exactos
    // ===============================
    private int dfsExacto(String actual,
                          String destino,
                          int paradas,
                          int paradasExactas) {

        int contador = 0;

        // Si se pasa del número de paradas
        if (paradas > paradasExactas) {
            return 0;
        }

        // Si llegó al destino con EXACTAMENTE las paradas requeridas
        if (paradas == paradasExactas && actual.equals(destino)) {
            return 1;
        }

        // Explorar rutas posibles
        if (rutas.containsKey(actual)) {

            for (Ruta ruta : rutas.get(actual)) {

                contador += dfsExacto(
                        ruta.destino,
                        destino,
                        paradas + 1,
                        paradasExactas
                );
            }
        }

        return contador;
    }


    // ===============================
    // Ruta más corta entre
    // dos ciudades
    //
    // Algoritmo:
    // DFS + comparación de mínimos
    //
    // Técnica:
    // Recursividad + Backtracking
    //
    // Lógica:
    // Explora todas las rutas
    // posibles y conserva la
    // menor distancia encontrada.
    // ===============================
    public int rutaMasCorta(String inicio, String destino) {

        return dfsRutaMasCorta(
                inicio,
                destino,
                0,
                Integer.MAX_VALUE
        );
    }


    // ===============================
    // DFS recursivo para buscar
    // la ruta más corta
    // ===============================
    private int dfsRutaMasCorta(String actual,
                                String destino,
                                int distanciaActual,
                                int distanciaMinima) {

        // Si llegamos al destino
        if (distanciaActual > 0 && actual.equals(destino)) {
            return distanciaActual;
        }

        // Si la ciudad no tiene rutas salientes
        if (!rutas.containsKey(actual)) {
            return distanciaMinima;
        }

        // Explorar rutas posibles
        for (Ruta ruta : rutas.get(actual)) {

            int nuevaDistancia = dfsRutaMasCorta(
                    ruta.destino,
                    destino,
                    distanciaActual + ruta.distancia,
                    distanciaMinima
            );

            // Mantener la menor distancia encontrada
            distanciaMinima = Math.min(
                    distanciaMinima,
                    nuevaDistancia
            );
        }

        return distanciaMinima;
    }


    // ===============================
    // Ruta más corta que inicia
    // y termina en la misma ciudad
    //
    // Algoritmo:
    // DFS para búsqueda de ciclos
    //
    // Técnica:
    // Recursividad + Backtracking
    //
    // Lógica:
    // Busca el ciclo con menor
    // distancia regresando al nodo
    // inicial.
    // ===============================
    public int rutaMasCortaCiclo(String inicio, String destino) {

        return dfsRutaMasCortaCiclo(
                inicio,
                destino,
                0,
                Integer.MAX_VALUE,
                0
        );
    }


    // ===============================
    // DFS recursivo para ciclos
    // ===============================
    private int dfsRutaMasCortaCiclo(String actual,
                                     String destino,
                                     int distanciaActual,
                                     int distanciaMinima,
                                     int paradas) {

        // Evitar ciclos infinitos
        if (paradas > 10) {
            return distanciaMinima;
        }

        // Poda:
        // Si ya es peor que la mejor ruta encontrada
        if (distanciaActual >= distanciaMinima) {
            return distanciaMinima;
        }

        // Si volvió al destino después de al menos una parada
        if (paradas > 0 && actual.equals(destino)) {
            return distanciaActual;
        }

        // Si no tiene rutas
        if (!rutas.containsKey(actual)) {
            return distanciaMinima;
        }

        // Explorar rutas posibles
        for (Ruta ruta : rutas.get(actual)) {

            int nuevaDistancia = dfsRutaMasCortaCiclo(
                    ruta.destino,
                    destino,
                    distanciaActual + ruta.distancia,
                    distanciaMinima,
                    paradas + 1
            );

            // Mantener menor distancia encontrada
            distanciaMinima = Math.min(
                    distanciaMinima,
                    nuevaDistancia
            );
        }

        return distanciaMinima;
    }


    // ===============================
    // Contar rutas con distancia
    // menor a un valor límite
    //
    // Algoritmo:
    // DFS (Depth First Search)
    //
    // Técnica:
    // Recursividad + Backtracking
    //
    // Lógica:
    // Explora todas las rutas
    // posibles mientras la distancia
    // acumulada sea menor al límite.
    // ===============================
    public int contarRutasPorDistancia(String inicio,
                                       String destino,
                                       int distanciaMaxima) {

        return dfsDistancia(
                inicio,
                destino,
                0,
                distanciaMaxima
        );
    }


    // ===============================
    // DFS recursivo para rutas
    // con límite de distancia
    // ===============================
    private int dfsDistancia(String actual,
                             String destino,
                             int distanciaActual,
                             int distanciaMaxima) {

        int contador = 0;

        // Si la distancia ya no es válida
        if (distanciaActual >= distanciaMaxima) {
            return 0;
        }

        // Si volvió al destino y ya recorrió al menos una ruta
        if (distanciaActual > 0 && actual.equals(destino)) {
            contador++;
        }

        // Explorar rutas posibles
        if (rutas.containsKey(actual)) {

            for (Ruta ruta : rutas.get(actual)) {

                contador += dfsDistancia(
                        ruta.destino,
                        destino,
                        distanciaActual + ruta.distancia,
                        distanciaMaxima
                );
            }
        }

        return contador;
    }
}