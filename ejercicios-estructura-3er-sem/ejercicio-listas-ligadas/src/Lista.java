class Lista {
    Nodo inicio, fin;
    public Lista(){
        inicio=null;
        fin=null;
    }
    //Metodo para saber si esta vacia
    public boolean Vacia(){
        if(inicio==null)
            return true;
        else
            return false;
    }
    // Metodo para agregar un nodo a la lista
    public void Insertar(int dato){
        if(!Vacia()){
            fin.siguiente=new Nodo(dato);
            fin= fin.siguiente;
        }
        else{
            inicio = new Nodo(dato);
            fin = inicio;
        }
    }
    //Metodo de impresion 
    public void Imprimir(){
        Nodo recorrer = inicio;
        while (recorrer !=null){
            System.out.println("["+recorrer.dato+"]->");
            recorrer = recorrer.siguiente;
        }
        System.out.println("");
    }
    // Metodo buscar
    public boolean Buscar(int elemento){
        Nodo temp = inicio;
        while(temp != null && temp.dato !=elemento)
            temp = temp.siguiente;
        return temp != null;
    }
    //metodo eliminar al final 
    public int Eliminar(){
        int elemento = fin.dato;
        if (inicio == fin)
        {
            inicio = null;
            fin = null;
        }
        else{
            Nodo temp = inicio;
        while(temp.siguiente != fin){
            temp = temp.siguiente;
        }
        fin= temp;
        fin.siguiente=null;
        }
        return elemento;
    }
    // Metodo para agregar al inicio
    public void InsertarInicio(int dato){
        inicio = new Nodo(dato,inicio);
        if( fin == null)
            fin=inicio;
    }
   // complementa lo que sigue
   // metodo para eliminar al inicio
    public void EliminarInicio(){
        int elemento;
        if(inicio == null)
            System.out.println(" No hay nodos en la lista ");
        else{
            if(inicio == fin){
                elemento = inicio.dato;
                inicio = null;
                fin = null;
            }
            else{
                elemento = inicio.dato;
                inicio=inicio.siguiente;
            }
            System.out.println(" El valor eleminado es  "+elemento);
        }
    }
}