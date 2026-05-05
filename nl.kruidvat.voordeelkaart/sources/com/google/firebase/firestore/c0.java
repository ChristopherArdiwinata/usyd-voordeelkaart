package com.google.firebase.firestore;

/* JADX INFO: compiled from: SetOptions.java */
/* JADX INFO: loaded from: classes4.dex */
public final class c0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final c0 f19070c = new c0(false, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final c0 f19071d = new c0(true, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f19072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final qv.d f19073b;

    private c0(boolean z11, qv.d dVar) {
        vv.s.a(dVar == null || z11, "Cannot specify a fieldMask for non-merge sets()", new Object[0]);
        this.f19072a = z11;
        this.f19073b = dVar;
    }

    public qv.d a() {
        return this.f19073b;
    }

    boolean b() {
        return this.f19072a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c0.class == obj.getClass()) {
            c0 c0Var = (c0) obj;
            if (this.f19072a != c0Var.f19072a) {
                return false;
            }
            qv.d dVar = this.f19073b;
            qv.d dVar2 = c0Var.f19073b;
            if (dVar != null) {
                return dVar.equals(dVar2);
            }
            if (dVar2 == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i11 = (this.f19072a ? 1 : 0) * 31;
        qv.d dVar = this.f19073b;
        return i11 + (dVar != null ? dVar.hashCode() : 0);
    }
}
