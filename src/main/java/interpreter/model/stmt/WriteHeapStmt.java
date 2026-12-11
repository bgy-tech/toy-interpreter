package interpreter.model.stmt;

import interpreter.exceptions.MyException;
import interpreter.exceptions.StatementException;
import interpreter.model.PrgState;
import interpreter.model.exp.IExp;
import interpreter.model.value.IValue;
import interpreter.model.value.RefValue;

import java.util.Optional;


public record WriteHeapStmt(String varName, IExp exp) implements IStmt {
    /*
    *Ex: symTable: (varName, Ref(1, int))
    * heap: (1, 20)  => update 20 -> 30 =>
    * check varName,
    * value = exp.eval
    * check: is symTable.lookup(varName) a refValue ?
    * check refValue: 1. addr - is on heap?
    *                 2. value -equals with type of locationType?
    * */
    @Override
    public Optional<PrgState> execute(PrgState state) throws MyException {
        if (!(state.getSymTable().isDefined(varName))){
            throw new StatementException("wH: "+ varName + "is not defined");
        }

        if (!(state.getSymTable().lookup(varName) instanceof RefValue ref)) {
            throw new StatementException("wH: "+ varName +" is not a reference");
        }

        int address = ref.address();
        if (!(state.getHeap().isDefined(address))){
            throw new StatementException("wH: address "+ address +" is not defined in the heap");
        }
        IValue updateVal = exp.eval(state.getSymTable(), state.getHeap());

        if (!(updateVal.getType().equals(ref.locationType()))){
            throw new StatementException("wH: new: " + exp + " has type " + updateVal.getType()
                    + ", expected " + ref.locationType());
        }


        state.getHeap().update(address, updateVal);
        return Optional.empty();
    }
    @Override
    public String toString(){
        return "wH(" + varName + ", " + exp + ")";
    }
}
