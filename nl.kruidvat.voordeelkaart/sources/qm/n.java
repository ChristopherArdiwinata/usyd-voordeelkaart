package qm;

import hm.a0;

/* JADX INFO: compiled from: RoundedCorners.java */
/* JADX INFO: loaded from: classes3.dex */
public class n implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f63446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final pm.o<Float, Float> f63447b;

    public n(String str, pm.o<Float, Float> oVar) {
        this.f63446a = str;
        this.f63447b = oVar;
    }

    @Override // qm.c
    public jm.c a(a0 a0Var, hm.f fVar, rm.b bVar) {
        return new jm.q(a0Var, bVar, this);
    }

    public pm.o<Float, Float> b() {
        return this.f63447b;
    }

    public String c() {
        return this.f63446a;
    }
}
