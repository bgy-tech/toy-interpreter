package interpreter.model.stmt;

import interpreter.exceptions.MyException;
import interpreter.exceptions.StatementException;
import interpreter.model.PrgState;
import interpreter.model.adt.*;
import interpreter.model.exp.ValueExp;
import interpreter.model.type.IntType;
import interpreter.model.type.RefType;
import interpreter.model.value.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NewStmtTest {

    private PrgState createState(IDictionary<String, IValue> symTable, IHeap heap) {
        return new PrgState(new MyStack<>(), symTable, new MyList<>(), new MyDictionary<>(), heap, new NopStmt());
    }

    @Test
    void testNewStmtValid() throws Exception {
        IDictionary<String, IValue> symTable = new MyDictionary<>();
        IHeap heap = new MyHeap();
        symTable.put("v", new RefValue(0, new IntType()));

        IStmt stmt = new NewStmt("v", new ValueExp(new IntValue(20)));
        stmt.execute(createState(symTable, heap));

        assertEquals(new RefValue(1, new IntType()), symTable.lookup("v"));
        assertEquals(new IntValue(20), heap.get(1));
        assertEquals("new(v, 20)", stmt.toString());
    }

    @Test
    void testNewStmtErrors() throws MyException {
        IDictionary<String, IValue> symTable = new MyDictionary<>();
        IHeap heap = new MyHeap();
        symTable.put("x", new IntValue(10));
        symTable.put("v", new RefValue(0, new IntType()));

        // Undeclared variable
        assertThrows(StatementException.class, () ->
                new NewStmt("missing", new ValueExp(new IntValue(1))).execute(createState(symTable, heap)));

        // Not a reference variable
        assertThrows(StatementException.class, () ->
                new NewStmt("x", new ValueExp(new IntValue(1))).execute(createState(symTable, heap)));

        // Type mismatch (bool into Ref int)
        assertThrows(StatementException.class, () ->
                new NewStmt("v", new ValueExp(new BoolValue(true))).execute(createState(symTable, heap)));
    }
}