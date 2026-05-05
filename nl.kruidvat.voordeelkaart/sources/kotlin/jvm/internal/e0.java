package kotlin.jvm.internal;

import g40.n;

/* JADX INFO: compiled from: PropertyReference1.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class e0 extends i0 implements g40.n {
    public e0() {
    }

    @Override // kotlin.jvm.internal.f
    protected g40.c computeReflected() {
        return o0.h(this);
    }

    @Override // z30.l
    public Object invoke(Object obj) {
        return get(obj);
    }

    public e0(Object obj, Class cls, String str, String str2, int i11) {
        super(obj, cls, str, str2, i11);
    }

    @Override // g40.l
    /* JADX INFO: renamed from: getGetter */
    public n.a n0() {
        return ((g40.n) getReflected()).n0();
    }
}
