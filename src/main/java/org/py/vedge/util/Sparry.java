package org.py.vedge.util;
//
//                      .d88b. 88d8b. .d88b.        88d8b. dP  dP
//                      88  88 88     88  88   \\   88  88 88  88
//                      `888P' dP     `88P88   //   88Y8P' `88P88
//         .d88888b                    oooP`        dP      oooP`
//         88.    "'
//         `Y88888b. 88d888b. .d8888b. 88d888b. 88d888b. dP    dP
//               `8b 88'  `88 88'  `88 88'  `88 88'  `88 88    88
//         d8'   .8P 88.  .88 88.  .88 88       88       88.  .88
//          Y88888P  88Y888P' `88888P8 dP       dP       `8888P88
//                   88                                       .88
//                   dP                                   d8888P
//
//          The very very special array
//          Generation 2, est. 2024
//
//          (Pronounced SPAR-ree, any other pronunciation is punishable by death)


import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.function.Function;

@SuppressWarnings("unchecked")
public class Sparry<T> implements Iterable<T> {


    public int length = 0;
    private T[] v = (T[]) new Object[0]; // TODO: this is broken (it always is)


    public Sparry(T... a) {
        v = a;
        length = a != null ? a.length : 0;
    }
    public Sparry(Sparry<T> a) {
        addAll(a);
    }

    public Sparry() {}


    public T[] toArray() {
        return v;
    }


    public Sparry<T> add(T item) {
        T[] n = (T[]) new Object[v.length+1];
        System.arraycopy(v, 0, n, 0, v.length);
        n[v.length] = item;
        v = n;
        length = v.length;
        return this;
    }
    public Sparry<T> addAll(T... items) {
        for(T i : items) add(i);
        return this;
    }
    public Sparry<T> addAll(Sparry<T> items) {
        items.forEach(this::add);
        return this;
    }
    public Sparry<T> insert(T item, int index) {
        add(get(length-1));
        for(int i = length-2; i >= index; i--) {
            set(i+1,get(i));
        }
        set(index,item);
        return this;
    }

    public Sparry<T> remove(int index) {
        if(index == -1) return this;
        if(v.length == 0) return this;
        T[] n = (T[]) new Object[v.length-1];
        int f = 0;
        for(int i = 0; i < v.length-1; i++) {
            if(i == index) i++;
            n[f] = v[i];
            f++;
        }
        v = n;
        length = v.length;
        return this;
    }
    public Sparry<T> remove(T object) {
        remove(indexOf(object));
        return this;
    }


    public T get(int index) {
        try {
            return v[index];
        } catch(Exception ignored) {
            return null;
        }
    }
    public int indexOf(T object) {
        for(int i = 0; i < v.length; i++) if(Objects.equals(v[i],object)) return i;
        return -1;
    }

    public Sparry<T> set(int index, T value) {
        v[index] = value;
        return this;
    }


    public void clear() {
        v = (T[]) new Object[0];
        length = 0;
    }


    public boolean contains(T value) {
        for(T t : v) if(Objects.equals(t, value)) return true;
        return false;
    }
    public int length() {
        return v.length;
    }

    public String join(String joiner) {
        StringBuilder output = new StringBuilder();
        for(int i = 0; i < length; i++) {
            output.append(get(i));
            if(i != length-1) output.append(joiner);
        }
        return output.toString();
    }

    public Sparry<T> map(Function<T,T> function) {
        for(int i = 0; i < length; i++) v[i] = function.apply(v[i]);
        return this;
    }

    public Sparry<T> mergeWith(Sparry<T>... sparries) {
        new Sparry<>(sparries).forEach(s -> s.forEach(this::add));
        return this;
    }

    @Override
    public String toString() {
        StringBuilder r = new StringBuilder("[ ");
        for(int i = 0; i < v.length; i++) {
            r.append(v[i]).append(( i != v.length - 1 ) ? ", " : "");
        }
        r.append(" ]");
        return r.toString();
    }

    @Override
    public Iterator<T> iterator() {
        return new CustomIterator();
    }

    private class CustomIterator implements Iterator<T> {

        private int index = 0;

        @Override
        public boolean hasNext() {
            return index < length;
        }

        @Override
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException("No more elements");
            }
            return v[index++];
        }

        @Override
        public void remove() {
            throw new UnsupportedOperationException("Remove not supported");
        }
    }

}
