package interpreter.model.adt;

import interpreter.exceptions.ADTException;

import java.util.ArrayList;
import java.util.List;

public class MyList<T> implements IList<T> {
    ArrayList<T> out = new ArrayList<>();

    @Override
    public synchronized void add(T v) throws ADTException {
        if (v == null) throw new ADTException("Expression cant be null, try again!");
        out.add(v);
    }

    @Override
    public synchronized T get(int index) throws ADTException {
        if (out.size() <= index || index < 0){
            throw new ADTException("Index does not exist, try again!");
        }
        return out.get(index);

    }

    @Override
    public synchronized int size() {
        return out.size();
    }

    @Override
    public synchronized List<T> toList(){
        return List.copyOf(this.out);
    }
    @Override
    public synchronized String toString(){
        return out.toString();
    }
}
