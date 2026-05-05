package jm;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import hm.a0;
import hm.g0;
import java.util.List;
import km.a;

/* JADX INFO: compiled from: RectangleContent.java */
/* JADX INFO: loaded from: classes3.dex */
public class o implements a.b, k, m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f42371c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f42372d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a0 f42373e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final km.a<?, PointF> f42374f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final km.a<?, PointF> f42375g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final km.a<?, Float> f42376h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f42379k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f42369a = new Path();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RectF f42370b = new RectF();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final b f42377i = new b();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private km.a<Float, Float> f42378j = null;

    public o(a0 a0Var, rm.b bVar, qm.l lVar) {
        this.f42371c = lVar.c();
        this.f42372d = lVar.f();
        this.f42373e = a0Var;
        km.a<PointF, PointF> aVarA = lVar.d().a();
        this.f42374f = aVarA;
        km.a<PointF, PointF> aVarA2 = lVar.e().a();
        this.f42375g = aVarA2;
        km.d dVarA = lVar.b().a();
        this.f42376h = dVarA;
        bVar.j(aVarA);
        bVar.j(aVarA2);
        bVar.j(dVarA);
        aVarA.a(this);
        aVarA2.a(this);
        dVarA.a(this);
    }

    private void h() {
        this.f42379k = false;
        this.f42373e.invalidateSelf();
    }

    @Override // km.a.b
    public void a() {
        h();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    @Override // jm.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void b(java.util.List<jm.c> r5, java.util.List<jm.c> r6) {
        /*
            r4 = this;
            r6 = 0
        L1:
            int r0 = r5.size()
            if (r6 >= r0) goto L34
            java.lang.Object r0 = r5.get(r6)
            jm.c r0 = (jm.c) r0
            boolean r1 = r0 instanceof jm.u
            if (r1 == 0) goto L25
            r1 = r0
            jm.u r1 = (jm.u) r1
            qm.t$a r2 = r1.k()
            qm.t$a r3 = qm.t.a.SIMULTANEOUSLY
            if (r2 != r3) goto L25
            jm.b r0 = r4.f42377i
            r0.a(r1)
            r1.e(r4)
            goto L31
        L25:
            boolean r1 = r0 instanceof jm.q
            if (r1 == 0) goto L31
            jm.q r0 = (jm.q) r0
            km.a r0 = r0.h()
            r4.f42378j = r0
        L31:
            int r6 = r6 + 1
            goto L1
        L34:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jm.o.b(java.util.List, java.util.List):void");
    }

    @Override // om.f
    public void e(om.e eVar, int i11, List<om.e> list, om.e eVar2) {
        vm.j.k(eVar, i11, list, eVar2, this);
    }

    @Override // om.f
    public <T> void f(T t11, wm.c<T> cVar) {
        if (t11 == g0.f35449l) {
            this.f42375g.o(cVar);
        } else if (t11 == g0.f35451n) {
            this.f42374f.o(cVar);
        } else if (t11 == g0.f35450m) {
            this.f42376h.o(cVar);
        }
    }

    @Override // jm.c
    public String getName() {
        return this.f42371c;
    }

    @Override // jm.m
    public Path getPath() {
        km.a<Float, Float> aVar;
        if (this.f42379k) {
            return this.f42369a;
        }
        this.f42369a.reset();
        if (this.f42372d) {
            this.f42379k = true;
            return this.f42369a;
        }
        PointF pointFH = this.f42375g.h();
        float f11 = pointFH.x / 2.0f;
        float f12 = pointFH.y / 2.0f;
        km.a<?, Float> aVar2 = this.f42376h;
        float fR = aVar2 == null ? 0.0f : ((km.d) aVar2).r();
        if (fR == 0.0f && (aVar = this.f42378j) != null) {
            fR = Math.min(aVar.h().floatValue(), Math.min(f11, f12));
        }
        float fMin = Math.min(f11, f12);
        if (fR > fMin) {
            fR = fMin;
        }
        PointF pointFH2 = this.f42374f.h();
        this.f42369a.moveTo(pointFH2.x + f11, (pointFH2.y - f12) + fR);
        this.f42369a.lineTo(pointFH2.x + f11, (pointFH2.y + f12) - fR);
        if (fR > 0.0f) {
            RectF rectF = this.f42370b;
            float f13 = pointFH2.x;
            float f14 = fR * 2.0f;
            float f15 = pointFH2.y;
            rectF.set((f13 + f11) - f14, (f15 + f12) - f14, f13 + f11, f15 + f12);
            this.f42369a.arcTo(this.f42370b, 0.0f, 90.0f, false);
        }
        this.f42369a.lineTo((pointFH2.x - f11) + fR, pointFH2.y + f12);
        if (fR > 0.0f) {
            RectF rectF2 = this.f42370b;
            float f16 = pointFH2.x;
            float f17 = pointFH2.y;
            float f18 = fR * 2.0f;
            rectF2.set(f16 - f11, (f17 + f12) - f18, (f16 - f11) + f18, f17 + f12);
            this.f42369a.arcTo(this.f42370b, 90.0f, 90.0f, false);
        }
        this.f42369a.lineTo(pointFH2.x - f11, (pointFH2.y - f12) + fR);
        if (fR > 0.0f) {
            RectF rectF3 = this.f42370b;
            float f19 = pointFH2.x;
            float f21 = pointFH2.y;
            float f22 = fR * 2.0f;
            rectF3.set(f19 - f11, f21 - f12, (f19 - f11) + f22, (f21 - f12) + f22);
            this.f42369a.arcTo(this.f42370b, 180.0f, 90.0f, false);
        }
        this.f42369a.lineTo((pointFH2.x + f11) - fR, pointFH2.y - f12);
        if (fR > 0.0f) {
            RectF rectF4 = this.f42370b;
            float f23 = pointFH2.x;
            float f24 = fR * 2.0f;
            float f25 = pointFH2.y;
            rectF4.set((f23 + f11) - f24, f25 - f12, f23 + f11, (f25 - f12) + f24);
            this.f42369a.arcTo(this.f42370b, 270.0f, 90.0f, false);
        }
        this.f42369a.close();
        this.f42377i.b(this.f42369a);
        this.f42379k = true;
        return this.f42369a;
    }
}
