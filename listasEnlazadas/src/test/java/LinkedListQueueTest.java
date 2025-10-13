package implementaciones;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import excepciones.ListException;

/**
 *
 * @author angel
 */
public class LinkedListQueueTest {

    public LinkedListQueueTest() {
    }

    /**
     * Prueba del metodo enqueue(), de la clase LinkedListQueue< Integer >.
     */
    @Test
    public void testEnqueue_Integer() throws ListException {
        System.out.println("Prueba del metodo enqueue(), de la clase LinkedListQueue< Integer >");
        Integer expResult;
        Integer result;
        LinkedListQueue<Integer> intQueue = new LinkedListQueue<>(Integer.class, 5);

        // Prueba que se agrega correctamente a la cola
        intQueue.enqueue(0);
        expResult = 0;
        result = intQueue.peek();
        assertEquals(expResult, result);

        intQueue.enqueue(1);
        expResult = 0; // el frente sigue siendo 0
        result = intQueue.peek();
        assertEquals(expResult, result);

        // Llena la cola
        intQueue.enqueue(2);
        intQueue.enqueue(3);
        intQueue.enqueue(4);
        expResult = 0;
        result = intQueue.peek();
        assertEquals(expResult, result);
    }

    /**
     * Prueba del metodo dequeue(), de la clase LinkedListQueue< Integer >.
     */
    @Test
    public void testDequeue_Integer() throws ListException {
        System.out.println("Prueba del metodo dequeue(), de la clase LinkedListQueue< Integer >");
        Integer expResult;
        Integer result;
        LinkedListQueue<Integer> intQueue = new LinkedListQueue<>(Integer.class, 5);

        // Prueba que lanza excepcion si la cola esta vacia
        Exception e = assertThrows(ListException.class,
                () -> intQueue.dequeue());

        // Prueba que se extrae correctamente de la cola
        intQueue.enqueue(0);
        expResult = 0;
        result = intQueue.dequeue();
        assertEquals(expResult, result);

        intQueue.enqueue(1);
        intQueue.enqueue(2);
        intQueue.enqueue(3);

        expResult = 1;
        result = intQueue.dequeue();
        assertEquals(expResult, result);
    }

    /**
     * Prueba del metodo peek(), de la clase LinkedListQueue< Integer >.
     */
    @Test
    public void testPeek_Integer() throws ListException {
        System.out.println("Prueba del metodo peek(), de la clase LinkedListQueue< Integer >");
        Integer expResult;
        Integer result;
        LinkedListQueue<Integer> intQueue = new LinkedListQueue<>(Integer.class, 5);

        // Prueba que lanza excepcion si la cola esta vacia
        Exception e = assertThrows(ListException.class,
                () -> intQueue.peek());

        // Prueba que inspecciona el frente de la cola
        intQueue.enqueue(0);
        expResult = 0;
        result = intQueue.peek();
        assertEquals(expResult, result);

        intQueue.enqueue(1);
        expResult = 0;
        result = intQueue.peek();
        assertEquals(expResult, result);

        intQueue.enqueue(2);
        intQueue.enqueue(3);
        expResult = 0;
        result = intQueue.peek();
        assertEquals(expResult, result);
    }

    /**
     * Prueba del metodo enqueue(), de la clase LinkedListQueue< String >.
     */
    @Test
    public void testEnqueue_String() throws ListException {
        System.out.println("Prueba del metodo enqueue(), de la clase LinkedListQueue< String >");
        String expResult;
        String result;
        LinkedListQueue<String> strQueue = new LinkedListQueue<>(String.class, 5);

        // Prueba que se agrega correctamente a la cola
        strQueue.enqueue("Alma");
        expResult = "Alma";
        result = strQueue.peek();
        assertEquals(expResult, result);

        strQueue.enqueue("Bernardo");
        expResult = "Alma";
        result = strQueue.peek();
        assertEquals(expResult, result);

        // Llena la cola
        strQueue.enqueue("Clara");
        strQueue.enqueue("David");
        strQueue.enqueue("Eva");
        expResult = "Alma";
        result = strQueue.peek();
        assertEquals(expResult, result);
    }

    /**
     * Prueba del metodo dequeue(), de la clase LinkedListQueue< String >.
     */
    @Test
    public void testDequeue_String() throws ListException {
        System.out.println("Prueba del metodo dequeue(), de la clase LinkedListQueue< String >");
        String expResult;
        String result;
        LinkedListQueue<String> strQueue = new LinkedListQueue<>(String.class, 5);

        // Prueba que lanza excepcion si la cola esta vacia
        Exception e = assertThrows(ListException.class,
                () -> strQueue.dequeue());

        // Prueba que se extrae correctamente de la cola
        strQueue.enqueue("Alma");
        expResult = "Alma";
        result = strQueue.dequeue();
        assertEquals(expResult, result);

        strQueue.enqueue("Bernardo");
        strQueue.enqueue("Clara");
        strQueue.enqueue("David");

        expResult = "Bernardo";
        result = strQueue.dequeue();
        assertEquals(expResult, result);
    }

    /**
     * Prueba del metodo peek(), de la clase LinkedListQueue< String >.
     */
    @Test
    public void testPeek_String() throws ListException {
        System.out.println("Prueba del metodo peek(), de la clase LinkedListQueue< String >");
        String expResult;
        String result;
        LinkedListQueue<String> strQueue = new LinkedListQueue<>(String.class, 5);

        // Prueba que lanza excepcion si la cola esta vacia
        Exception e = assertThrows(ListException.class,
                () -> strQueue.peek());

        // Prueba que inspecciona el frente de la cola
        strQueue.enqueue("Alma");
        expResult = "Alma";
        result = strQueue.peek();
        assertEquals(expResult, result);

        strQueue.enqueue("Bernardo");
        expResult = "Alma";
        result = strQueue.peek();
        assertEquals(expResult, result);

        strQueue.enqueue("Clara");
        strQueue.enqueue("David");
        strQueue.enqueue("Eva");
        expResult = "Alma";
        result = strQueue.peek();
        assertEquals(expResult, result);
    }

    @BeforeAll
    public static void setUpClass() {
    }

    @AfterAll
    public static void tearDownClass() {
    }

    @BeforeEach
    public void setUp() {
    }

    @AfterEach
    public void tearDown() {
    }
}
