package implementaciones;

import excepciones.ListException;
import interfaces.IDoubleList;
import java.util.Iterator;

public class DoubleLinkedList<T> implements IDoubleList<T>, Iterable<T>{
    
    private NodoDoble<T> inicio;
    private NodoDoble<T> fin;
    private int nElementos;
    
    private class NodoDoble<T>{
        
        private T dato;
        private NodoDoble<T> ant;
        private NodoDoble<T> sig;
        /**
         * 
         * @param dato Dato a eliminar en el nodo
         */
        private NodoDoble(T dato){
            this.dato = dato;
        }
    }
   /**
    * Iterador para esta lista
    */ 
    private class ListIterator<T> implements Iterator<T>{
        private NodoDoble<T> nodoActual;
        
        public ListIterator(NodoDoble<T> inicio){
            nodoActual = inicio;
        }
        
        /**
         * Determina si el iterador tiene otro elemento que regresar
         * @return true si el iterador tiene otro elemento que regresar, false en lo contrario
         */
        
        @Override
        public boolean hasNext(){
            return nodoActual != null;
        }
        
        /**
         * Regresa una referencia al siguiente elemento de la lista y avanza el 
         * iterador a la siguiente posicion
         * @return Una referencia al siguiente elemento de la coleccion
         * @throws Una excepcion del tipo No SuchElementException si ya no hay elementos
         * que regresar
         */

        @Override
        public T next() {
            T dato = nodoActual.dato;
            nodoActual = nodoActual.sig;
            
            return dato;
        }
    }
    
    /**
     * Agrega inicio, final y el contador de elementos de la lista
     */
    public DoubleLinkedList(){
        inicio = null;
        fin = null;
        nElementos = 0;
    }
    /**
     * Regresa el indice del ultimo dato del elementos en la lista o -1 si el 
     * elemento no existe
     * @param o     Elemento a buscar
     * @return      Regresa el indice de la ultima ocurrencia del elemento
     */

    @Override
    public int lastIndexOf(T o) {
        if (empty()){
            return -1;
        }
        NodoDoble<T> nodo = fin;
        int indice = nElementos -1;
        
        while (nodo !=null){
        if ((nodo.dato == null && o == null)||(nodo.dato !=null && nodo.dato.equals(o))){
            return indice;
        }
        nodo = nodo.ant;
        indice--;
    }
        //Si no se encontro
        return -1;
    }
    /**
     * Elimina la ultima ocurrencia del elementos de la lista si existe
     * @param o     Elemento a eliminar
     * @return      True si el elemento existe en la lista, falso en caso contrario
     * @throws      ListException si la lista esta vacia
     */

    @Override
    public boolean removeLast(T o) throws ListException{
        if (empty()){
            throw new ListException("La lista esta vacia");
        }
        
        NodoDoble<T> nodo = fin;
        
        while (nodo !=null){
            if ((nodo.dato== null && o ==null)||(nodo.dato !=null&& nodo.dato.equals(o))){
                // Eliminar el ultimo nodo
                if (nodo ==fin){
                    fin = nodo.ant;
                    if(fin !=null){
                        fin.sig = null;
                    }else{
                        inicio = null;
                    }
                }// Eliminar el primer nodo
                else if (nodo == inicio){
                    inicio = nodo.sig;
                    if (inicio!=null){
                        inicio.ant = null;
                    }else{
                        fin = null;
                    }
                }//Eliminar un nodo intermedio
                else{
                    nodo.ant.sig = nodo.sig;
                    nodo.sig.ant = nodo.ant;
                }
                nElementos--;
                return true;
            }
            nodo = nodo.ant;
        }
        return false;
        }
    
    /**
     * Insterta un elemento al final de la lista
     * 
     * @param o Elemento a insertar en la posicion i de la lista
     */
    @Override
    public void append(T o) {
        NodoDoble<T> nodoNuevo = new NodoDoble<>(o);
        if (inicio == null){
            //Si la lista esta vacia
            inicio = nodoNuevo;
        }else{
            //Si no, agrega el nuevo nodo al final de la lista
            fin.sig = nodoNuevo;
            nodoNuevo.ant = fin;
        }
        fin = nodoNuevo;
        nElementos++;
    }

