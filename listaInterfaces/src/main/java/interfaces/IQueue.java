/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;

import excepciones.ListException;

/**
 *
 * @author angel
 */
public interface IQueue<T> {

    /**
     * Agrega un elemento al final de la cola
     *
     * @param o Elemento a agregar a la cola
     * @throws ListException si ocurre un error al agregar
     */

    public void enqueue(T o) throws ListException;

    /**
     * Extrae y regresa el elemento que se encuentra al inicio de la cola
     *
     * @return El elemento extraido del inicio de la cola
     * @throws ListException Si la cola esta vacia
     */
    public T dequeue() throws ListException;

    /**
     * Inspecciona el elemento que se encuentra el inicio de la cola sin
     * extraerlo
     *
     * @return El elemento al inicio de la cola
     * @throws ListException si la cola esta vacia
     */
    public T peek() throws ListException;

    /**
     * Determina si la cola esta vacia
     *
     * @return True si la cola esta vacia, false en caso contrario
     */
    public boolean empty();
}
