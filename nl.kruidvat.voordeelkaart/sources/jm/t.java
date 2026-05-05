package jm;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import hm.a0;
import hm.g0;

/* JADX INFO: compiled from: StrokeContent.java */
/* JADX INFO: loaded from: classes3.dex */
public class t extends a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final rm.b f42401q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final String f42402r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f42403s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final km.a<Integer, Integer> f42404t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private km.a<ColorFilter, ColorFilter> f42405u;

    public t(a0 a0Var, rm.b bVar, qm.s sVar) {
        super(a0Var, bVar, sVar.b().b(), sVar.e().b(), sVar.g(), sVar.i(), sVar.j(), sVar.f(), sVar.d());
        this.f42401q = bVar;
        this.f42402r = sVar.h();
        this.f42403s = sVar.k();
        km.a<Integer, Integer> aVarA = sVar.c().a();
        this.f42404t = aVarA;
        aVarA.a(this);
        bVar.j(aVarA);
    }

    @Override // jm.a, jm.e
    public void c(Canvas canvas, Matrix matrix, int i11, vm.b bVar) {
        if (this.f42403s) {
            return;
        }
        this.f42270i.setColor(((km.b) this.f42404t).r());
        km.a<ColorFilter, ColorFilter> aVar = this.f42405u;
        if (aVar != null) {
            this.f42270i.setColorFilter(aVar.h());
        }
        super.c(canvas, matrix, i11, bVar);
    }

    @Override // jm.a, om.f
    public <T> void f(T t11, wm.c<T> cVar) {
        super.f(t11, cVar);
        if (t11 == g0.f35439b) {
            this.f42404t.o(cVar);
            return;
        }
        if (t11 == g0.N) {
            km.a<ColorFilter, ColorFilter> aVar = this.f42405u;
            if (aVar != null) {
                this.f42401q.H(aVar);
            }
            if (cVar == null) {
                this.f42405u = null;
                return;
            }
            km.t tVar = new km.t(cVar);
            this.f42405u = tVar;
            tVar.a(this);
            this.f42401q.j(this.f42404t);
        }
    }

    @Override // jm.c
    public String getName() {
        return this.f42402r;
    }
}