    /**
     * Inserta un elemento en la posicion i de la lista
     * 
     * @param o Elemento a insertar en la posicion i de la lista
     * @param i Posicion i de la lista donde se inserta el elemento
     * @throws ListException Si i < 0 o i > size()
     */
    @Override
    public void insert(T o, int i) throws ListException {
        NodoDoble<T> nodoNuevo = new NodoDoble<>(o);
        
        if (i<0 || i> nElementos){
            throw new ListException("Indice fuera de limites");
        }
        
        if (i==0){
            //Si se va a insertar el elemento al inicio de la lista
            if (inicio == null){
                // Si la lista esta vacia
                fin = nodoNuevo;
            }else{
                //Si no, conecta la lista al nodo nuevo
                nodoNuevo.sig = inicio;
                inicio.ant = nodoNuevo;
            }
            //Haz el nodo nuevo el primero de la lista
            inicio = nodoNuevo;
        }else{
            //Si se va a insertar el elemento en la posicion i de la lista
            NodoDoble<T> nodo = inicio;
            //Haz que el nodo apunte al nodo anterior al punto de insercion
            for (int j = 0; j < i; j++){
                nodo = nodo.sig;
            }
            //Agrega la lista a la derecha del punto de insercion al nodo nuevo
            nodoNuevo.sig = nodo.sig;
            if (nodoNuevo.sig !=null){
                //Si el nodo insertado no es el ultimo
                nodoNuevo.sig.ant = nodoNuevo;
            }else{
                //Si el nodo insertado es el ultimo
                fin = nodoNuevo;
            }
            //Agrega el nodo nuevo a la lista a la izquierda del punto de insercion
            nodoNuevo.ant = nodo;
            nodo.sig = nodoNuevo;
        }
        nElementos++;
    }
    
    /**
     * Inspecciona el elemento en la posicion i de la lista sin extraerlo
     * 
     * @param i                 Posicion i de la lista del elemento a inspeccionar
     * @return                  El elemento en la posicion i de la lista
     * @throws ListException    Si la lista esta vacia o i < 0 o i>=size() 
     */

    @Override
    public T get(int i) throws ListException {
        if (empty()){
            throw new ListException("Lista vacia");
        }
        if (i<0||i>=nElementos){
            throw new ListException("Indice fuera de limites");
        }
        
        NodoDoble<T> nodo = inicio;
        //Haz que nodo apunte al nodo a modificar
        for (int j = 0; j<i;j++){
            nodo = nodo.sig;
        }
        //Regresa el dato en la posicion i de la lista
        return nodo.dato;
    }
    /**
     * Extrae el elemento de la posicion i de la lista
     * 
     * @param i                 Posicion i de la lista del elemento a remover
     * @return                  El elemento de la posicion i de la lista
     * @throws ListException    Si la lista esta vacia o i<0 o i>=size()
     */

    @Override
    public T remove(int i) throws ListException {
        T o;
        if (empty()){
            throw new ListException("Lista vacia");
        }
        if (i<0 || i>= nElementos){
            throw new ListException("Indice fuera de limites");
        }
        if(i==0){
            //Si el nodo a eliminar es el primero, obten el dato a eliminar
            o = inicio.dato;
            //Quita el elemento al inicio de la lista
            inicio = inicio.sig;
            if (inicio !=null){
                //Si la lista no esta vacia
                inicio.ant = null;
            }else{
                //Si la lista esta vacia
                fin = null;
            }
        }else{
            //Si el nodo a eliminar esta en la posicion i de la lista
            NodoDoble<T> nodo = inicio;
            // Haz que nodo apunte al nodo anterior al nodo a eliminar
            for (int j = 0; j<i -1;j++){
                nodo = nodo.sig;
            }
            //Obten el dato a eliminar
            o = nodo.sig.dato;
            //Quita el elemento a eliminar de la lista
            nodo.sig = nodo.sig.sig;
            if (nodo.sig !=null){
                //Si no es el ultimo nodo de la lista
                nodo.sig.ant = nodo;
            }else{
                //Si es el ultimo nodo de la lista
                fin = nodo;
            }
        }
        nElementos--;
        return o;
        }
    
