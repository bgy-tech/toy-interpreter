package interpreter.controller;

import interpreter.model.PrgState;
import interpreter.model.exp.ReadHeapExp;
import interpreter.model.exp.ValueExp;
import interpreter.model.exp.VarExp;
import interpreter.model.stmt.*;
import interpreter.model.type.IntType;
import interpreter.model.type.RefType;
import interpreter.model.value.IValue;
import interpreter.model.value.IntValue;
import interpreter.repository.IRepository;
import interpreter.repository.Repository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ControllerSchedulerTest {

    @Test
    void removeCompletedPrgKeepsOnlyRunningStates(@TempDir Path tempDir) throws Exception {
        PrgState completed = PrgState.of(new NopStmt());
        completed.oneStep(); // stack is now empty

        PrgState running = PrgState.of(new NopStmt());

        IRepository repo = new Repository(running, tempDir.resolve("log.txt").toString());
        Controller controller = new Controller(repo, false);

        List<PrgState> active = controller.removeCompletedPrg(new ArrayList<>(List.of(completed, running)));

        assertEquals(1, active.size());
        assertSame(running, active.getFirst());
    }


    @Test
    void garbageCollectorKeepsHeapAddressReachableOnlyFromChildThread(@TempDir Path tempDir) throws Exception {
        // Parent allocates a -> 10, forks child which allocates b -> 99 and then reads rH(b).
        // Because b exists ONLY in the child's SymTable, GC between rounds must keep b's heap address alive.
        IStmt childBody = new CompStmt(
                new VarDeclStmt("b", new RefType(new IntType())),
                new CompStmt(
                        new NewStmt("b", new ValueExp(new IntValue(99))),
                        new PrintStmt(new ReadHeapExp(new VarExp("b")))
                )
        );

        IStmt program = new CompStmt(
                new VarDeclStmt("a", new RefType(new IntType())),
                new CompStmt(
                        new NewStmt("a", new ValueExp(new IntValue(10))),
                        new CompStmt(
                                new ForkStmt(childBody),
                                new PrintStmt(new ReadHeapExp(new VarExp("a")))
                        )
                )
        );

        PrgState initial = PrgState.of(program);
        IRepository repo = new Repository(initial, tempDir.resolve("gc_log.txt").toString());
        Controller controller = new Controller(repo, false);

        assertDoesNotThrow(controller::allStep);

        List<IValue> out = initial.getOut().toList();
        assertEquals(2, out.size());
        assertTrue(out.contains(new IntValue(10)));
        assertTrue(out.contains(new IntValue(99)));
    }
}