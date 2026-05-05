package qm;

import hm.a0;
import java.util.List;
import qm.s;

/* JADX INFO: compiled from: GradientStroke.java */
/* JADX INFO: loaded from: classes3.dex */
public class f implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f63404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f63405b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final pm.c f63406c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final pm.d f63407d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final pm.f f63408e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final pm.f f63409f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final pm.b f63410g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final s.b f63411h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final s.c f63412i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final float f63413j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final List<pm.b> f63414k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final pm.b f63415l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f63416m;

    public f(String str, g gVar, pm.c cVar, pm.d dVar, pm.f fVar, pm.f fVar2, pm.b bVar, s.b bVar2, s.c cVar2, float f11, List<pm.b> list, pm.b bVar3, boolean z11) {
        this.f63404a = str;
        this.f63405b = gVar;
        this.f63406c = cVar;
        this.f63407d = dVar;
        this.f63408e = fVar;
        this.f63409f = fVar2;
        this.f63410g = bVar;
        this.f63411h = bVar2;
        this.f63412i = cVar2;
        this.f63413j = f11;
        this.f63414k = list;
        this.f63415l = bVar3;
        this.f63416m = z11;
    }

    @Override // qm.c
    public jm.c a(a0 a0Var, hm.f fVar, rm.b bVar) {
        return new jm.i(a0Var, bVar, this);
    }

    public s.b b() {
        return this.f63411h;
    }

    public pm.b c() {
        return this.f63415l;
    }

    public pm.f d() {
        return this.f63409f;
    }

    public pm.c e() {
        return this.f63406c;
    }

    public g f() {
        return this.f63405b;
    }

    public s.c g() {
        return this.f63412i;
    }

    public List<pm.b> h() {
        return this.f63414k;
    }

    public float i() {
        return this.f63413j;
    }

    public String j() {
        return this.f63404a;
    }

    public pm.d k() {
        return this.f63407d;
    }

    public pm.f l() {
        return this.f63408e;
    }

    public pm.b m() {
        return this.f63410g;
    }

    public boolean n() {
        return this.f63416m;
    }
}