    /**
     * Determina si la lista se encuentra vacia
     * @return true si la lista se encuentra vacia, falso en caso contrario
     */

    @Override
    public boolean empty() {
        return inicio == null;
        }
    
    /**
     * Regresa el numero de elementos en la lista
     * @return El numero de elementos en la lista
     */

    @Override
    public int size() {
        return nElementos;
        }
    /**
     * Regresa un iterador para esta lista
     * @return Un iterador para esta lista
     */

    @Override
    public Iterator<T> iterator() {
        return new DoubleLinkedList.ListIterator(inicio);
    }
    
    @Override
    public String toString(){
        String s = "[";
        NodoDoble<T> nodo = inicio;
        
        while (nodo !=null){
            s += nodo.dato;
            if (nodo.sig !=null){
                s+= ", ";
            }
            nodo = nodo.sig;
        }
        s+="]";
        return s;
    }
    /**
     * Remplaza el elemento que se encuentra en la posicion i de la lista por el objeto
     * del parametro
     * @param o     Elemento a insertar
     * @param i     Posicion i del elemento a remplazar
     * @throws      ListException si la lista esta vacia o i esta fuera de rango
     */

    @Override
    public void set(T o, int i) throws ListException{
        if (empty()){
            throw new ListException("La lista esta vacia");
            }
        if (i<0 || i> nElementos){
            throw new ListException("Indice fuera de limites");
        }
        
        NodoDoble<T> nodo = inicio;
        for (int j = 0; j < i; j++){
                nodo = nodo.sig;
            }
        
        nodo.dato = o;
        }
    
    /**
     * Elimina la primera ocurrencia del elemento del parametro si exista
     * regresa true si el elemento esta en la lista, falso en caso contrario
     * @param o     Elemento a eliminar
     * @throws      ListException si la lista esta vacia
     */

    @Override
    public boolean remove(T o) throws ListException{
        if (empty()){
            throw new ListException("La lista esta vacia");
        }
        NodoDoble<T> nodo = inicio;
        
        while (nodo !=null){
            if ((nodo.dato == null && o == null)||(nodo.dato !=null && nodo.dato.equals(o))){
                //Eliminar el primer nodo
                if (nodo == inicio){
                    inicio = nodo.sig;
                    if (inicio !=null){
                        inicio.ant = null;
                    }else{
                        //Lista vacia
                        fin = null; 
                    }
                    // Eliminar el ultimo nodo
                }else if(nodo ==fin){
                    fin = nodo.ant;
                    fin.sig = null;
                    
                    //Eliminar un nodo intermedio
                }else{
                    nodo.ant.sig = nodo.sig;
                    nodo.sig.ant = nodo.ant;
                }
                nElementos--;
                return true;
            }
            nodo = nodo.sig;
        }
        //Si no se encontro el elemento
        return false;
    }
    
    /**
     * Regresa el indice de la primera ocurrencia del elemento del parametro en la lista
     * o -1 si el elemento no existe
     * @param o     Elemento del que se quiere buscar
     * @return      Posicion i
     */

    @Override
    public int indexOf(T o) {
        if (empty()){
            return -1;
        }
        
        NodoDoble<T> nodo = inicio;
        int indice = 0;
        
        while (nodo != null){
            if ((nodo.dato == null && o == null)||(nodo.dato !=null&& nodo.dato.equals(o))){
                return indice;
            }
            nodo = nodo.sig;
            indice++;
        }
        //Si no se encontro
        return -1;
    }
    /**
     * Elimina todos los elementos de la lista
     */

    @Override
    public void clear() {
        inicio = null;
        fin = null;
        nElementos = 0;
    }
    
}
