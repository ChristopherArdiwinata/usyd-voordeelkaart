package pv;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import pv.p;

/* JADX INFO: compiled from: FieldIndex.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static b f61960a = b.a(0, a.f61962a);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Comparator<p> f61961b = new Comparator() { // from class: pv.n
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return p.a((p) obj, (p) obj2);
        }
    };

    /* JADX INFO: compiled from: FieldIndex.java */
    public static abstract class a implements Comparable<a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f61962a = c(v.f61980b, k.c(), -1);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Comparator<r> f61963b = new Comparator() { // from class: pv.o
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return p.a.d((r) obj).compareTo(p.a.d((r) obj2));
            }
        };

        public static a c(v vVar, k kVar, int i11) {
            return new pv.b(vVar, kVar, i11);
        }

        public static a d(h hVar) {
            return c(hVar.h(), hVar.getKey(), -1);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int compareTo(a aVar) {
            int iCompareTo = j().compareTo(aVar.j());
            if (iCompareTo != 0) {
                return iCompareTo;
            }
            int iCompareTo2 = h().compareTo(aVar.h());
            return iCompareTo2 != 0 ? iCompareTo2 : Integer.compare(i(), aVar.i());
        }

        public abstract k h();

        public abstract int i();

        public abstract v j();
    }

    /* JADX INFO: compiled from: FieldIndex.java */
    public static abstract class b {
        public static b a(long j11, a aVar) {
            return new pv.c(j11, aVar);
        }

        public static b b(long j11, v vVar, k kVar, int i11) {
            return a(j11, a.c(vVar, kVar, i11));
        }

        public abstract a c();

        public abstract long d();
    }

    /* JADX INFO: compiled from: FieldIndex.java */
    public static abstract class c implements Comparable<c> {

        /* JADX INFO: compiled from: FieldIndex.java */
        public enum a {
            ASCENDING,
            DESCENDING,
            CONTAINS
        }

        public static c b(q qVar, a aVar) {
            return new d(qVar, aVar);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            int iCompareTo = c().compareTo(cVar.c());
            return iCompareTo != 0 ? iCompareTo : d().compareTo(cVar.d());
        }

        public abstract q c();

        public abstract a d();
    }

    public static /* synthetic */ int a(p pVar, p pVar2) {
        int iCompareTo = pVar.d().compareTo(pVar2.d());
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        Iterator<c> it = pVar.h().iterator();
        Iterator<c> it2 = pVar2.h().iterator();
        while (it.hasNext() && it2.hasNext()) {
            int iCompareTo2 = it.next().compareTo(it2.next());
            if (iCompareTo2 != 0) {
                return iCompareTo2;
            }
        }
        return Boolean.compare(it.hasNext(), it2.hasNext());
    }

    public static p b(int i11, String str, List<c> list, b bVar) {
        return new pv.a(i11, str, list, bVar);
    }

    public c c() {
        for (c cVar : h()) {
            if (cVar.d().equals(c.a.CONTAINS)) {
                return cVar;
            }
        }
        return null;
    }

    public abstract String d();

    public List<c> e() {
        ArrayList arrayList = new ArrayList();
        for (c cVar : h()) {
            if (!cVar.d().equals(c.a.CONTAINS)) {
                arrayList.add(cVar);
            }
        }
        return arrayList;
    }

    public abstract int f();

    public abstract b g();

    public abstract List<c> h();
}
