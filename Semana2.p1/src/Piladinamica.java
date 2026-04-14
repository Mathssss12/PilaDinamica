public class Piladinamica {
    // 'top' es nuestro indicador de cuál es la caja de hasta arriba
    private Nodo top;

    /** Constructor: Al inicio, la pila no tiene nada */
    public Piladinamica() {
        this.top = null;
    }

    // Método para saber si la pila está vacía
    public boolean estaVacia(){
        return top == null;
    }

    // PUSH: Meter un elemento a la pila
    public void push(char dato){
        Nodo nuevo = new Nodo(dato); // Creamos la nueva caja con la letra
        nuevo.siguiente = top;       // La conectamos a la que antes era la de arriba
        top = nuevo;                 // Actualizamos 'top' a esta nueva caja
    }

    // POP: Sacar el elemento de hasta arriba
    public char pop(){
        if (estaVacia()){
            throw new RuntimeException("UnderFlow: La pila está vacía.");
        }
        char valor = top.dato;   // Rescatamos la letra antes de borrar la caja
        top = top.siguiente;     // Bajamos 'top' a la siguiente caja
        return valor;            // Devolvemos la letra rescatada
    }

    // PEEK: Solo mirar el elemento de arriba sin sacarlo
    public char peek(){
        if (estaVacia()){
            throw new RuntimeException("UnderFlow: La pila está vacía.");
        }
        return top.dato; // Solo leemos la letra, no movemos 'top'
    }
}