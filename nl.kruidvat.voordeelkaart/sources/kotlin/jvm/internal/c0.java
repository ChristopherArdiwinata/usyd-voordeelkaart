package kotlin.jvm.internal;

import g40.m;

/* JADX INFO: compiled from: PropertyReference0.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class c0 extends i0 implements g40.m {
    public c0() {
    }

    @Override // kotlin.jvm.internal.f
    protected g40.c computeReflected() {
        return o0.g(this);
    }

    @Override // z30.a
    public Object invoke() {
        return get();
    }

    public c0(Object obj, Class cls, String str, String str2, int i11) {
        super(obj, cls, str, str2, i11);
    }

    @Override // g40.l
    public m.a getGetter() {
        return ((g40.m) getReflected()).getGetter();
    }
}
