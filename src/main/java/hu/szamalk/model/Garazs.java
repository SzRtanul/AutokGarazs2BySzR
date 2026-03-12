package hu.szamalk.model;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class Garazs {
    List<Auto> autok;

    public Garazs(){
        autok = new ArrayList<>();
    }

    public Iterator<Auto> getAutok(){
        return autok.iterator();
    }

    public ListIterator<Auto> getPrevAutok(){
        return autok.listIterator(autok.size());
    }

    public Iterator<Auto> getPAutok(){
        return new Iterator<Auto>() {
            int index = autok.size() - 1;
            @Override
            public boolean hasNext() {
                return index >- 1;
            }

            @Override
            public Auto next() {
                return hasNext() ? autok.get(index--) : null;
            }
        };
    }
}
