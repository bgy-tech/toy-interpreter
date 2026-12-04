package interpreter.model.exp;

import interpreter.exceptions.ExpressionException;
import interpreter.exceptions.MyException;
import interpreter.model.adt.*;
import interpreter.model.type.IntType;
import interpreter.model.type.RefType;
import interpreter.model.value.IValue;
import interpreter.model.value.IntValue;
import interpreter.model.value.RefValue;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ReadHeapExpTest {

    @Test
    void testReadHeapValidAndNested() throws Exception {
        IDictionary<String, IValue> symTable = new MyDictionary<>();
        IHeap heap = new MyHeap();

        int addr1 = heap.allocate(new IntValue(20));
        int addr2 = heap.allocate(new RefValue(addr1, new IntType()));
        symTable.put("v", new RefValue(addr1, new IntType()));
        symTable.put("a", new RefValue(addr2, new RefType(new IntType())));

        IExp singleRead = new ReadHeapExp(new VarExp("v"));
        assertEquals(new IntValue(20), singleRead.eval(symTable, heap));

        IExp nestedRead = new ReadHeapExp(new ReadHeapExp(new VarExp("a")));
        assertEquals(new IntValue(20), nestedRead.eval(symTable, heap));
        assertEquals("rH(v)", singleRead.toString());
    }

    @Test
    void testReadHeapErrors() throws MyException {
        IDictionary<String, IValue> symTable = new MyDictionary<>();
        IHeap heap = new MyHeap();
        symTable.put("uninit", new RefValue(0, new IntType()));

        // Not a RefValue
        assertThrows(ExpressionException.class, () ->
                new ReadHeapExp(new ValueExp(new IntValue(5))).eval(symTable, heap));

        // Address 0 not in heap
        assertThrows(ExpressionException.class, () ->
                new ReadHeapExp(new VarExp("uninit")).eval(symTable, heap));
    }
}