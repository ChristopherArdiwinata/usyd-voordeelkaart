package km;

import android.graphics.Color;
import android.graphics.Matrix;
import km.a;

/* JADX INFO: compiled from: DropShadowKeyframeAnimation.java */
/* JADX INFO: loaded from: classes3.dex */
public class c implements a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final rm.b f44902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a.b f44903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final km.a<Integer, Integer> f44904c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d f44905d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d f44906e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final d f44907f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final d f44908g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Matrix f44909h;

    /* JADX INFO: compiled from: DropShadowKeyframeAnimation.java */
    class a extends wm.c<Float> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ wm.c f44910d;

        a(wm.c cVar) {
            this.f44910d = cVar;
        }

        @Override // wm.c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Float a(wm.b<Float> bVar) {
            Float f11 = (Float) this.f44910d.a(bVar);
            if (f11 == null) {
                return null;
            }
            return Float.valueOf(f11.floatValue() * 2.55f);
        }
    }

    public c(a.b bVar, rm.b bVar2, tm.j jVar) {
        this.f44903b = bVar;
        this.f44902a = bVar2;
        km.a<Integer, Integer> aVarA = jVar.a().a();
        this.f44904c = aVarA;
        aVarA.a(this);
        bVar2.j(aVarA);
        d dVarA = jVar.d().a();
        this.f44905d = dVarA;
        dVarA.a(this);
        bVar2.j(dVarA);
        d dVarA2 = jVar.b().a();
        this.f44906e = dVarA2;
        dVarA2.a(this);
        bVar2.j(dVarA2);
        d dVarA3 = jVar.c().a();
        this.f44907f = dVarA3;
        dVarA3.a(this);
        bVar2.j(dVarA3);
        d dVarA4 = jVar.e().a();
        this.f44908g = dVarA4;
        dVarA4.a(this);
        bVar2.j(dVarA4);
    }

    @Override // km.a.b
    public void a() {
        this.f44903b.a();
    }

    public vm.b b(Matrix matrix, int i11) {
        float fR = this.f44906e.r() * 0.017453292f;
        float fFloatValue = this.f44907f.h().floatValue();
        double d11 = fR;
        float fSin = ((float) Math.sin(d11)) * fFloatValue;
        float fCos = ((float) Math.cos(d11 + 3.141592653589793d)) * fFloatValue;
        float fFloatValue2 = this.f44908g.h().floatValue();
        int iIntValue = this.f44904c.h().intValue();
        vm.b bVar = new vm.b(fFloatValue2 * 0.33f, fSin, fCos, Color.argb(Math.round((this.f44905d.h().floatValue() * i11) / 255.0f), Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue)));
        bVar.k(matrix);
        if (this.f44909h == null) {
            this.f44909h = new Matrix();
        }
        this.f44902a.f66034x.i().invert(this.f44909h);
        bVar.k(this.f44909h);
        return bVar;
    }

    public void c(wm.c<Integer> cVar) {
        this.f44904c.o(cVar);
    }

    public void d(wm.c<Float> cVar) {
        this.f44906e.o(cVar);
    }

    public void e(wm.c<Float> cVar) {
        this.f44907f.o(cVar);
    }

    public void f(wm.c<Float> cVar) {
        if (cVar == null) {
            this.f44905d.o(null);
        } else {
            this.f44905d.o(new a(cVar));
        }
    }

    public void g(wm.c<Float> cVar) {
        this.f44908g.o(cVar);
    }
}
