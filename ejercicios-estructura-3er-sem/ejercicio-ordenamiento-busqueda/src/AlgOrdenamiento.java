public class AlgOrdenamiento 
{
   int i,j,temp;
   public AlgOrdenamiento(){
       i=0;
       j=0;
       temp=0;
   }
    public void imprimir(int [] arreglo){
        int i,j,temp;
        for(i=0;i<arreglo.length;i++){
            System.out.println("["+arreglo[i]+"]"); 
        }
        System.out.println("");
    }
    
    //Metodo Burbuja, compara posicion con todas las posiciones On cuadrado
    public void burbuja(int [] arreglo){
        for(i=0;i<arreglo.length;i++){
            for(j=i;j<arreglo.length;j++){
                if (arreglo[i]>arreglo[j])
                {
                    temp=arreglo[i];
                    arreglo[i]=arreglo[j];
                    arreglo[j]=temp;
                }
            }
        }
    }

    // QuickSort, toma dos pivotes divide arreglo y se llama recursivamente
    public void quick(int [] arreglo, int primero, int ultimo){
        int i,j,pivote,aux;
        i=primero;
        j=ultimo;
        pivote=arreglo[(primero+ultimo)/2];
        do{
            while(arreglo[i]<pivote){
                i++;
            }
            while(arreglo[j]>pivote){
                j--;
            }
            //intercambio
            if(i<=j){
                aux=arreglo[i];
                arreglo[i]=arreglo[j];
                arreglo[j]=aux;
                i++;
                j--;
            }
            
        }while (i<=j);
        if(primero<j){
            quick(arreglo,primero,j);
        }
        if(i<ultimo){
            quick(arreglo,i,ultimo);
        }
    }
    //Metodo de intercalacion, unir dos arreglos ordenados
    public void intercalar (int[] arregloA, int[] arregloB){
      int i,j,k;
      int arregloC[] = new int [arregloA.length + arregloB.length];
      //repetir mientras A y B tengan elementos que comparar
      for (i=j=k=0; i<arregloA.length && j<arregloB.length;k++){
          if(arregloA[i] < arregloB[j]){
              arregloC[k] = arregloA[i];
              i++;
          }
          else
          {
              arregloC[k]=arregloB[j];
              j++;
          }
      }
      //Añadir los elementos sobrantes de A a C
      for(;i < arregloA.length;i++,k++){
          arregloC[k]=arregloA[i];
      }
      //Añadir los elementos sobrantes de B a C
      for(;j< arregloB.length; j++,k++){
          arregloC[k]=arregloB[j];
      }
        System.out.println(" Arreglo 3 Ordenado ");
        imprimir(arregloC);
        
    }// Fin intercalacion
    
    // Metodo de insercion, compara posicion con su posicion de atras
    public void insercion(int [] arreglo, int n){
        int i,j,aux;
        for(i=1;i<n;i++){
            aux=arreglo[i];
            j=i-1;
            while(j>= 0 && arreglo[j] > aux){
                arreglo[j+1] = arreglo[j];
                j--;
            }
            arreglo[j+1]= aux;
        }
        System.out.println(" Ordenado por insercion ");
        imprimir(arreglo);
    }

    // metodos de busqueda
    // metodo secuencial
    public boolean secuencialSearch(int [] arreglo, int numBuscar) {
        for (int i=0; i<arreglo.length; i++) {
            if (arreglo[i] == numBuscar) {
                return true;
            }
        }
        return false;
    }
    
    // metodo binario
    public boolean binarialSearch(int [] arreglo, int numBuscar) {
        int inicio = 0;
        int fin = arreglo.length -1;

        while (inicio <= fin) {
            int centro = (inicio + fin) / 2;

            if (arreglo[centro] == numBuscar) {
                return true;
            } else if (numBuscar < arreglo[centro]) {
                fin = centro - 1;
            } else {
                inicio = centro + 1;
            }
        }
        return false;
    }
}