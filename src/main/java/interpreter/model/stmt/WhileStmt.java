package interpreter.model.stmt;

import interpreter.exceptions.MyException;
import interpreter.exceptions.StatementException;
import interpreter.model.PrgState;
import interpreter.model.exp.IExp;
import interpreter.model.value.BoolValue;
import interpreter.model.value.IValue;

public record WhileStmt(IExp exp, IStmt stmt) implements IStmt{
    @Override
    public PrgState execute(PrgState state) throws MyException {
        IValue v = exp.eval(state.getSymTable(), state.getHeap());
        if (!(v instanceof BoolValue boolVal)) {
            throw new StatementException("while " + exp + " is not a boolean");
        }
        if (boolVal.b()) {
            // v = true
            state.getExeStack().push(this);
            state.getExeStack().push(stmt);
        }
        return state;
    }

    @Override
    public String toString(){
        return "while (" + exp + ") " + stmt;
    }
}
