package tads.lista;

import java.util.Iterator;

public class ListaImp<T> implements Lista<T> {

    protected Nodo<T> inicio;
    protected int cant;

    @Override
    public void agregarInicio(T dato){
        inicio = new Nodo<>(dato, inicio);
        cant++;
    }

    @Override
    public void agregar(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        if (inicio == null) {
            inicio = nuevo;
        } else {
            Nodo<T> aux = inicio;
            while (aux.getSig() != null) {
                aux = aux.getSig();
            }
            aux.setSig(nuevo);
        }
        cant++;
    }

    @Override
    public boolean esVacia() {
        return inicio == null;
    }

    @Override
    public int largo() {
        return cant;
    }

    @Override
    public void vaciar() {
        inicio = null;
        cant = 0;
    }

    @Override
    public T obtener(int indice) {
        int cantAux = 0;
        Nodo<T> aux = inicio;
        while (cantAux < indice) {
            aux = aux.getSig();
            cantAux++;
        }
        return aux.getDato();
    }

    @Override
    public T obtener(T dato) {
        Nodo<T> aux = inicio;
        while (aux != null) {
            if (aux.getDato().equals(dato)) {
                return aux.getDato();
            }
            aux = aux.getSig();
        }
        return null;
    }

    //    @Override
//    public boolean existe(T dato) {
//        return obtener(dato) != null;
//    }
    @Override
    public boolean existe(T dato) {
        Nodo<T> aux = inicio;
        while (aux != null) {
            if (aux.getDato().equals(dato)) {
                return true;
            }
            aux = aux.getSig();
        }
        return false;
    }

    @Override
    public String serializar(String separador) {
        if (esVacia()) {
            return "";
        }
        if (cant == 1) {
            return inicio.getDato().toString();
        }
        StringBuilder resp = new StringBuilder();
        Nodo<T> aux = inicio;
        while (aux.getSig() != null) {
            resp.append(aux.getDato().toString());
            resp.append(separador);
            aux = aux.getSig();
        }
        resp.append(aux.getDato().toString());
        return resp.toString();
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {

            private Nodo<T> aux = inicio;

            @Override
            public boolean hasNext() { //Si me quedan elementos
                return aux != null;
            }

            //PRE me quedan elementos
            @Override
            public T next() { //retorna el elemento actual y avanza
                T dato = aux.getDato();
                aux = aux.getSig();
                return dato;
            }
        };
    }

    protected class Nodo<T> {

        private T dato;
        private Nodo<T> sig;

        public Nodo(T dato) {
            this.dato = dato;
        }

        public Nodo(T dato, Nodo<T> sig) {
            this.dato = dato;
            this.sig = sig;
        }

        public T getDato() {
            return dato;
        }

        public void setDato(T dato) {
            this.dato = dato;
        }

        public Nodo<T> getSig() {
            return sig;
        }

        public void setSig(Nodo<T> sig) {
            this.sig = sig;
        }

    }

}