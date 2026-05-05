package qm;

import hm.a0;

/* JADX INFO: compiled from: ShapePath.java */
/* JADX INFO: loaded from: classes3.dex */
public class r implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f63460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f63461b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final pm.h f63462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f63463d;

    public r(String str, int i11, pm.h hVar, boolean z11) {
        this.f63460a = str;
        this.f63461b = i11;
        this.f63462c = hVar;
        this.f63463d = z11;
    }

    @Override // qm.c
    public jm.c a(a0 a0Var, hm.f fVar, rm.b bVar) {
        return new jm.r(a0Var, bVar, this);
    }

    public String b() {
        return this.f63460a;
    }

    public pm.h c() {
        return this.f63462c;
    }

    public boolean d() {
        return this.f63463d;
    }

    public String toString() {
        return "ShapePath{name=" + this.f63460a + ", index=" + this.f63461b + '}';
    }
}
