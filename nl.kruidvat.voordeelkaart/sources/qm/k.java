package qm;

import android.graphics.PointF;
import hm.a0;

/* JADX INFO: compiled from: PolystarShape.java */
/* JADX INFO: loaded from: classes3.dex */
public class k implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f63425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f63426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final pm.b f63427c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final pm.o<PointF, PointF> f63428d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final pm.b f63429e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final pm.b f63430f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final pm.b f63431g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final pm.b f63432h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final pm.b f63433i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f63434j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f63435k;

    /* JADX INFO: compiled from: PolystarShape.java */
    public enum a {
        STAR(1),
        POLYGON(2);

        private final int value;

        a(int i11) {
            this.value = i11;
        }

        public static a b(int i11) {
            for (a aVar : values()) {
                if (aVar.value == i11) {
                    return aVar;
                }
            }
            return null;
        }
    }

    public k(String str, a aVar, pm.b bVar, pm.o<PointF, PointF> oVar, pm.b bVar2, pm.b bVar3, pm.b bVar4, pm.b bVar5, pm.b bVar6, boolean z11, boolean z12) {
        this.f63425a = str;
        this.f63426b = aVar;
        this.f63427c = bVar;
        this.f63428d = oVar;
        this.f63429e = bVar2;
        this.f63430f = bVar3;
        this.f63431g = bVar4;
        this.f63432h = bVar5;
        this.f63433i = bVar6;
        this.f63434j = z11;
        this.f63435k = z12;
    }

    @Override // qm.c
    public jm.c a(a0 a0Var, hm.f fVar, rm.b bVar) {
        return new jm.n(a0Var, bVar, this);
    }

    public pm.b b() {
        return this.f63430f;
    }

    public pm.b c() {
        return this.f63432h;
    }

    public String d() {
        return this.f63425a;
    }

    public pm.b e() {
        return this.f63431g;
    }

    public pm.b f() {
        return this.f63433i;
    }

    public pm.b g() {
        return this.f63427c;
    }

    public pm.o<PointF, PointF> h() {
        return this.f63428d;
    }

    public pm.b i() {
        return this.f63429e;
    }

    public a j() {
        return this.f63426b;
    }

    public boolean k() {
        return this.f63434j;
    }

    public boolean l() {
        return this.f63435k;
    }
}
