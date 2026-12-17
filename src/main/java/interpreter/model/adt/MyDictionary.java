package interpreter.model.adt;

import interpreter.exceptions.ADTException;
import java.util.Map;
import java.util.HashMap;

public class MyDictionary<K,V> implements IDictionary<K,V>{
    private final Map<K,V> sysTable = new HashMap<>();

    @Override
    public synchronized boolean isDefined(K name) {
      /*  V v = sysTable.get(name);
        return v != null;
        OR:*/
        return sysTable.containsKey(name);
    }

    @Override
    public synchronized V lookup(K name) throws ADTException {
        V v = sysTable.get(name);
        if (v == null)
            throw new ADTException("no name " + name + " is in the SysTable");
        return v;
    }

    @Override
    public synchronized void put(K name, V value) throws ADTException {
        if ( name == null || value == null) throw new ADTException("incorrect input values, try again");
        sysTable.put(name, value);
    }

    @Override
    public synchronized void update(K name, V value) throws ADTException {
        V v = sysTable.get(name);
        if (v == null)
            throw new ADTException("no name " + name + " is in the SysTable");
        sysTable.put(name, value);
    }

    @Override
    public synchronized void remove(K key) throws ADTException {
        if (!sysTable.containsKey(key)) {
            throw new ADTException("key " + key + " not in dictionary");
        }
        sysTable.remove(key);
    }

    @Override
    public synchronized Map<K, V> toMap(){
        return Map.copyOf(sysTable);
    }

    @Override
    public synchronized IDictionary<K, V> copy() {
        MyDictionary<K, V> cloned = new MyDictionary<>();
        cloned.sysTable.putAll(this.sysTable);
        return cloned;

    }

    @Override
    public synchronized String toString(){
        return sysTable.toString();
    }

}
