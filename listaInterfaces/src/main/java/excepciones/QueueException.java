/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Exception.java to edit this template
 */
package excepciones;

/**
 *
 * @author angel
 */
public class QueueException extends RuntimeException {

    /**
     * Creates a new instance of <code>QueueException</code> without detail
     * message.
     */
    public QueueException() {
        super();
    }

    /**
     * Constructs an instance of <code>QueueException</code> with the specified
     * detail message.
     *
     * @param msg the detail message.
     */
    public QueueException(String msg) {
        super(msg);
    }
}
