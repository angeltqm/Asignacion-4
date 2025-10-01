package excepciones;

/**
 *
 * @author angel
 * Esta clase la agregue del documento Ejemplo de una implementacion de una lista
 * sobre un arreglo, la clase implementa la excepcion lanzada por los metodos
 * de las clases que implementan la interfas IList
 */
public class ListException extends RuntimeException{
    public ListException(){
        super();
    }
    public ListException(String msj){
        super(msj);
    }
}
