// ===============================
// Clase Ruta
//
// Representa una conexión
// entre dos ciudades dentro
// del grafo.
//
// Cada ruta contiene:
// - Ciudad destino
// - Distancia hacia esa ciudad
// ===============================
public class Ruta {

    // Ciudad destino de la ruta
    String destino;

    // Distancia de la ruta
    int distancia;


    // ===============================
    // Constructor de la clase Ruta
    //
    // Inicializa el destino
    // y la distancia de la conexión
    // ===============================
    public Ruta(String destino, int distancia) {

        this.destino = destino;
        this.distancia = distancia;
    }
}