package qm;

import android.graphics.PointF;
import hm.a0;

/* JADX INFO: compiled from: RectangleShape.java */
/* JADX INFO: loaded from: classes3.dex */
public class l implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f63436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final pm.o<PointF, PointF> f63437b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final pm.o<PointF, PointF> f63438c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final pm.b f63439d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f63440e;

    public l(String str, pm.o<PointF, PointF> oVar, pm.o<PointF, PointF> oVar2, pm.b bVar, boolean z11) {
        this.f63436a = str;
        this.f63437b = oVar;
        this.f63438c = oVar2;
        this.f63439d = bVar;
        this.f63440e = z11;
    }

    @Override // qm.c
    public jm.c a(a0 a0Var, hm.f fVar, rm.b bVar) {
        return new jm.o(a0Var, bVar, this);
    }

    public pm.b b() {
        return this.f63439d;
    }

    public String c() {
        return this.f63436a;
    }

    public pm.o<PointF, PointF> d() {
        return this.f63437b;
    }

    public pm.o<PointF, PointF> e() {
        return this.f63438c;
    }

    public boolean f() {
        return this.f63440e;
    }

    public String toString() {
        return "RectangleShape{position=" + this.f63437b + ", size=" + this.f63438c + '}';
    }
}
