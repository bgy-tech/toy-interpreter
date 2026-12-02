package interpreter.model.adt;

import interpreter.exceptions.ADTException;
import interpreter.model.type.IntType;
import interpreter.model.value.IValue;
import interpreter.model.value.IntValue;
import interpreter.model.value.RefValue;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class MyHeapTest {
    private IHeap heap;

    @BeforeEach
    void Setup(){
        heap = new MyHeap();
    }

    @Test
    void adressingTest()throws ADTException{
        IntValue five = new IntValue(5);
        int addrFive = heap.allocate(five);
        IntValue four = new IntValue(4);
        RefValue ref = new RefValue(addrFive, new IntType());

        assertEquals(1, addrFive);
        assertEquals(2,heap.allocate(four));
        assertEquals(3,heap.allocate(ref));
        assertEquals(five, heap.get(1));

    }

    @Test
    void readingMissingAddrTest(){
        IntValue five = new IntValue(5);
        int addrFive = heap.allocate(five);
        var exc = assertThrows(ADTException.class, ()->heap.get(2));
        assertEquals("missing adress", exc.getMessage());

    }
    @Test
    void updateTest() throws ADTException{
        IntValue five = new IntValue(5);
        int addrFive = heap.allocate(five);
        assertEquals(five, heap.get(addrFive));

        IntValue four =  new IntValue(4);
        heap.update(addrFive, four);
        assertEquals(four, heap.get(addrFive));

        var exception = assertThrows(ADTException.class, ()->heap.update(10, five));
        assertEquals("missing adress",exception.getMessage());
    }


}
