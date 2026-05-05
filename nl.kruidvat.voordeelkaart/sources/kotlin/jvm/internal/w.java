package kotlin.jvm.internal;

import g40.i;
import g40.m;

/* JADX INFO: compiled from: MutablePropertyReference0.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class w extends a0 implements g40.i {
    public w() {
    }

    @Override // kotlin.jvm.internal.f
    protected g40.c computeReflected() {
        return o0.e(this);
    }

    @Override // g40.m
    public Object getDelegate() {
        return ((g40.i) getReflected()).getDelegate();
    }

    @Override // z30.a
    public Object invoke() {
        return get();
    }

    public w(Object obj) {
        super(obj);
    }

    @Override // g40.l
    /* JADX INFO: renamed from: getGetter */
    public m.a n0() {
        return ((g40.i) getReflected()).n0();
    }

    @Override // g40.h
    public i.a getSetter() {
        return ((g40.i) getReflected()).getSetter();
    }

    public w(Object obj, Class cls, String str, String str2, int i11) {
        super(obj, cls, str, str2, i11);
    }
}
