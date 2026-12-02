import java.util.Scanner;
public class ProgramaOrdenar 
{
    public static void main(String[] args){
            AlgOrdenamiento ordenar = new AlgOrdenamiento();
            Scanner leer = new Scanner(System.in);
            int i,op,tam, tam2, num, arr;
            System.out.println(" Tamaño del arreglo 1? ");
            tam=leer.nextInt();
            System.out.println(" Tamaño del arreglo 2? ");
            tam2=leer.nextInt();
            int[] v1= new int[tam];
            int[] v2= new int[tam2];
            int[] actual = v1;
            do{
                System.out.println(" 1.- Llenar 2.- OrdenarBurbuja 3.- Ordenar Quick Sort 4.- Intercalacion 5.- Insercion");
                System.out.println(" 6.- Busqueda Secuencial 7.- Busqueda Binaria 8.- Imprimir 9.- Salir");
                op=leer.nextInt();
                if(op>=1 && op<=8 && op!=4){
                    System.out.println(" ¿Con cual arreglo trabajar? (1 o 2) ");
                    arr=leer.nextInt();
                    if(arr==2){
                        actual=v2;
                    }else{
                        actual=v1;
                    }
                }
                switch(op){
                    case 1: //llenar un arreglo
                        for(i=0;i<actual.length;i++){
                            System.out.println(" Teclea un num para la posicion "+i+" ");
                            actual[i]=leer.nextInt();
                        }
                        break;
                    case 2:
                        System.out.println(" Arreglo Original ");
                        ordenar.imprimir(actual);
                        ordenar.burbuja(actual);
                        System.out.println(" Ordenado por burbuja ");
                        ordenar.imprimir(actual);
                        break;
                    case 3:
                        System.out.println(" Arreglo Original ");
                        ordenar.imprimir(actual);
                        ordenar.quick(actual,0,actual.length-1);
                        System.out.println(" Ordenado por Quick Sort ");
                        ordenar.imprimir(actual);
                        break;
                    case 4: // Interseccion
                        System.out.println(" 1.- Llenar arreglos nuevos  2.- Usar los arreglos actuales ");
                        if(leer.nextInt()==1){
                            for(i=0;i<v1.length;i++){ //llenado de vector 1 
                                System.out.println(" Teclea un numero para la posicion "+i+" ");
                                v1[i]=leer.nextInt();
                            }
                            for(i=0;i<v2.length;i++){ //llenado de vector 2
                                System.out.println(" Teclea un numero para la posicion "+i+" ");
                                v2[i]=leer.nextInt();
                            }
                        }
                        System.out.println(" Arreglo 1 Original ");
                        ordenar.imprimir(v1);
                        System.out.println("");
                        System.out.println(" Arreglo 2 Original ");
                        ordenar.imprimir(v2);
                        ordenar.burbuja(v1);
                        ordenar.burbuja(v2);
                        System.out.println("");
                        System.out.println(" Arreglo 1 Ordenado ");
                        ordenar.imprimir(v1);
                        System.out.println("");
                        System.out.println(" Arreglo 2 Ordenado ");
                        ordenar.imprimir(v2);
                        ordenar.intercalar(v1,v2);
                        break;
                    case 5: //insercion
                        for(i=0; i<actual.length; i++){
                            System.out.println(" Teclea numero para la posicion "+i+" ");
                            actual[i]= leer.nextInt();
                            ordenar.insercion(actual, i+1);
                        }
                        break;
                    case 6: //busqueda secuencial
                        System.out.println(" Teclea el numero a buscar ");
                        num=leer.nextInt();
                        if(ordenar.secuencialSearch(actual,num)){
                            System.out.println(" Numero encontrado ");
                        }else{
                            System.out.println(" Numero no encontrado ");
                        }
                        break;
                    case 7: //busqueda binaria
                        ordenar.burbuja(actual);
                        System.out.println(" Arreglo Ordenado ");
                        ordenar.imprimir(actual);
                        System.out.println(" Teclea el numero a buscar ");
                        num=leer.nextInt();
                        if(ordenar.binarialSearch(actual,num)){
                            System.out.println(" Numero encontrado ");
                        }else{
                            System.out.println(" Numero no encontrado ");
                        }
                        break;
                    case 8:
                        ordenar.imprimir(actual);
                        break;
                }
            }while(op<9);
        
        leer.close();
    }   
}