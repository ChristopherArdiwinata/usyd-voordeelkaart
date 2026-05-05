package ov;

import pv.k;
import vv.a0;

/* JADX INFO: compiled from: IndexEntry.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class e implements Comparable<e> {
    public static e b(int i11, k kVar, byte[] bArr, byte[] bArr2) {
        return new a(i11, kVar, bArr, bArr2);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(e eVar) {
        int iCompare = Integer.compare(i(), eVar.i());
        if (iCompare != 0) {
            return iCompare;
        }
        int iCompareTo = h().compareTo(eVar.h());
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        int iF = a0.f(c(), eVar.c());
        return iF != 0 ? iF : a0.f(d(), eVar.d());
    }

    public abstract byte[] c();

    public abstract byte[] d();

    public abstract k h();

    public abstract int i();
}
