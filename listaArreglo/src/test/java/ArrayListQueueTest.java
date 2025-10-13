package implementaciones;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import excepciones.ListException;

/**
 * Pruebas unitarias para la clase ArrayListQueue
 *
 * @author angel
 */
public class ArrayListQueueTest {

    public ArrayListQueueTest() {
    }

    /**
     * Prueba del metodo enqueue(), de la clase ArrayListQueue< Integer >.
     */
    @Test
    public void testEnqueue_Integer() throws ListException {
        System.out.println("Prueba del método enqueue(), de la clase ArrayListQueue< Integer >");
        Integer expResult;
        Integer result;
        ArrayListQueue<Integer> intQueue = new ArrayListQueue<>(Integer.class, 5);

        // Agrega elementos a la cola
        intQueue.enqueue(0);
        expResult = 0;
        result = intQueue.peek();
        assertEquals(expResult, result);

        intQueue.enqueue(1);
        expResult = 0; // el primero sigue siendo 0
        result = intQueue.peek();
        assertEquals(expResult, result);

        // Llena la cola
        intQueue.enqueue(2);
        intQueue.enqueue(3);
        intQueue.enqueue(4);

        // Prueba que lanza una excepción si la cola está llena
        Exception e = assertThrows(ListException.class, () -> intQueue.enqueue(5));
    }

    /**
     * Prueba del metodo dequeue(), de la clase ArrayListQueue< Integer >.
     */
    @Test
    public void testDequeue_Integer() throws ListException {
        System.out.println("Prueba del método dequeue(), de la clase ArrayListQueue< Integer >");
        Integer expResult;
        Integer result;
        ArrayListQueue<Integer> intQueue = new ArrayListQueue<>(Integer.class, 5);

        // Prueba que lanza una excepcion si la cola está vacía
        Exception e = assertThrows(ListException.class, () -> intQueue.dequeue());

        // Agrega y extrae elementos de la cola
        intQueue.enqueue(10);
        expResult = 10;
        result = intQueue.dequeue();
        assertEquals(expResult, result);

        intQueue.enqueue(20);
        intQueue.enqueue(30);
        expResult = 20;
        result = intQueue.dequeue();
        assertEquals(expResult, result);
    }

    /**
     * Prueba del método peek(), de la clase ArrayListQueue< Integer >.
     */
    @Test
    public void testPeek_Integer() throws ListException {
        System.out.println("Prueba del método peek(), de la clase ArrayListQueue< Integer >");
        Integer expResult;
        Integer result;
        ArrayListQueue<Integer> intQueue = new ArrayListQueue<>(Integer.class, 5);

        // Prueba que lanza una excepción si la cola está vacía
        Exception e = assertThrows(ListException.class, () -> intQueue.peek());

        // Inserta elementos y revisa el frente sin eliminar
        intQueue.enqueue(100);
        expResult = 100;
        result = intQueue.peek();
        assertEquals(expResult, result);

        intQueue.enqueue(200);
        expResult = 100; // el frente sigue siendo el primero
        result = intQueue.peek();
        assertEquals(expResult, result);
    }

    /**
     * Prueba del metodo empty(), de la clase ArrayListQueue< Integer >.
     */
    @Test
    public void testEmpty_Integer() throws ListException {
        System.out.println("Prueba del método empty(), de la clase ArrayListQueue< Integer >");
        ArrayListQueue<Integer> intQueue = new ArrayListQueue<>(Integer.class, 5);

        assertTrue(intQueue.empty());
        intQueue.enqueue(5);
        assertFalse(intQueue.empty());
        intQueue.dequeue();
        assertTrue(intQueue.empty());
    }

    /**
     * Prueba del metodo enqueue(), de la clase ArrayListQueue< String >.
     */
    @Test
    public void testEnqueue_String() throws ListException {
        System.out.println("Prueba del método enqueue(), de la clase ArrayListQueue< String >");
        String expResult;
        String result;
        ArrayListQueue<String> strQueue = new ArrayListQueue<>(String.class, 5);

        strQueue.enqueue("Alma");
        expResult = "Alma";
        result = strQueue.peek();
        assertEquals(expResult, result);

        strQueue.enqueue("Bernardo");
        expResult = "Alma"; // el primero sigue siendo "Alma"
        result = strQueue.peek();
        assertEquals(expResult, result);

        // Llena la cola
        strQueue.enqueue("Clara");
        strQueue.enqueue("David");
        strQueue.enqueue("Eva");

        // Lanza excepción al intentar agregar más
        Exception e = assertThrows(ListException.class, () -> strQueue.enqueue("Felipe"));
    }

    /**
     * Prueba del metodo dequeue(), de la clase ArrayListQueue< String >.
     */
    @Test
    public void testDequeue_String() throws ListException {
        System.out.println("Prueba del método dequeue(), de la clase ArrayListQueue< String >");
        String expResult;
        String result;
        ArrayListQueue<String> strQueue = new ArrayListQueue<>(String.class, 5);

        // Excepción si está vacía
        Exception e = assertThrows(ListException.class, () -> strQueue.dequeue());

        // Inserta y extrae
        strQueue.enqueue("Alma");
        expResult = "Alma";
        result = strQueue.dequeue();
        assertEquals(expResult, result);

        strQueue.enqueue("Bernardo");
        strQueue.enqueue("Clara");
        expResult = "Bernardo";
        result = strQueue.dequeue();
        assertEquals(expResult, result);
    }

    /**
     * Prueba del metodo peek(), de la clase ArrayListQueue< String >.
     */
    @Test
    public void testPeek_String() throws ListException {
        System.out.println("Prueba del método peek(), de la clase ArrayListQueue< String >");
        String expResult;
        String result;
        ArrayListQueue<String> strQueue = new ArrayListQueue<>(String.class, 5);

        // excepcion si está vacía
        Exception e = assertThrows(ListException.class, () -> strQueue.peek());

        // Inserta y revisa frente
        strQueue.enqueue("Alma");
        expResult = "Alma";
        result = strQueue.peek();
        assertEquals(expResult, result);

        strQueue.enqueue("Bernardo");
        expResult = "Alma"; // el frente no cambia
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
