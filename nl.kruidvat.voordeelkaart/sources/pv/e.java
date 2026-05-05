package pv;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import pv.e;
import vv.a0;

/* JADX INFO: compiled from: BasePath.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class e<B extends e<B>> implements Comparable<B>, Iterable<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final List<String> f61948a;

    e(List<String> list) {
        this.f61948a = list;
    }

    private static int d(String str, String str2) {
        boolean zN = n(str);
        boolean zN2 = n(str2);
        if (zN && !zN2) {
            return -1;
        }
        if (zN || !zN2) {
            return (zN && zN2) ? Long.compare(j(str), j(str2)) : a0.h(str, str2);
        }
        return 1;
    }

    private static long j(String str) {
        return Long.parseLong(str.substring(4, str.length() - 2));
    }

    private static boolean n(String str) {
        return str.startsWith("__id") && str.endsWith("__");
    }

    public B a(String str) {
        ArrayList arrayList = new ArrayList(this.f61948a);
        arrayList.add(str);
        return (B) i(arrayList);
    }

    public B b(B b11) {
        ArrayList arrayList = new ArrayList(this.f61948a);
        arrayList.addAll(b11.f61948a);
        return (B) i(arrayList);
    }

    public abstract String c();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && compareTo((e) obj) == 0;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public int compareTo(@NonNull B b11) {
        int iP = p();
        int iP2 = b11.p();
        for (int i11 = 0; i11 < iP && i11 < iP2; i11++) {
            int iD = d(m(i11), b11.m(i11));
            if (iD != 0) {
                return iD;
            }
        }
        return Integer.compare(iP, iP2);
    }

    public int hashCode() {
        return ((getClass().hashCode() + 37) * 37) + this.f61948a.hashCode();
    }

    abstract B i(List<String> list);

    public boolean isEmpty() {
        return p() == 0;
    }

    @Override // java.lang.Iterable
    @NonNull
    public Iterator<String> iterator() {
        return this.f61948a.iterator();
    }

    public String l() {
        return this.f61948a.get(p() - 1);
    }

    public String m(int i11) {
        return this.f61948a.get(i11);
    }

    public boolean o(B b11) {
        if (p() > b11.p()) {
            return false;
        }
        for (int i11 = 0; i11 < p(); i11++) {
            if (!m(i11).equals(b11.m(i11))) {
                return false;
            }
        }
        return true;
    }

    public int p() {
        return this.f61948a.size();
    }

    public B q(int i11) {
        int iP = p();
        vv.b.c(iP >= i11, "Can't call popFirst with count > length() (%d > %d)", Integer.valueOf(i11), Integer.valueOf(iP));
        return (B) i(this.f61948a.subList(i11, iP));
    }

    public B r() {
        return (B) i(this.f61948a.subList(0, p() - 1));
    }

    public String toString() {
        return c();
    }
}
