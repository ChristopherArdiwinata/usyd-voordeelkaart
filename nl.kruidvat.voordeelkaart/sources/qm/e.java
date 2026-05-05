package qm;

import android.graphics.Path;
import hm.a0;

/* JADX INFO: compiled from: GradientFill.java */
/* JADX INFO: loaded from: classes3.dex */
public class e implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f63394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Path.FillType f63395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final pm.c f63396c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final pm.d f63397d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final pm.f f63398e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final pm.f f63399f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f63400g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final pm.b f63401h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final pm.b f63402i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f63403j;

    public e(String str, g gVar, Path.FillType fillType, pm.c cVar, pm.d dVar, pm.f fVar, pm.f fVar2, pm.b bVar, pm.b bVar2, boolean z11) {
        this.f63394a = gVar;
        this.f63395b = fillType;
        this.f63396c = cVar;
        this.f63397d = dVar;
        this.f63398e = fVar;
        this.f63399f = fVar2;
        this.f63400g = str;
        this.f63401h = bVar;
        this.f63402i = bVar2;
        this.f63403j = z11;
    }

    @Override // qm.c
    public jm.c a(a0 a0Var, hm.f fVar, rm.b bVar) {
        return new jm.h(a0Var, fVar, bVar, this);
    }

    public pm.f b() {
        return this.f63399f;
    }

    public Path.FillType c() {
        return this.f63395b;
    }

    public pm.c d() {
        return this.f63396c;
    }

    public g e() {
        return this.f63394a;
    }

    public String f() {
        return this.f63400g;
    }

    public pm.d g() {
        return this.f63397d;
    }

    public pm.f h() {
        return this.f63398e;
    }

    public boolean i() {
        return this.f63403j;
    }
}
