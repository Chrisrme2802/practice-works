import java.util.Scanner;

public class ProgramaLista01 {
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        Lista list=new Lista();
        int opcion,elemento;
        do{
            System.out.println(" Teclea una opcion ");
            System.out.println(" 1.- Insertar 2.- Mostrar 3.- Eliminar");
            System.out.println(" 4.- Buscar 5.- Insertar al inicio 6.- Eliminar al inicio 7.- Salir ");
            opcion =  sc.nextInt();
            switch(opcion){
                case 1:
                    System.out.println(" Valor a insertar ");
                    elemento = sc.nextInt();
                    list.Insertar(elemento);
                    break;
                case 2:
                    list.Imprimir();
                    break;
                case 3:
                    elemento=list.Eliminar();
                    System.out.println(" Elemento eliminado es "+elemento);
                    break;
                case 4:
                    System.out.println(" Valor a buscar? ");
                    elemento = sc.nextInt();
                    if(list.Buscar(elemento)== true)
                        System.out.println(" Valor encontrado "+elemento);
                    else
                        System.out.println(" El valor no esta en la lista ");
                    break;
                case 5:
                    System.out.println(" Teclea un valor ");
                    elemento = sc.nextInt();
                    list.InsertarInicio(elemento);
                    break;
                case 6:
                    list.EliminarInicio();
                    break;
                    }
            }while(opcion<=6);
        sc.close();
        }
    }