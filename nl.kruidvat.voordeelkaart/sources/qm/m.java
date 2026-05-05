package qm;

import hm.a0;

/* JADX INFO: compiled from: Repeater.java */
/* JADX INFO: loaded from: classes3.dex */
public class m implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f63441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final pm.b f63442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final pm.b f63443c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final pm.n f63444d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f63445e;

    public m(String str, pm.b bVar, pm.b bVar2, pm.n nVar, boolean z11) {
        this.f63441a = str;
        this.f63442b = bVar;
        this.f63443c = bVar2;
        this.f63444d = nVar;
        this.f63445e = z11;
    }

    @Override // qm.c
    public jm.c a(a0 a0Var, hm.f fVar, rm.b bVar) {
        return new jm.p(a0Var, bVar, this);
    }

    public pm.b b() {
        return this.f63442b;
    }

    public String c() {
        return this.f63441a;
    }

    public pm.b d() {
        return this.f63443c;
    }

    public pm.n e() {
        return this.f63444d;
    }

    public boolean f() {
        return this.f63445e;
    }
}
