package jm;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import hm.a0;
import hm.g0;
import java.util.ArrayList;
import java.util.List;
import km.a;

/* JADX INFO: compiled from: BaseStrokeContent.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a implements a.b, k, e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a0 f42266e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final rm.b f42267f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float[] f42269h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final Paint f42270i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final km.a<?, Float> f42271j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final km.a<?, Integer> f42272k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final List<km.a<?, Float>> f42273l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final km.a<?, Float> f42274m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private km.a<ColorFilter, ColorFilter> f42275n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private km.a<Float, Float> f42276o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    float f42277p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PathMeasure f42262a = new PathMeasure();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Path f42263b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Path f42264c = new Path();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final RectF f42265d = new RectF();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List<b> f42268g = new ArrayList();

    /* JADX INFO: compiled from: BaseStrokeContent.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<m> f42278a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final u f42279b;

        private b(u uVar) {
            this.f42278a = new ArrayList();
            this.f42279b = uVar;
        }
    }

    a(a0 a0Var, rm.b bVar, Paint.Cap cap, Paint.Join join, float f11, pm.d dVar, pm.b bVar2, List<pm.b> list, pm.b bVar3) {
        im.a aVar = new im.a(1);
        this.f42270i = aVar;
        this.f42277p = 0.0f;
        this.f42266e = a0Var;
        this.f42267f = bVar;
        aVar.setStyle(Paint.Style.STROKE);
        aVar.setStrokeCap(cap);
        aVar.setStrokeJoin(join);
        aVar.setStrokeMiter(f11);
        this.f42272k = dVar.a();
        this.f42271j = bVar2.a();
        if (bVar3 == null) {
            this.f42274m = null;
        } else {
            this.f42274m = bVar3.a();
        }
        this.f42273l = new ArrayList(list.size());
        this.f42269h = new float[list.size()];
        for (int i11 = 0; i11 < list.size(); i11++) {
            this.f42273l.add(list.get(i11).a());
        }
        bVar.j(this.f42272k);
        bVar.j(this.f42271j);
        for (int i12 = 0; i12 < this.f42273l.size(); i12++) {
            bVar.j(this.f42273l.get(i12));
        }
        km.a<?, Float> aVar2 = this.f42274m;
        if (aVar2 != null) {
            bVar.j(aVar2);
        }
        this.f42272k.a(this);
        this.f42271j.a(this);
        for (int i13 = 0; i13 < list.size(); i13++) {
            this.f42273l.get(i13).a(this);
        }
        km.a<?, Float> aVar3 = this.f42274m;
        if (aVar3 != null) {
            aVar3.a(this);
        }
        if (bVar.x() != null) {
            km.d dVarA = bVar.x().a().a();
            this.f42276o = dVarA;
            dVarA.a(this);
            bVar.j(this.f42276o);
        }
    }

    private void h() {
        if (hm.e.h()) {
            hm.e.b("StrokeContent#applyDashPattern");
        }
        if (this.f42273l.isEmpty()) {
            if (hm.e.h()) {
                hm.e.c("StrokeContent#applyDashPattern");
                return;
            }
            return;
        }
        for (int i11 = 0; i11 < this.f42273l.size(); i11++) {
            this.f42269h[i11] = this.f42273l.get(i11).h().floatValue();
            if (i11 % 2 == 0) {
                float[] fArr = this.f42269h;
                if (fArr[i11] < 1.0f) {
                    fArr[i11] = 1.0f;
                }
            } else {
                float[] fArr2 = this.f42269h;
                if (fArr2[i11] < 0.1f) {
                    fArr2[i11] = 0.1f;
                }
            }
        }
        km.a<?, Float> aVar = this.f42274m;
        this.f42270i.setPathEffect(new DashPathEffect(this.f42269h, aVar == null ? 0.0f : aVar.h().floatValue()));
        if (hm.e.h()) {
            hm.e.c("StrokeContent#applyDashPattern");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0123  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void j(android.graphics.Canvas r14, jm.a.b r15) {
        /*
            Method dump skipped, instruction units count: 363
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: jm.a.j(android.graphics.Canvas, jm.a$b):void");
    }

    @Override // km.a.b
    public void a() {
        this.f42266e.invalidateSelf();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0055  */
    @Override // jm.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void b(java.util.List<jm.c> r8, java.util.List<jm.c> r9) {
        /*
            r7 = this;
            int r0 = r8.size()
            int r0 = r0 + (-1)
            r1 = 0
            r2 = r1
        L8:
            if (r0 < 0) goto L22
            java.lang.Object r3 = r8.get(r0)
            jm.c r3 = (jm.c) r3
            boolean r4 = r3 instanceof jm.u
            if (r4 == 0) goto L1f
            jm.u r3 = (jm.u) r3
            qm.t$a r4 = r3.k()
            qm.t$a r5 = qm.t.a.INDIVIDUALLY
            if (r4 != r5) goto L1f
            r2 = r3
        L1f:
            int r0 = r0 + (-1)
            goto L8
        L22:
            if (r2 == 0) goto L27
            r2.e(r7)
        L27:
            int r8 = r9.size()
            int r8 = r8 + (-1)
            r0 = r1
        L2e:
            if (r8 < 0) goto L6c
            java.lang.Object r3 = r9.get(r8)
            jm.c r3 = (jm.c) r3
            boolean r4 = r3 instanceof jm.u
            if (r4 == 0) goto L55
            r4 = r3
            jm.u r4 = (jm.u) r4
            qm.t$a r5 = r4.k()
            qm.t$a r6 = qm.t.a.INDIVIDUALLY
            if (r5 != r6) goto L55
            if (r0 == 0) goto L4c
            java.util.List<jm.a$b> r3 = r7.f42268g
            r3.add(r0)
        L4c:
            jm.a$b r0 = new jm.a$b
            r0.<init>(r4)
            r4.e(r7)
            goto L69
        L55:
            boolean r4 = r3 instanceof jm.m
            if (r4 == 0) goto L69
            if (r0 != 0) goto L60
            jm.a$b r0 = new jm.a$b
            r0.<init>(r2)
        L60:
            java.util.List r4 = jm.a.b.a(r0)
            jm.m r3 = (jm.m) r3
            r4.add(r3)
        L69:
            int r8 = r8 + (-1)
            goto L2e
        L6c:
            if (r0 == 0) goto L73
            java.util.List<jm.a$b> r8 = r7.f42268g
            r8.add(r0)
        L73:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jm.a.b(java.util.List, java.util.List):void");
    }

    @Override // jm.e
    public void c(Canvas canvas, Matrix matrix, int i11, vm.b bVar) {
        if (hm.e.h()) {
            hm.e.b("StrokeContent#draw");
        }
        if (vm.m.h(matrix)) {
            if (hm.e.h()) {
                hm.e.c("StrokeContent#draw");
                return;
            }
            return;
        }
        float fIntValue = this.f42272k.h().intValue() / 100.0f;
        this.f42270i.setAlpha(vm.j.c((int) (i11 * fIntValue), 0, 255));
        this.f42270i.setStrokeWidth(((km.d) this.f42271j).r());
        if (this.f42270i.getStrokeWidth() <= 0.0f) {
            if (hm.e.h()) {
                hm.e.c("StrokeContent#draw");
                return;
            }
            return;
        }
        h();
        km.a<ColorFilter, ColorFilter> aVar = this.f42275n;
        if (aVar != null) {
            this.f42270i.setColorFilter(aVar.h());
        }
        km.a<Float, Float> aVar2 = this.f42276o;
        if (aVar2 != null) {
            float fFloatValue = aVar2.h().floatValue();
            if (fFloatValue == 0.0f) {
                this.f42270i.setMaskFilter(null);
            } else if (fFloatValue != this.f42277p) {
                this.f42270i.setMaskFilter(this.f42267f.y(fFloatValue));
            }
            this.f42277p = fFloatValue;
        }
        if (bVar != null) {
            bVar.c((int) (fIntValue * 255.0f), this.f42270i);
        }
        canvas.save();
        canvas.concat(matrix);
        for (int i12 = 0; i12 < this.f42268g.size(); i12++) {
            b bVar2 = this.f42268g.get(i12);
            if (bVar2.f42279b != null) {
                j(canvas, bVar2);
            } else {
                if (hm.e.h()) {
                    hm.e.b("StrokeContent#buildPath");
                }
                this.f42263b.reset();
                for (int size = bVar2.f42278a.size() - 1; size >= 0; size--) {
                    this.f42263b.addPath(((m) bVar2.f42278a.get(size)).getPath());
                }
                if (hm.e.h()) {
                    hm.e.c("StrokeContent#buildPath");
                    hm.e.b("StrokeContent#drawPath");
                }
                canvas.drawPath(this.f42263b, this.f42270i);
                if (hm.e.h()) {
                    hm.e.c("StrokeContent#drawPath");
                }
            }
        }
        canvas.restore();
        if (hm.e.h()) {
            hm.e.c("StrokeContent#draw");
        }
    }

    @Override // om.f
    public void e(om.e eVar, int i11, List<om.e> list, om.e eVar2) {
        vm.j.k(eVar, i11, list, eVar2, this);
    }

    @Override // om.f
    public <T> void f(T t11, wm.c<T> cVar) {
        if (t11 == g0.f35441d) {
            this.f42272k.o(cVar);
            return;
        }
        if (t11 == g0.f35459v) {
            this.f42271j.o(cVar);
            return;
        }
        if (t11 == g0.N) {
            km.a<ColorFilter, ColorFilter> aVar = this.f42275n;
            if (aVar != null) {
                this.f42267f.H(aVar);
            }
            if (cVar == null) {
                this.f42275n = null;
                return;
            }
            km.t tVar = new km.t(cVar);
            this.f42275n = tVar;
            tVar.a(this);
            this.f42267f.j(this.f42275n);
            return;
        }
        if (t11 == g0.f35447j) {
            km.a<Float, Float> aVar2 = this.f42276o;
            if (aVar2 != null) {
                aVar2.o(cVar);
                return;
            }
            km.t tVar2 = new km.t(cVar);
            this.f42276o = tVar2;
            tVar2.a(this);
            this.f42267f.j(this.f42276o);
        }
    }

    @Override // jm.e
    public void g(RectF rectF, Matrix matrix, boolean z11) {
        if (hm.e.h()) {
            hm.e.b("StrokeContent#getBounds");
        }
        this.f42263b.reset();
        for (int i11 = 0; i11 < this.f42268g.size(); i11++) {
            b bVar = this.f42268g.get(i11);
            for (int i12 = 0; i12 < bVar.f42278a.size(); i12++) {
                this.f42263b.addPath(((m) bVar.f42278a.get(i12)).getPath(), matrix);
            }
        }
        this.f42263b.computeBounds(this.f42265d, false);
        float fR = ((km.d) this.f42271j).r();
        RectF rectF2 = this.f42265d;
        float f11 = fR / 2.0f;
        rectF2.set(rectF2.left - f11, rectF2.top - f11, rectF2.right + f11, rectF2.bottom + f11);
        rectF.set(this.f42265d);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        if (hm.e.h()) {
            hm.e.c("StrokeContent#getBounds");
        }
    }
}
