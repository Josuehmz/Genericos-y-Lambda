package edu.estadisticas;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

/**
 * Tests unitarios para la clase CustomLinkedList.
 * Verifica que la implementación personalizada sea compatible con la API de Collections de Java.
 * 
 * @author Josué
 */
class CustomLinkedListTest {
    
    private CustomLinkedList<Double> list;
    
    @BeforeEach
    void setUp() {
        list = new CustomLinkedList<>();
    }
    
    @Test
    void testBasicOperations() {
        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
        
        assertTrue(list.add(1.0));
        list.add(2.0);
        list.add(3.0);
        
        assertEquals(3, list.size());
        assertEquals(1.0, list.get(0));
        assertEquals(2.0, list.get(1));
        assertEquals(3.0, list.get(2));
    }
    
    @Test
    void testAddRemoveOperations() {
        list.add(1.0);
        list.add(2.0);
        list.add(3.0);
        
        assertTrue(list.remove(Double.valueOf(2.0)));
        assertEquals(2, list.size());
        assertEquals(1.0, list.get(0));
        assertEquals(3.0, list.get(1));
    }
    
    @Test
    void testIterator() {
        list.add(1.0);
        list.add(2.0);
        list.add(3.0);
        
        Iterator<Double> iterator = list.iterator();
        assertTrue(iterator.hasNext());
        assertEquals(1.0, iterator.next());
        assertEquals(2.0, iterator.next());
        assertEquals(3.0, iterator.next());
        assertFalse(iterator.hasNext());
    }
    
    @Test
    void testCollectionsAPICompatibility() {
        list.add(3.0);
        list.add(1.0);
        list.add(2.0);
        
        Collections.sort(list);
        
        assertEquals(1.0, list.get(0));
        assertEquals(2.0, list.get(1));
        assertEquals(3.0, list.get(2));
    }
    
    @Test 
    void testIndexOutOfBounds() {
        list.add(1.0);
        
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(1));
    }
}