package kotlin.jvm.internal;

import g40.j;
import g40.n;

/* JADX INFO: compiled from: MutablePropertyReference1.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class y extends a0 implements g40.j {
    public y() {
    }

    @Override // kotlin.jvm.internal.f
    protected g40.c computeReflected() {
        return o0.f(this);
    }

    @Override // z30.l
    public Object invoke(Object obj) {
        return get(obj);
    }

    public y(Object obj, Class cls, String str, String str2, int i11) {
        super(obj, cls, str, str2, i11);
    }

    @Override // g40.l
    /* JADX INFO: renamed from: getGetter */
    public n.a n0() {
        return ((g40.j) getReflected()).n0();
    }

    @Override // g40.h
    public j.a getSetter() {
        return ((g40.j) getReflected()).getSetter();
    }
}
