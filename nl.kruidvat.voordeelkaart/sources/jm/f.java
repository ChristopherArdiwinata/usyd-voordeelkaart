package jm;

import android.graphics.Path;
import android.graphics.PointF;
import hm.a0;
import hm.g0;
import java.util.List;
import km.a;
import qm.t;

/* JADX INFO: compiled from: EllipseContent.java */
/* JADX INFO: loaded from: classes3.dex */
public class f implements m, a.b, k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f42294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a0 f42295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final km.a<?, PointF> f42296d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final km.a<?, PointF> f42297e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final qm.b f42298f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f42300h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f42293a = new Path();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b f42299g = new b();

    public f(a0 a0Var, rm.b bVar, qm.b bVar2) {
        this.f42294b = bVar2.b();
        this.f42295c = a0Var;
        km.a<PointF, PointF> aVarA = bVar2.d().a();
        this.f42296d = aVarA;
        km.a<PointF, PointF> aVarA2 = bVar2.c().a();
        this.f42297e = aVarA2;
        this.f42298f = bVar2;
        bVar.j(aVarA);
        bVar.j(aVarA2);
        aVarA.a(this);
        aVarA2.a(this);
    }

    private void h() {
        this.f42300h = false;
        this.f42295c.invalidateSelf();
    }

    @Override // km.a.b
    public void a() {
        h();
    }

    @Override // jm.c
    public void b(List<c> list, List<c> list2) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            c cVar = list.get(i11);
            if (cVar instanceof u) {
                u uVar = (u) cVar;
                if (uVar.k() == t.a.SIMULTANEOUSLY) {
                    this.f42299g.a(uVar);
                    uVar.e(this);
                }
            }
        }
    }

    @Override // om.f
    public void e(om.e eVar, int i11, List<om.e> list, om.e eVar2) {
        vm.j.k(eVar, i11, list, eVar2, this);
    }

    @Override // om.f
    public <T> void f(T t11, wm.c<T> cVar) {
        if (t11 == g0.f35448k) {
            this.f42296d.o(cVar);
        } else if (t11 == g0.f35451n) {
            this.f42297e.o(cVar);
        }
    }

    @Override // jm.c
    public String getName() {
        return this.f42294b;
    }

    @Override // jm.m
    public Path getPath() {
        if (this.f42300h) {
            return this.f42293a;
        }
        this.f42293a.reset();
        if (this.f42298f.e()) {
            this.f42300h = true;
            return this.f42293a;
        }
        PointF pointFH = this.f42296d.h();
        float f11 = pointFH.x / 2.0f;
        float f12 = pointFH.y / 2.0f;
        float f13 = f11 * 0.55228f;
        float f14 = 0.55228f * f12;
        this.f42293a.reset();
        if (this.f42298f.f()) {
            float f15 = -f12;
            this.f42293a.moveTo(0.0f, f15);
            float f16 = 0.0f - f13;
            float f17 = -f11;
            float f18 = 0.0f - f14;
            this.f42293a.cubicTo(f16, f15, f17, f18, f17, 0.0f);
            float f19 = f14 + 0.0f;
            this.f42293a.cubicTo(f17, f19, f16, f12, 0.0f, f12);
            float f21 = f13 + 0.0f;
            this.f42293a.cubicTo(f21, f12, f11, f19, f11, 0.0f);
            this.f42293a.cubicTo(f11, f18, f21, f15, 0.0f, f15);
        } else {
            float f22 = -f12;
            this.f42293a.moveTo(0.0f, f22);
            float f23 = f13 + 0.0f;
            float f24 = 0.0f - f14;
            this.f42293a.cubicTo(f23, f22, f11, f24, f11, 0.0f);
            float f25 = f14 + 0.0f;
            this.f42293a.cubicTo(f11, f25, f23, f12, 0.0f, f12);
            float f26 = 0.0f - f13;
            float f27 = -f11;
            this.f42293a.cubicTo(f26, f12, f27, f25, f27, 0.0f);
            this.f42293a.cubicTo(f27, f24, f26, f22, 0.0f, f22);
        }
        PointF pointFH2 = this.f42297e.h();
        this.f42293a.offset(pointFH2.x, pointFH2.y);
        this.f42293a.close();
        this.f42299g.b(this.f42293a);
        this.f42300h = true;
        return this.f42293a;
    }
}
