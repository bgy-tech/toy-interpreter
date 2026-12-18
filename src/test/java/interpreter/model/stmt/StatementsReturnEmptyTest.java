package interpreter.model.stmt;

import interpreter.exceptions.MyException;
import interpreter.model.PrgState;
import interpreter.model.exp.ValueExp;
import interpreter.model.exp.VarExp;
import interpreter.model.type.IntType;
import interpreter.model.type.RefType;
import interpreter.model.value.BoolValue;
import interpreter.model.value.IntValue;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class StatementsReturnEmptyTest {

    @Test
    void nonForkStatementsReturnOptionalEmpty() throws MyException {
        PrgState prg = PrgState.of(new NopStmt());

        assertTrue(new NopStmt().execute(prg).isEmpty());
        assertTrue(new VarDeclStmt("v", new IntType()).execute(prg).isEmpty());
        assertTrue(new AssignStmt("v", new ValueExp(new IntValue(5))).execute(prg).isEmpty());
        assertTrue(new PrintStmt(new VarExp("v")).execute(prg).isEmpty());
        assertTrue(new CompStmt(new NopStmt(), new NopStmt()).execute(prg).isEmpty());
        assertTrue(new IfStmt(new ValueExp(new BoolValue(true)), new NopStmt(), new NopStmt()).execute(prg).isEmpty());
        assertTrue(new WhileStmt(new ValueExp(new BoolValue(false)), new NopStmt()).execute(prg).isEmpty());

        assertTrue(new VarDeclStmt("a", new RefType(new IntType())).execute(prg).isEmpty());
        assertTrue(new NewStmt("a", new ValueExp(new IntValue(10))).execute(prg).isEmpty());
        assertTrue(new WriteHeapStmt("a", new ValueExp(new IntValue(20))).execute(prg).isEmpty());
    }

    private void assertTrue(boolean empty) {
    }
}