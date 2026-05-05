package cj0;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;
import org.jsoup.nodes.t;

/* JADX INFO: compiled from: Nodes.java */
/* JADX INFO: loaded from: classes6.dex */
public class j<T extends t> extends ArrayList<T> {
    public j() {
    }

    public String a() {
        return (String) stream().map(new Function() { // from class: cj0.i
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((t) obj).O();
            }
        }).collect(aj0.t.s("\n"));
    }

    public j<T> b() {
        Iterator<T> it = iterator();
        while (it.hasNext()) {
            it.next().Y();
        }
        return this;
    }

    public T c(int i11) {
        T t11 = (T) super.remove(i11);
        t11.Y();
        return t11;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        b();
        super.clear();
    }

    public T d(int i11, T t11) {
        zi0.b.i(t11);
        T t12 = (T) super.set(i11, t11);
        t12.f0(t11);
        return t12;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        int iIndexOf = super.indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        c(iIndexOf);
        return true;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.ArrayList, java.util.Collection
    public boolean removeIf(Predicate<? super T> predicate) {
        Iterator<T> it = iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            if (predicate.test(it.next())) {
                it.remove();
                z11 = true;
            }
        }
        return z11;
    }

    @Override // java.util.ArrayList, java.util.List
    public void replaceAll(UnaryOperator<T> unaryOperator) {
        for (int i11 = 0; i11 < size(); i11++) {
            d(i11, (t) unaryOperator.apply(get(i11)));
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection<?> collection) {
        Iterator<T> it = iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                it.remove();
                z11 = true;
            }
        }
        return z11;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return a();
    }

    public j(int i11) {
        super(i11);
    }
}
