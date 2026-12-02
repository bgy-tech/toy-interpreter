package interpreter.model.value;

import interpreter.exceptions.MyException;
import interpreter.model.PrgState;
import interpreter.model.stmt.NopStmt;
import interpreter.model.stmt.VarDeclStmt;
import interpreter.model.type.IntType;
import interpreter.model.type.RefType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

public class RefValueTest {
    @Test
    void defaultValueTest(){
        RefType refType = new RefType(new IntType());
         IValue val = refType.defaultValue();

        IValue otherVal = new RefValue(0, new IntType());
        assertEquals(otherVal, val);
        assertEquals(otherVal.hashCode(), val.hashCode());
    }

    @Test
    void refValueTypeAndToStringTest(){
        RefValue val = new RefValue(1, new IntType());
        assertEquals(new RefType(new IntType()), val.getType());
        assertEquals("(1, int)" ,val.toString());
    }

    @Test
    void nestedTypesTest(){
        RefType ref = new RefType(new IntType());
        RefType nested1 = new RefType(ref);
        RefType nested2 = new RefType(new RefType(new IntType()));

        assertEquals( "Ref(" + "Ref(" + "int" + ")" + ")", nested1.toString());
        assertEquals(nested1.hashCode(), nested2.hashCode());
        assertNotEquals(ref.toString(), nested1.toString());
    }

    @Test
    void varDeclDefaultValueTest() throws MyException {
        PrgState state = PrgState.of(new NopStmt());
        new VarDeclStmt("v", new RefType(new IntType())).execute(state);
        assertEquals(new RefValue(0, new IntType()), state.getSymTable().lookup("v"));
    }
}

