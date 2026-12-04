package interpreter.model.stmt;

import interpreter.exceptions.MyException;
import interpreter.exceptions.StatementException;
import interpreter.model.PrgState;
import interpreter.model.adt.*;
import interpreter.model.exp.ValueExp;
import interpreter.model.type.IntType;
import interpreter.model.value.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WriteHeapStmtTest {

    private PrgState createState(IDictionary<String, IValue> symTable, IHeap heap) {
        return new PrgState(new MyStack<>(), symTable, new MyList<>(), new MyDictionary<>(), heap, new NopStmt());
    }

    @Test
    void testWriteHeapValid() throws Exception {
        IDictionary<String, IValue> symTable = new MyDictionary<>();
        IHeap heap = new MyHeap();
        int addr = heap.allocate(new IntValue(20));
        symTable.put("v", new RefValue(addr, new IntType()));

        IStmt stmt = new WriteHeapStmt("v", new ValueExp(new IntValue(30)));
        stmt.execute(createState(symTable, heap));

        assertEquals(new IntValue(30), heap.get(addr));
        assertEquals("wH(v, 30)", stmt.toString());
    }

    @Test
    void testWriteHeapErrors() throws MyException {
        IDictionary<String, IValue> symTable = new MyDictionary<>();
        IHeap heap = new MyHeap();
        int addr = heap.allocate(new IntValue(20));
        symTable.put("x", new IntValue(5));
        symTable.put("uninit", new RefValue(0, new IntType()));
        symTable.put("v", new RefValue(addr, new IntType()));

        // Undeclared
        assertThrows(StatementException.class, () ->
                new WriteHeapStmt("missing", new ValueExp(new IntValue(1))).execute(createState(symTable, heap)));

        // Not a reference
        assertThrows(StatementException.class, () ->
                new WriteHeapStmt("x", new ValueExp(new IntValue(1))).execute(createState(symTable, heap)));

        // Address 0 not in heap
        assertThrows(StatementException.class, () ->
                new WriteHeapStmt("uninit", new ValueExp(new IntValue(1))).execute(createState(symTable, heap)));

        // Type mismatch
        assertThrows(StatementException.class, () ->
                new WriteHeapStmt("v", new ValueExp(new BoolValue(true))).execute(createState(symTable, heap)));
    }
}