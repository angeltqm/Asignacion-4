/**
 * Esta interfaz agregue algunas declaraciones que se piden en la asignacion
 * tambien la copie del archivo Ejemplo de una implementacion
 * de una lista sobre un agrego, es la IList, esta interfaz es generica y 
 * establece los metodos que seran implementados por una clase que modele
 * una lista
 */

package interfaces;

import excepciones.ListException;
import java.util.Iterator;
import java.util.Scanner;

public interface IList<T> {
/** Agrega un elemento al final de la lista, si la lista esta llena
 * envia ListException
*/
    public void append(T o) throws ListException;
    
/**Insterta un elemento en la posicion i de la lista, si esta llena lanza
* ListException
    */
    public void insert (T o, int i) throws ListException;
    
/** Inspecciona el elemento de la posicion i de la lista sin extraerlo, si la
 * lista esta vacia lanza una excepcion
 */   
    public T get (int i) throws ListException;
    
/** Extrae el elemento de la posicion I de la lista, si la lista esta vacia
 * lanza una excepcion
 */
    public T remove (int i) throws ListException;
    
/** Regresa true si la lista esta vacia false en caso contrario
 * 
 */
    public boolean empty();
    
/** Regresa el numero de elementos en la lista
 * 
 */
    public int size();
    
/** Regresa un iterador para esta lista
 * 
 */
    public Iterator<T> iterator();
    
/** Remplaza el elemento que se encuentra en la posicion i de la lista por el
 * objeto del parametro, lanza una excepcion si la lista esta vacia
 */
    public void set (T o, int i);
    
/** Elimina la primera ocurrencia del elemento del parametro si exista
 * regresa true si el elemento esta en la lista, falso en caso contrario
 */
    public boolean remove (T o);
    
/** Regresa el indice de la primera ocurrencia del elemento del parametro
 * en la lista, o -1 si el elemento no existe
 */
    public int indexOf(T o);
    
/** Elimina todos los elementos de la lista
 * 
 */
    public void clear();
}
