package implementaciones;

import excepciones.ListException;
import interfaces.IList;
import java.util.Iterator;

/**
 * Implementa una lista sobre una lista enlazada simple
 *
 * @author angel
 */
public class LinkedList<T> implements IList<T>, Iterable<T> {

    protected NodoSimple<T> inicio;
    protected int nElementos;

    private class Node {

        T data;
        Node next;

        Node(T data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head;
    private int size;

    public LinkedList() {
        head = null;
        size = 0;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean empty() {
        return size == 0;
    }

    @Override
    public void set(T o, int i) throws ListException {
        if (empty() || i < 0 || i >= nElementos) {
            throw new ListException("Lista vacia o indice fuera de rango");
        }
        Node current = head;
        for (int idx = 0; idx < i; idx++) {
            current = current.next;
        }
        current.data = o;
    }

    @Override
    public boolean remove(T o) throws ListException {
        if (empty()) {
            throw new ListException("Lista vacia");
        }
        Node current = head;
        Node previous = null;

        while (current != null) {
            if (current.data.equals(o)) {
                if (previous == null) { //elimina cabeza
                    head = current.next;
                } else {
                    previous.next = current.next;
                }
                size--;
                return true;
            }
            previous = current;
            current = current.next;
        }
        return false; //no se encontro
    }

    @Override
    public int indexOf(T o) {
        Node current = head;
        int index = 0;
        while (current != null) {
            if (current.data.equals(o)) {
                return index;
            }
            current = current.next;
            index++;
        }
        return -1;
    }

    @Override
    public void clear() {
        head = null;
        size = 0;
    }

    /**
     * Esta clase miembro representa un nodo de una lista enlazada simple
     */
    private class NodoSimple<T> {

        private T dato;
        private NodoSimple<T> sig;

        /**
         * Inicializa el atributo dato al valor de su parametro
         *
         * @param dato Dato a almacenar en el nodo
         */
        public NodoSimple(T dato) {
            this.dato = dato;
        }
    }

    /**
     * Esta clase miembro representa un iterador para esta lista
     */
    private class ListIterator<T> implements Iterator<T> {

        private NodoSimple<T> nodoActual;

        public ListIterator(NodoSimple<T> inicio) {
            nodoActual = inicio;
        }

        /**
         * Determina si el iterador tiene otro elemento que regresar
         *
         * @return true si el iterador tiene otro elemento que regresar, false
         * en caso contrario.
         */
        @Override
        public boolean hasNext() {
            return nodoActual != null;
        }

        /**
         * Regresa una referencia al siguiente elemento de la colección y avanza
         * el iterador a la siguiente posición.
         *
         * @return Una referencia al siguiente elemento de la colección
         * @throws Una excepción del tipo NoSuchElementException si ya no hay
         * elementos que regresar
         */
        @Override
        public T next() {
            T dato = nodoActual.dato;
            nodoActual = nodoActual.sig;
            return dato;
        }
    }

    /**
     * Inserta un elemento al final de la lista
     *
     * @param o Elemento a insertar en la posición i de la lista
     */
    @Override
    public void append(T o) {
        NodoSimple<T> nodoNuevo = new NodoSimple<>(o);
        NodoSimple<T> nodo = inicio;
        if (inicio == null) {
// Si la lista está vacía

            inicio = nodoNuevo;
        } else {
// Si la lista no esta vacia, haz que nodo
// apunte al ultimo elemento de la lista
            while (nodo.sig != null) {
                nodo = nodo.sig;
            }
// agrega el nuevo nodo al final de la lista
            nodo.sig = nodoNuevo;
        }
        nElementos++;
    }

    /**
     * Inserta un elemento en la posición i de la lista
     *
     * @param o Elemento a insertar en la posición i de la lista
     * @param i Posición i de la lista donde se inserta el elemento
     * @throws ListException Si i < 0 o i > size()
     */
    @Override
    public void insert(T o, int i) throws ListException {
        NodoSimple<T> nodoNuevo = new NodoSimple<>(o);
        if (i < 0 || i > nElementos) {
            throw new ListException("Indice fuera de limites");
        }
        if (i == 0) {
// Inserta el elemento al inicio de la lista
            if (inicio != null) {
// Si la lista no esta vacia,
// colocala detras del nodo nuevo
                nodoNuevo.sig = inicio;
            }
            inicio = nodoNuevo;
        } else {
// Inserta el elemento en la posición i de la lista
            NodoSimple<T> nodo = inicio;
// Haz que nodo apunte al nodo
// anterior al punto de insercion
            for (int j = 0; j < i - 1; j++) {
                nodo = nodo.sig;
            }
// Agrega la lista a la derecha del punto
// de inserción al nodo nuevo
            nodoNuevo.sig = nodo.sig;
// Agrega el nodo nuevo a la lista a la
// izquierda del punto de inserción
            nodo.sig = nodoNuevo;
        }
        nElementos++;
    }

    /**
     * Inspecciona el elemento en la posición i de la lista sin extraerlo
     *
     * @param i Posición i de la lista del elemento a inspeccionar
     * @return El elemento en la posición i de la lista
     *
     * @throws ListException Si la lista esta vacia o i < 0 o i >= size()
     */
    @Override
    public T get(int i) throws ListException {
        if (empty()) {
            throw new ListException("Lista vacia");
        }
        if (i < 0 || i >= nElementos) {
            throw new ListException("Indice fuera de limites");
        }
        NodoSimple<T> nodo = inicio;
// Haz que nodo apunte al nodo a modificar
        for (int j = 0; j < i; j++) {
            nodo = nodo.sig;
        }
// Regresa el dato en la posición i de la lista
        return nodo.dato;
    }

    /**
     * Extrae el elemento de la posición i de la lista
     *
     * @param i Posición i de la lista del elemento a remover
     * @return El elemento de la posición i de la lista
     * @throws ListException Si la lista esta vacia o i < 0
     * o i >= size()
     */
    @Override
    public T remove(int i) throws ListException {
        T o;
        if (empty()) {
            throw new ListException("Lista vacia");
        }
        if (i < 0 || i >= nElementos) {
            throw new ListException("Indice fuera de limites");
        }
        if (i == 0) {
// Si el nodo a eliminar esta al inicio de la lista
// Obten el dato a eliminar
            o = inicio.dato;
// Quita el elemento al inicio de la lista
            inicio = inicio.sig;
        } else {
// Si el nodo a eliminar esta en la posición i
// de la lista
            NodoSimple<T> nodo = inicio;
// Haz que nodo apunte al nodo anterior al
// nodo a eliminar
            for (int j = 0; j < i - 1; j++) {
                nodo = nodo.sig;
            }
// Obten el dato a eliminar
            o = nodo.sig.dato;
// Quita el elemento a eliminar de la lista
            nodo.sig = nodo.sig.sig;

        }
        nElementos--;
// Regresa el dato
        return o;
    }

    /**
     * Determina si la lista se encuentra vacia
     *
     * @return true si la lista se encuentra vacia, false en caso contrario.
     */

    /**
     * Regresa el numero de elementos en la lista
     *
     * @return El numero de elementos en la lista
     */
    /**
     * Regresa un iterador para esta lista
     *
     * @return Un iterador para esta lista
     */
    @Override
    public Iterator<T> iterator() {
        return new ListIterator(inicio);
    }

    /**
     * Genera una cadena con los valores de los elementos de la lista
     *
     * @return La cadena con los valores de los elementos de la lista
     */
    @Override
    public String toString() {
        String s = "[";
        NodoSimple<T> nodo = inicio;
        while (nodo != null) {
            s += nodo.dato;
            if (nodo.sig != null) {
                s += ", ";
            }
            nodo = nodo.sig;
        }
        s += "]";
        return s;
    }

}
