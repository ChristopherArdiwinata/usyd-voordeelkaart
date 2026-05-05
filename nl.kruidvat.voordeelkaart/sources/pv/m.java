package pv;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: compiled from: DocumentSet.java */
/* JADX INFO: loaded from: classes4.dex */
public final class m implements Iterable<h> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final cv.c<k, h> f61958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final cv.e<h> f61959b;

    private m(cv.c<k, h> cVar, cv.e<h> eVar) {
        this.f61958a = cVar;
        this.f61959b = eVar;
    }

    public static /* synthetic */ int a(Comparator comparator, h hVar, h hVar2) {
        int iCompare = comparator.compare(hVar, hVar2);
        return iCompare == 0 ? h.f61952a.compare(hVar, hVar2) : iCompare;
    }

    public static m b(final Comparator<h> comparator) {
        return new m(i.a(), new cv.e(Collections.EMPTY_LIST, new Comparator() { // from class: pv.l
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return m.a(comparator, (h) obj, (h) obj2);
            }
        }));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m.class != obj.getClass()) {
            return false;
        }
        m mVar = (m) obj;
        if (size() != mVar.size()) {
            return false;
        }
        Iterator<h> it = iterator();
        Iterator<h> it2 = mVar.iterator();
        while (it.hasNext()) {
            if (!it.next().equals(it2.next())) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int iHashCode = 0;
        for (h hVar : this) {
            iHashCode = (((iHashCode * 31) + hVar.getKey().hashCode()) * 31) + hVar.getData().hashCode();
        }
        return iHashCode;
    }

    @Override // java.lang.Iterable
    @NonNull
    public Iterator<h> iterator() {
        return this.f61959b.iterator();
    }

    public int size() {
        return this.f61958a.size();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("[");
        boolean z11 = true;
        for (h hVar : this) {
            if (z11) {
                z11 = false;
            } else {
                sb2.append(", ");
            }
            sb2.append(hVar);
        }
        sb2.append("]");
        return sb2.toString();
    }
}
