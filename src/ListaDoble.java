/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Iterator;
/**
 *
 * @author jocho
 */
public class ListaDoble <T extends Comparable<T>>implements Iterable<T> {
     private class Nodo {
        T dato;
        Nodo siguiente;
        Nodo anterior;

        Nodo(T dato) {
            this.dato = dato;
            this.siguiente = null;
            this.anterior = null;
        }
    }

  
    private Nodo cabeza;
    private Nodo cola;
    private int tamaño;

  
    public ListaDoble() {
        cabeza = null;
        cola = null;
        tamaño = 0;
    }

   
    public boolean estaVacia() {
        if (tamaño==0) {
            return true;
            
        }else return false;
    }

    
    public int getTamaño() {
        return tamaño;
    }

    public void adicionar(T dato) {
        Nodo nuevo = new Nodo(dato);

        if (estaVacia()) { 
            cabeza = cola = nuevo;
        } else if (dato.compareTo(cabeza.dato) < 0) { 
            nuevo.siguiente = cabeza;
            cabeza.anterior = nuevo;
            cabeza = nuevo;
        } else if (dato.compareTo(cola.dato) >= 0) { 
            cola.siguiente = nuevo;
            nuevo.anterior = cola;
            cola = nuevo;
        } else { 
            Nodo actual = cabeza;
            while (actual != null && dato.compareTo(actual.dato) >= 0) {
                actual = actual.siguiente;
            }
            Nodo previo = actual.anterior;
            previo.siguiente = nuevo;
            nuevo.anterior = previo;
            nuevo.siguiente = actual;
            actual.anterior = nuevo;
        }
        tamaño++;
    }

   
    public void recorrerInicioAFin() {
        Nodo actual = cabeza;
        while (actual != null) {
            System.out.print(actual.dato + " <-> ");
            actual = actual.siguiente;
        }
        System.out.println("null");
    }

    
    public void recorrerFinAInicio() {
        Nodo actual = cola;
        while (actual != null) {
            System.out.print(actual.dato + " <-> ");
            actual = actual.anterior;
        }
        System.out.println("null");
    }

    
    public boolean eliminar(T dato) {
        if (estaVacia()) return false;

        Nodo actual = cabeza;
        while (actual != null && !actual.dato.equals(dato)) {
            actual = actual.siguiente;
        }

        if (actual == null) return false; 

        if (actual == cabeza) {
            cabeza = cabeza.siguiente;
            if (cabeza != null) cabeza.anterior = null;
        } else if (actual == cola) {
            cola = cola.anterior;
            if (cola != null) cola.siguiente = null;
        } else {
            actual.anterior.siguiente = actual.siguiente;
            actual.siguiente.anterior = actual.anterior;
        }
        tamaño--;
        return true;
    }

    
    public boolean contiene(T dato) {
        Nodo actual = cabeza;
        while (actual != null) {
            if (actual.dato.equals(dato)) return true;
            actual = actual.siguiente;
        }
        return false;
    }

    
    public boolean esIgual(ListaDoble<T> otra) {
        if (this.tamaño != otra.tamaño) return false;

        Nodo actual1 = this.cabeza;
        Nodo actual2 = otra.cabeza;

        while (actual1 != null) {
            if (!actual1.dato.equals(actual2.dato)) return false;
            actual1 = actual1.siguiente;
            actual2 = actual2.siguiente;
        }
        return true;
    }

     
       private class IteradorLista implements Iterator<T> {
        private Nodo actual = cabeza;

        @Override
        public boolean hasNext() {
            return actual != null;
        }

        @Override
        public T next() {
            if (!hasNext()) {
                return null; 
            }
            T dato = actual.dato;
            actual = actual.siguiente;
            return dato;
        }
    }

    @Override
    public Iterator<T> iterator() {
        return new IteradorLista();
    }
    
    }

