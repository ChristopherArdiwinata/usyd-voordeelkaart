package cv;

import java.util.AbstractMap;
import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.EmptyStackException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: ImmutableSortedMapIterator.java */
/* JADX INFO: loaded from: classes4.dex */
public class d<K, V> implements Iterator<Map.Entry<K, V>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayDeque<j<K, V>> f22791a = new ArrayDeque<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f22792b;

    d(h<K, V> hVar, K k11, Comparator<K> comparator, boolean z11) {
        this.f22792b = z11;
        while (!hVar.isEmpty()) {
            int iCompare = k11 != null ? z11 ? comparator.compare(k11, hVar.getKey()) : comparator.compare(hVar.getKey(), k11) : 1;
            if (iCompare < 0) {
                hVar = z11 ? hVar.a() : hVar.c();
            } else if (iCompare == 0) {
                this.f22791a.push((j) hVar);
                return;
            } else {
                this.f22791a.push((j) hVar);
                hVar = z11 ? hVar.c() : hVar.a();
            }
        }
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Map.Entry<K, V> next() {
        try {
            j<K, V> jVarPop = this.f22791a.pop();
            AbstractMap.SimpleEntry simpleEntry = new AbstractMap.SimpleEntry(jVarPop.getKey(), jVarPop.getValue());
            if (this.f22792b) {
                for (h<K, V> hVarA = jVarPop.a(); !hVarA.isEmpty(); hVarA = hVarA.c()) {
                    this.f22791a.push((j) hVarA);
                }
            } else {
                for (h<K, V> hVarC = jVarPop.c(); !hVarC.isEmpty(); hVarC = hVarC.a()) {
                    this.f22791a.push((j) hVarC);
                }
            }
            return simpleEntry;
        } catch (EmptyStackException unused) {
            throw new NoSuchElementException();
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f22791a.size() > 0;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("remove called on immutable collection");
    }
}
