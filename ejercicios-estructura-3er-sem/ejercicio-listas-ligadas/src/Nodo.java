class Nodo {
    public int dato;
    public Nodo siguiente;

    public Nodo(int d){
        dato = d;
        siguiente = null;
    }
    // constructor para insertar al inicio
    public Nodo(int d, Nodo n){
        dato = d;
        siguiente = n;
    }
}