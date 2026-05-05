package hp;

/* JADX INFO: compiled from: IdentityEqualityType.java */
/* JADX INFO: loaded from: classes4.dex */
abstract class f extends n {
    protected f(Class<?> cls, o oVar, ro.k kVar, ro.k[] kVarArr, int i11, Object obj, Object obj2, boolean z11) {
        super(cls, oVar, kVar, kVarArr, i11, obj, obj2, z11);
    }

    @Override // ro.k
    public final boolean equals(Object obj) {
        return obj == this;
    }

    @Override // ro.k
    public final int hashCode() {
        return System.identityHashCode(this);
    }
}
