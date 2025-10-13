/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package implementaciones;

import excepciones.ListException;
import interfaces.IQueue;

/**
 * Clase generica que implementa una cola usando ArrayList como base
 *
 * @author angel
 */
public class ArrayListQueue<T> extends ArrayList<T> implements IQueue<T> {

    /**
     * Constructor que crea una cola vacia sobre un ArrayList del tamaño
     * indicado
     *
     * @param tipoDato Tipo de dato que almacenarta la cola
     * @param tam Tamaño maximo del arreglo interno
     */

    public ArrayListQueue(Class<T> tipoDato, int tam) {
        super(tipoDato, tam);
    }

    /**
     * Agrega un elemento al final de la cola
     *
     * @param o Elemento a agregar
     * @throws ListException si la cola esta llena
     */
    @Override
    public void enqueue(T o) throws ListException {
        append(o);
    }

    /**
     * Extrae y devuelve el elemento del inicio de la cola
     *
     * @return El elemento extraido del inicio
     * @throws ListException si la cola esta vacia
     */
    @Override
    public T dequeue() throws ListException {
        if (empty()) {
            throw new ListException("La cola esta vacia");
        }
        //El primer elemento esta en el indice 0
        return remove(0);
    }

    /**
     * Inspeccionar el primer elemento sin eliminarlo
     *
     * @return El elemento al inicio de la cola
     * @throws ListException si la cola esta vacia
     */
    @Override
    public T peek() throws ListException {
        if (empty()) {
            throw new ListException("La cola esta vacia");
        }
        return get(0);
    }

    /**
     * Determina si la cola esta vacia
     *
     * @return True si esta vacia, false en caso contrario
     */
    @Override
    public boolean empty() {
        return super.empty();
    }
}
