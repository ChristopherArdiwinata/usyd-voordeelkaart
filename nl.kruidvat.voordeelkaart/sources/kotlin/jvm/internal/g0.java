package kotlin.jvm.internal;

import g40.o;

/* JADX INFO: compiled from: PropertyReference2.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class g0 extends i0 implements g40.o {
    public g0() {
    }

    @Override // kotlin.jvm.internal.f
    protected g40.c computeReflected() {
        return o0.i(this);
    }

    @Override // z30.p
    public Object invoke(Object obj, Object obj2) {
        return z(obj, obj2);
    }

    public g0(Class cls, String str, String str2, int i11) {
        super(f.NO_RECEIVER, cls, str, str2, i11);
    }

    @Override // g40.l
    /* JADX INFO: renamed from: getGetter */
    public o.a n0() {
        return ((g40.o) getReflected()).n0();
    }
}
