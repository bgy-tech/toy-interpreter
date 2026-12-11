package interpreter.model;

import interpreter.exceptions.MyException;
import interpreter.exceptions.StatementException;
import interpreter.model.adt.IStack;
import interpreter.model.adt.MyStack;
import interpreter.model.stmt.IStmt;
import interpreter.model.stmt.NopStmt;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PrgStateTest {

    @Test
    void distinctIdsTest(){
        PrgState p1 = PrgState.of(new NopStmt());
        PrgState p2 = PrgState.of(new NopStmt());

        assertNotEquals(p1, p2);
    }

    @Test
    void oneStepOnEmptyStack() throws MyException {
        PrgState p = PrgState.of(new NopStmt());

        assertTrue(p.isNotCompleted());
        assertTrue(p.oneStep().isEmpty());
        assertThrows(StatementException.class, p::oneStep );
    }

    @Test
    void idAppearsInToStringAndLogString() {
        PrgState prg = PrgState.of(new NopStmt());
        String expectedHeader = "Thread Id: " + prg.getId();

        assertTrue(prg.toString().contains(expectedHeader));
        assertTrue(prg.toLogString().startsWith(expectedHeader));
    }
}
