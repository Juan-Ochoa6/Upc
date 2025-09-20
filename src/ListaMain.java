/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author jocho
 */
public class ListaMain {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      ListaDoble<Integer> lista = new ListaDoble<>();

        System.out.println("¿Lista vacía? " + lista.estaVacia());

        lista.adicionar(30);
        lista.adicionar(10);
        lista.adicionar(50);
        lista.adicionar(20);
        lista.adicionar(40);

        System.out.println("Recorrido de inicio a fin:");
        lista.recorrerInicioAFin();

        System.out.println("Recorrido de fin a inicio:");
        lista.recorrerFinAInicio();

        System.out.println("¿Contiene 20? " + lista.contiene(20));
        System.out.println("¿Contiene 70? " + lista.contiene(70));

        System.out.println("Eliminando 30...");
        lista.eliminar(30);
        lista.recorrerInicioAFin();

        System.out.println("Tamaño actual: " + lista.getTamaño());

        ListaDoble<Integer> lista2 = new ListaDoble<>();
        lista2.adicionar(10);
        lista2.adicionar(20);
        lista2.adicionar(40);
        lista2.adicionar(50);

        System.out.println("¿Lista1 igual a Lista2? " + lista.esIgual(lista2));

        for (Integer num : lista) {
            System.out.println(num);
        }
    }
}
   
