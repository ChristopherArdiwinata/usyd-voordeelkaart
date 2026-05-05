package qm;

import android.graphics.PointF;
import hm.a0;

/* JADX INFO: compiled from: CircleShape.java */
/* JADX INFO: loaded from: classes3.dex */
public class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f63387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final pm.o<PointF, PointF> f63388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final pm.f f63389c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f63390d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f63391e;

    public b(String str, pm.o<PointF, PointF> oVar, pm.f fVar, boolean z11, boolean z12) {
        this.f63387a = str;
        this.f63388b = oVar;
        this.f63389c = fVar;
        this.f63390d = z11;
        this.f63391e = z12;
    }

    @Override // qm.c
    public jm.c a(a0 a0Var, hm.f fVar, rm.b bVar) {
        return new jm.f(a0Var, bVar, this);
    }

    public String b() {
        return this.f63387a;
    }

    public pm.o<PointF, PointF> c() {
        return this.f63388b;
    }

    public pm.f d() {
        return this.f63389c;
    }

    public boolean e() {
        return this.f63391e;
    }

    public boolean f() {
        return this.f63390d;
    }
}
