package pv;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: DocumentKey.java */
/* JADX INFO: loaded from: classes4.dex */
public final class k implements Comparable<k> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Comparator<k> f61954b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final cv.e<k> f61955c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t f61956a;

    static {
        Comparator<k> comparator = new Comparator() { // from class: pv.j
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((k) obj).compareTo((k) obj2);
            }
        };
        f61954b = comparator;
        f61955c = new cv.e<>(Collections.EMPTY_LIST, comparator);
    }

    private k(t tVar) {
        vv.b.c(o(tVar), "Not a document key path: %s", tVar);
        this.f61956a = tVar;
    }

    public static Comparator<k> a() {
        return f61954b;
    }

    public static k c() {
        return j(Collections.EMPTY_LIST);
    }

    public static cv.e<k> d() {
        return f61955c;
    }

    public static k h(String str) {
        t tVarW = t.w(str);
        boolean z11 = false;
        if (tVarW.p() > 4 && tVarW.m(0).equals("projects") && tVarW.m(2).equals("databases") && tVarW.m(4).equals("documents")) {
            z11 = true;
        }
        vv.b.c(z11, "Tried to parse an invalid key: %s", tVarW);
        return i(tVarW.q(5));
    }

    public static k i(t tVar) {
        return new k(tVar);
    }

    public static k j(List<String> list) {
        return new k(t.v(list));
    }

    public static boolean o(t tVar) {
        return tVar.p() % 2 == 0;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(@NonNull k kVar) {
        return this.f61956a.compareTo(kVar.f61956a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k.class != obj.getClass()) {
            return false;
        }
        return this.f61956a.equals(((k) obj).f61956a);
    }

    public int hashCode() {
        return this.f61956a.hashCode();
    }

    public String k() {
        return this.f61956a.m(r0.p() - 2);
    }

    public t l() {
        return this.f61956a.r();
    }

    public String m() {
        return this.f61956a.l();
    }

    public t n() {
        return this.f61956a;
    }

    public String toString() {
        return this.f61956a.toString();
    }
}
