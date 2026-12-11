package interpreter.controller;

import interpreter.exceptions.MyException;
import interpreter.exceptions.StatementException;
import interpreter.model.PrgState;
import interpreter.model.adt.IStack;
import interpreter.model.stmt.IStmt;
import interpreter.repository.IRepository;

import static interpreter.controller.GarbageCollector.*;

public class Controller {
    private IRepository repo;
    private boolean displayFlag;

    public Controller(IRepository repo, boolean displayFlag) {
        this.repo = repo;
        this.displayFlag = displayFlag;
    }
/*
    public PrgState oneStep(PrgState state) throws MyException {
        IStack<IStmt> stk = state.getExeStack();
        if (stk.isEmpty()) {
            throw new StatementException("program state stack is empty");
        }
        IStmt crtStmt = stk.pop();
        return crtStmt.execute(state);
    }*/



    public void allStep() throws MyException {
        PrgState prg = repo.getPrgList().getFirst();;
        repo.logPrgStateExec(prg);
        display(prg);

        while (!prg.getExeStack().isEmpty()) {
            prg.oneStep();
            repo.logPrgStateExec(prg);
            prg.getHeap().setContent(safeGarbageCollector(
                    getAddrFromSymTable(prg.getSymTable().toMap().values()),
                    prg.getHeap().getContent()));
            repo.logPrgStateExec(prg);
            display(prg);
        }
    }

    private void display(PrgState state) {
        if (displayFlag) {
            System.out.println(state.toString());
        }
    }
}