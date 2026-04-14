public class Nodo {
    // 1. Lo que guarda la caja
    char dato;
    // 2. La flecha que conecta esta caja con la de abajo
    Nodo siguiente;

    /** Constructor vacío */
    public Nodo() {
    }

    /** Constructor que usamos para guardar una letra nueva */
    public Nodo(char dato){
        this.dato = dato;       // Guardamos la letra ingresada
        this.siguiente = null;  // Al nacer, la caja no apunta a nada
    }
}