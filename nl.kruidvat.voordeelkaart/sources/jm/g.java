package jm;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import hm.a0;
import hm.g0;
import java.util.ArrayList;
import java.util.List;
import km.a;

/* JADX INFO: compiled from: FillContent.java */
/* JADX INFO: loaded from: classes3.dex */
public class g implements e, a.b, k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f42301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f42302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final rm.b f42303c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f42304d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f42305e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<m> f42306f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final km.a<Integer, Integer> f42307g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final km.a<Integer, Integer> f42308h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private km.a<ColorFilter, ColorFilter> f42309i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final a0 f42310j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private km.a<Float, Float> f42311k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    float f42312l;

    public g(a0 a0Var, rm.b bVar, qm.p pVar) {
        Path path = new Path();
        this.f42301a = path;
        this.f42302b = new im.a(1);
        this.f42306f = new ArrayList();
        this.f42303c = bVar;
        this.f42304d = pVar.d();
        this.f42305e = pVar.f();
        this.f42310j = a0Var;
        if (bVar.x() != null) {
            km.d dVarA = bVar.x().a().a();
            this.f42311k = dVarA;
            dVarA.a(this);
            bVar.j(this.f42311k);
        }
        if (pVar.b() == null || pVar.e() == null) {
            this.f42307g = null;
            this.f42308h = null;
            return;
        }
        path.setFillType(pVar.c());
        km.a<Integer, Integer> aVarA = pVar.b().a();
        this.f42307g = aVarA;
        aVarA.a(this);
        bVar.j(aVarA);
        km.a<Integer, Integer> aVarA2 = pVar.e().a();
        this.f42308h = aVarA2;
        aVarA2.a(this);
        bVar.j(aVarA2);
    }

    @Override // km.a.b
    public void a() {
        this.f42310j.invalidateSelf();
    }

    @Override // jm.c
    public void b(List<c> list, List<c> list2) {
        for (int i11 = 0; i11 < list2.size(); i11++) {
            c cVar = list2.get(i11);
            if (cVar instanceof m) {
                this.f42306f.add((m) cVar);
            }
        }
    }

    @Override // jm.e
    public void c(Canvas canvas, Matrix matrix, int i11, vm.b bVar) {
        if (this.f42305e) {
            return;
        }
        if (hm.e.h()) {
            hm.e.b("FillContent#draw");
        }
        float fIntValue = this.f42308h.h().intValue() / 100.0f;
        this.f42302b.setColor((vm.j.c((int) (i11 * fIntValue), 0, 255) << 24) | (((km.b) this.f42307g).r() & 16777215));
        km.a<ColorFilter, ColorFilter> aVar = this.f42309i;
        if (aVar != null) {
            this.f42302b.setColorFilter(aVar.h());
        }
        km.a<Float, Float> aVar2 = this.f42311k;
        if (aVar2 != null) {
            float fFloatValue = aVar2.h().floatValue();
            if (fFloatValue == 0.0f) {
                this.f42302b.setMaskFilter(null);
            } else if (fFloatValue != this.f42312l) {
                this.f42302b.setMaskFilter(this.f42303c.y(fFloatValue));
            }
            this.f42312l = fFloatValue;
        }
        if (bVar != null) {
            bVar.c((int) (fIntValue * 255.0f), this.f42302b);
        } else {
            this.f42302b.clearShadowLayer();
        }
        this.f42301a.reset();
        for (int i12 = 0; i12 < this.f42306f.size(); i12++) {
            this.f42301a.addPath(this.f42306f.get(i12).getPath(), matrix);
        }
        canvas.drawPath(this.f42301a, this.f42302b);
        if (hm.e.h()) {
            hm.e.c("FillContent#draw");
        }
    }

    @Override // om.f
    public void e(om.e eVar, int i11, List<om.e> list, om.e eVar2) {
        vm.j.k(eVar, i11, list, eVar2, this);
    }

    @Override // om.f
    public <T> void f(T t11, wm.c<T> cVar) {
        if (t11 == g0.f35438a) {
            this.f42307g.o(cVar);
            return;
        }
        if (t11 == g0.f35441d) {
            this.f42308h.o(cVar);
            return;
        }
        if (t11 == g0.N) {
            km.a<ColorFilter, ColorFilter> aVar = this.f42309i;
            if (aVar != null) {
                this.f42303c.H(aVar);
            }
            if (cVar == null) {
                this.f42309i = null;
                return;
            }
            km.t tVar = new km.t(cVar);
            this.f42309i = tVar;
            tVar.a(this);
            this.f42303c.j(this.f42309i);
            return;
        }
        if (t11 == g0.f35447j) {
            km.a<Float, Float> aVar2 = this.f42311k;
            if (aVar2 != null) {
                aVar2.o(cVar);
                return;
            }
            km.t tVar2 = new km.t(cVar);
            this.f42311k = tVar2;
            tVar2.a(this);
            this.f42303c.j(this.f42311k);
        }
    }

    @Override // jm.e
    public void g(RectF rectF, Matrix matrix, boolean z11) {
        this.f42301a.reset();
        for (int i11 = 0; i11 < this.f42306f.size(); i11++) {
            this.f42301a.addPath(this.f42306f.get(i11).getPath(), matrix);
        }
        this.f42301a.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // jm.c
    public String getName() {
        return this.f42304d;
    }
}
