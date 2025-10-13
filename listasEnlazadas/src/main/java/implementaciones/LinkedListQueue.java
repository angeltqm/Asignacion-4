/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package implementaciones;

import excepciones.ListException;
import interfaces.IQueue;

/**
 * Clase generica que implementa una cola usando LinkedList como base.
 *
 * @author angel
 * @param <T> Tipo de datos almacenados en la cola
 */
public class LinkedListQueue<T> extends LinkedList<T> implements IQueue<T> {

    /**
     * Constructor que crea una cola vacia sobre una LinkedList.
     *
     * @param tipoDato Tipo de dato que almacenara la cola (no se usa
     * directamente, pero se incluye para mantener la misma firma que
     * ArrayListQueue)
     * @param tam Tamaño inicial (no se usa, ya que la LinkedList es dinamica)
     */
    public LinkedListQueue(Class<T> tipoDato, int tam) {
        super(); // la LinkedList creara una lista vacia
    }

    /**
     * Agrega un elemento al final de la cola.
     *
     * @param o Elemento a agregar.
     * @throws ListException Si ocurre un error al agregar.
     */
    @Override
    public void enqueue(T o) throws ListException {
        append(o);
    }

    /**
     * Extrae y devuelve el elemento al inicio de la cola.
     *
     * @return El elemento extraido del inicio de la cola.
     * @throws ListException Si la cola esta vacia.
     */
    @Override
    public T dequeue() throws ListException {
        if (empty()) {
            throw new ListException("La cola esta vacia");
        }
        // El primer elemento esta en la posicion 0
        return remove(0);
    }

    /**
     * Inspecciona el primer elemento sin eliminarlo.
     *
     * @return El elemento al inicio de la cola.
     * @throws ListException Si la cola esta vacia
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
     * @return true si la cola esta vacia false en caso contrario.
     */
    @Override
    public boolean empty() {
        return super.empty();
    }
}
