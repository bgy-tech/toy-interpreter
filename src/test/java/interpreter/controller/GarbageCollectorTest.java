package interpreter.controller;

import interpreter.model.type.IntType;
import interpreter.model.type.RefType;
import interpreter.model.value.IValue;
import interpreter.model.value.IntValue;
import interpreter.model.value.RefValue;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class GarbageCollectorTest {

    @Test
    void testReachableAddressesChainAndGarbage() {
        // Heap: 1 -> 20, 2 -> (1, int), 3 -> (2, Ref int), 4 -> 99 (unreachable)
        Map<Integer, IValue> heap = Map.of(
                1, new IntValue(20),
                2, new RefValue(1, new IntType()),
                3, new RefValue(2, new RefType(new IntType())),
                4, new IntValue(99)
        );

        assertEquals(Set.of(1, 2, 3), GarbageCollector.reachableAddresses(Set.of(3), heap));
    }

    @Test
    void testSafeVsUnsafeGarbageCollector() {
        List<IValue> symTableValues = List.of(
                new RefValue(3, new IntType()),
                new RefValue(2, new RefType(new IntType()))
        );
        Map<Integer, IValue> heap = Map.of(
                1, new IntValue(20),
                2, new RefValue(1, new IntType()),
                3, new IntValue(30),
                4, new IntValue(99)
        );

        Set<Integer> symAddrs = GarbageCollector.getAddrFromSymTable(symTableValues);
        assertEquals(Set.of(2, 3), symAddrs);

        Map<Integer, IValue> unsafeResult = GarbageCollector.unsafeGarbageCollector(symAddrs, heap);
        assertFalse(unsafeResult.containsKey(1));

        Map<Integer, IValue> safeResult = GarbageCollector.safeGarbageCollector(symAddrs, heap);
        assertEquals(Set.of(1, 2, 3), safeResult.keySet());
        assertFalse(safeResult.containsKey(4));
    }
}