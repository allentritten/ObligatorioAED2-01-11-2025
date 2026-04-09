package tads.abb;

import tads.lista.Lista;
import tads.lista.ListaImp;

public class ABB<T extends Comparable<T>> {

    private Nodo<T> raiz;
    private int cantidadRecorridas = 0;

    public int getCantidadRecorridas(){
        return cantidadRecorridas;
    }

    public void insertar(T dato) {
        if (this.raiz == null) {
            this.raiz = new Nodo<T>(dato);
        } else {
            insertarRec(raiz, dato);
        }
    }

    //pre nodo != null
    private void insertarRec(Nodo<T> nodo, T dato) {
        if (dato.compareTo(nodo.getDato()) > 0) {
            if (nodo.getDer() == null) {
                nodo.setDer(new Nodo<T>(dato));
            } else {
                insertarRec(nodo.getDer(), dato);
            }
        } else {
            if (nodo.getIzq() == null) {
                nodo.setIzq(new Nodo<T>(dato));
            } else {
                insertarRec(nodo.getIzq(), dato);
            }
        }
    }

    public boolean existe(T dato) {
        return existeRec(raiz, dato);
    }

    private boolean existeRec(Nodo<T> nodo, T dato) {
        if (nodo == null) {
            return false;
        } else if (nodo.getDato().equals(dato)) {
            return true;
        } else {
            if (dato.compareTo(nodo.getDato()) > 0) {
                return existeRec(nodo.getDer(), dato);
            } else {
                return existeRec(nodo.getIzq(), dato);
            }
        }
    }

    public T obtener(T dato) {
        cantidadRecorridas = 0;
        return obtener(raiz, dato);
    }

    private T obtener(Nodo<T> nodo, T dato) {
        cantidadRecorridas++;
        if (nodo == null) {
            return null;
        } else if (nodo.getDato().equals(dato)) {
            return nodo.getDato();
        } else {
            if (dato.compareTo(nodo.getDato()) > 0) {
                return obtener(nodo.getDer(), dato);
            } else {
                return obtener(nodo.getIzq(), dato);
            }
        }
    }

    public Lista<T> aplanarCreciente() {
        Lista<T> lista = new ListaImp<>();
        aplanarCreciente(raiz, lista);
        return lista;
    }

    private void aplanarCreciente(Nodo<T> nodo, Lista<T> lista) {
        if (nodo != null) {
            aplanarCreciente(nodo.getIzq(), lista);
            lista.agregar(nodo.getDato());
            aplanarCreciente(nodo.getDer(), lista);
        }
    }

    public Lista<T> aplanarDecreciente() {
        Lista<T> lista = new ListaImp<>();
        aplanarDecreciente(raiz, lista);
        return lista;
    }

    private void aplanarDecreciente(Nodo<T> nodo, Lista<T> lista) {
        if (nodo != null) {

            aplanarDecreciente(nodo.getDer(), lista);
            lista.agregar(nodo.getDato());
            aplanarDecreciente(nodo.getIzq(), lista);
        }
    }

    private class Nodo<T> {
        private T dato;
        private Nodo<T> der;
        private Nodo<T> izq;

        public Nodo(T dato) {
            this.dato = dato;
        }

        public Nodo(T dato, Nodo<T> der, Nodo<T> izq) {
            this.dato = dato;
            this.der = der;
            this.izq = izq;
        }

        public T getDato() {
            return dato;
        }

        public void setDato(T dato) {
            this.dato = dato;
        }

        public Nodo<T> getDer() {
            return der;
        }

        public void setDer(Nodo<T> der) {
            this.der = der;
        }

        public Nodo<T> getIzq() {
            return izq;
        }

        public void setIzq(Nodo<T> izq) {
            this.izq = izq;
        }
    }

}