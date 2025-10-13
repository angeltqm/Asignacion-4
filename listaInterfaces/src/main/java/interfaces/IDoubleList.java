package interfaces;

/**
 * Esta interfaz generica establece los metodos a implementar
 * por una clase que modele una lista doblemente ligada
 * @param <T> Usa el tipo T para los objetos a almacenarse en la lista
 * @author angel
 */

public interface IDoubleList<T> extends IList<T>{
    
    /**
     * Regresa el indice del ultimo dato del elementos en la lista o -1 si el 
     * elemento no existe
     * @param o Elemento a buscar
     * @return Regresa el indice de la ultima ocurrencia del elemento
     * en la lista p -1 si no existe
     */
    
    int lastIndexOf(T o);
    
    /**
     * Elimina la ultima ocurrencia del elementos de la lista si existe
     * 
     *@param o Elemento a eliminar
     * @return true si el elemento existe en la lista, falso en caso contrario
     *@throws ListException si la lista esta vacia
     */
    
    boolean removeLast(T o);
}
