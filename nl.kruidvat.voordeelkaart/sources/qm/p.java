package qm;

import android.graphics.Path;
import hm.a0;

/* JADX INFO: compiled from: ShapeFill.java */
/* JADX INFO: loaded from: classes3.dex */
public class p implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f63451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Path.FillType f63452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f63453c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final pm.a f63454d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final pm.d f63455e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f63456f;

    public p(String str, boolean z11, Path.FillType fillType, pm.a aVar, pm.d dVar, boolean z12) {
        this.f63453c = str;
        this.f63451a = z11;
        this.f63452b = fillType;
        this.f63454d = aVar;
        this.f63455e = dVar;
        this.f63456f = z12;
    }

    @Override // qm.c
    public jm.c a(a0 a0Var, hm.f fVar, rm.b bVar) {
        return new jm.g(a0Var, bVar, this);
    }

    public pm.a b() {
        return this.f63454d;
    }

    public Path.FillType c() {
        return this.f63452b;
    }

    public String d() {
        return this.f63453c;
    }

    public pm.d e() {
        return this.f63455e;
    }

    public boolean f() {
        return this.f63456f;
    }

    public String toString() {
        return "ShapeFill{color=, fillEnabled=" + this.f63451a + '}';
    }
}
