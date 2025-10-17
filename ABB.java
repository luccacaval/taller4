package aed;

import java.util.*;

// Todos los tipos de datos "Comparables" tienen el método compareTo()
// elem1.compareTo(elem2) devuelve un entero. Si es mayor a 0, entonces elem1 > elem2
public class ABB<T extends Comparable<T>> {
    private Nodo raiz;

    private class Nodo {
        private Nodo padre;
        private Nodo nodoIzq;
        private Nodo nodoDer;
        private T valor;

        public Nodo(Nodo padre, T valor){
            this.padre = padre;
            this.valor = valor;
            this.nodoDer = null;
            this.nodoIzq = null;
        }

        public Nodo(Nodo nodo){
            this.nodoDer = nodo.nodoDer;
            this.nodoIzq = nodo.nodoIzq;
            this.padre = nodo.padre;
            this.valor = nodo.valor;
        }

        private void cambiarNodoIzq(Nodo nodo){
            this.nodoIzq = nodo;
        }
    }

    public ABB() {
        this.raiz = null;
    }

    public ABB(Nodo raiz){
        this.raiz = raiz;
    }

    public int cardinal() {
        if (this.raiz == null){
            return 0;
        } else{
            return 1 + new ABB<T>(this.raiz.nodoDer).cardinal() +  new ABB<T>(this.raiz.nodoIzq).cardinal();
        }
    }

    public T minimo(){
        Nodo nodoActual = this.raiz;
        Nodo nodoAnterior = null;
        while (nodoActual != null) {
            nodoAnterior = nodoActual;
            nodoActual = nodoActual.nodoIzq;
        }
        return nodoAnterior.valor;
    }

    public T maximo(){
        Nodo nodoActual = this.raiz;
        Nodo nodoAnterior = null;
        while (nodoActual != null) {
            nodoAnterior = nodoActual;
            nodoActual = nodoActual.nodoDer;
        }
        return nodoAnterior.valor;
    }

    public void insertar(T elem){
        if (this.raiz == null){
            this.raiz = new Nodo(null, elem);
        } else{
            Nodo nodoActual = this.raiz;
            Nodo nodoAnterior = null;
            while (nodoActual != null) {
                int comparacion = elem.compareTo(nodoActual.valor);
                if (comparacion < 0){
                    nodoAnterior = nodoActual;    
                    nodoActual = nodoActual.nodoIzq;
                } else if (comparacion > 0){
                    nodoAnterior = nodoActual;    
                    nodoActual = nodoActual.nodoDer;
                } else{
                    return;
                }
            }
            nodoActual = new Nodo(nodoAnterior,elem);
            if (elem.compareTo(nodoAnterior.valor) < 0){
                nodoAnterior.nodoIzq = nodoActual;
            } else{
                nodoAnterior.nodoDer = nodoActual;
            }
        }
        }

    public boolean pertenece(T elem){
        Nodo nodoActual = this.raiz;
        while (nodoActual != null) {
            if (elem.compareTo(nodoActual.valor) == 0){
                return true;
            } else if (elem.compareTo(nodoActual.valor) < 0){
                nodoActual = nodoActual.nodoIzq;
            } else{
                nodoActual = nodoActual.nodoDer;
            }
        }
        return false;
    }

    private Nodo buscarNodo(T elem){
        Nodo nodoActual = this.raiz;
        while (nodoActual != null) {
            if (elem.compareTo(nodoActual.valor) == 0){
                return nodoActual;
            } else if (elem.compareTo(nodoActual.valor) < 0){
                nodoActual = nodoActual.nodoIzq;
            } else{
                nodoActual = nodoActual.nodoDer;
            }
        }
        return null;
    }

    public void eliminar(T elem){
        if (! pertenece(elem)){
            return;
        }
        Nodo nodoEliminar = buscarNodo(elem);
        if (nodoEliminar.nodoDer == null && nodoEliminar.nodoIzq == null){
            if (nodoEliminar.valor.compareTo(nodoEliminar.padre.valor) < 0){
                nodoEliminar.padre.nodoIzq = null;
            } else{
                nodoEliminar.padre.nodoDer = null;
            }
        } else if (nodoEliminar.nodoIzq != null && nodoEliminar.nodoDer == null){
            Nodo nodoEmpalmar = nodoEliminar.nodoIzq;
            if(nodoEliminar.padre.valor.compareTo(nodoEliminar.padre.valor) < 0){
                nodoEliminar.padre.nodoIzq = nodoEmpalmar;
            } else{
                nodoEliminar.padre.nodoDer = nodoEmpalmar;
            }
        } else if (nodoEliminar.nodoIzq == null && nodoEliminar.nodoDer != null){
             Nodo nodoEmpalmar = nodoEliminar.nodoDer;
            if(nodoEliminar.padre.valor.compareTo(nodoEliminar.padre.valor) < 0){
                nodoEliminar.padre.nodoIzq = nodoEmpalmar;
            } else{
                nodoEliminar.padre.nodoDer = nodoEmpalmar;
            }
        } else{
            if(nodoEliminar.padre == null){
                
            }
        }
    }

    public String toString(){
        throw new UnsupportedOperationException("No implementada aun");
    }

    public class ABB_Iterador {
        private Nodo _actual;

        public boolean haySiguiente() {            
            throw new UnsupportedOperationException("No implementada aun");
        }
    
        public T siguiente() {
            throw new UnsupportedOperationException("No implementada aun");
        }
    }

    public ABB_Iterador iterador() {
        return new ABB_Iterador();
    }

}
