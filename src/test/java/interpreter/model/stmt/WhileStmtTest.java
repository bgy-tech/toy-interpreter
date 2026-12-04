package interpreter.model.stmt;

import interpreter.exceptions.StatementException;
import interpreter.model.PrgState;
import interpreter.model.adt.*;
import interpreter.model.exp.*;
import interpreter.model.value.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WhileStmtTest {

    private PrgState createState(IStack<IStmt> stack, IDictionary<String, IValue> symTable) throws Exception {
        PrgState state = new PrgState(stack, symTable, new MyList<>(), new MyDictionary<>(), new MyHeap(), new NopStmt());
        stack.pop(); // remove the dummy NopStmt pushed by PrgState constructor
        return state;
    }

    @Test
    void testWhileTruePushesBodyAndLoop() throws Exception {
        IStack<IStmt> stack = new MyStack<>();
        IDictionary<String, IValue> symTable = new MyDictionary<>();
        symTable.put("v", new IntValue(2));

        IStmt body = new AssignStmt("v", new ArithExp(ArithOp.SUB, new VarExp("v"), new ValueExp(new IntValue(1))));
        IStmt whileStmt = new WhileStmt(
                new RelationalExp(RelOp.GT, new VarExp("v"), new ValueExp(new IntValue(0))),
                body
        );

        whileStmt.execute(createState(stack, symTable));

        assertEquals(body, stack.pop());
        assertEquals(whileStmt, stack.pop());
        assertTrue(stack.isEmpty());
    }

    @Test
    void testWhileFalseEndsLoop() throws Exception {
        IStack<IStmt> stack = new MyStack<>();
        IDictionary<String, IValue> symTable = new MyDictionary<>();
        symTable.put("v", new IntValue(0));

        IStmt whileStmt = new WhileStmt(
                new RelationalExp(RelOp.GT, new VarExp("v"), new ValueExp(new IntValue(0))),
                new NopStmt()
        );

        whileStmt.execute(createState(stack, symTable));
        assertTrue(stack.isEmpty());
    }

    @Test
    void testWhileNonBooleanThrows() {
        IStack<IStmt> stack = new MyStack<>();
        IDictionary<String, IValue> symTable = new MyDictionary<>();
        IStmt badWhile = new WhileStmt(new ValueExp(new IntValue(1)), new NopStmt());

        assertThrows(StatementException.class, () -> badWhile.execute(createState(stack, symTable)));
    }
}