package rm;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import hm.a0;
import hm.g0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import km.t;
import rm.e;
import vm.k;

/* JADX INFO: compiled from: CompositionLayer.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends b {
    private km.a<Float, Float> E;
    private final List<b> F;
    private final RectF G;
    private final RectF H;
    private final RectF I;
    private final k J;
    private final k.b K;
    private float L;
    private boolean M;
    private km.c N;

    /* JADX INFO: compiled from: CompositionLayer.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f66039a;

        static {
            int[] iArr = new int[e.b.values().length];
            f66039a = iArr;
            try {
                iArr[e.b.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f66039a[e.b.INVERT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public c(a0 a0Var, e eVar, List<e> list, hm.f fVar) {
        int i11;
        b bVar;
        super(a0Var, eVar);
        this.F = new ArrayList();
        this.G = new RectF();
        this.H = new RectF();
        this.I = new RectF();
        this.J = new k();
        this.K = new k.b();
        this.M = true;
        pm.b bVarV = eVar.v();
        if (bVarV != null) {
            km.d dVarA = bVarV.a();
            this.E = dVarA;
            j(dVarA);
            this.E.a(this);
        } else {
            this.E = null;
        }
        f2.a0 a0Var2 = new f2.a0(fVar.k().size());
        int size = list.size() - 1;
        b bVar2 = null;
        while (true) {
            if (size < 0) {
                break;
            }
            e eVar2 = list.get(size);
            b bVarV2 = b.v(this, eVar2, a0Var, fVar);
            if (bVarV2 != null) {
                a0Var2.k(bVarV2.A().e(), bVarV2);
                if (bVar2 != null) {
                    bVar2.J(bVarV2);
                    bVar2 = null;
                } else {
                    this.F.add(0, bVarV2);
                    int i12 = a.f66039a[eVar2.i().ordinal()];
                    if (i12 == 1 || i12 == 2) {
                        bVar2 = bVarV2;
                    }
                }
            }
            size--;
        }
        for (i11 = 0; i11 < a0Var2.n(); i11++) {
            b bVar3 = (b) a0Var2.d(a0Var2.j(i11));
            if (bVar3 != null && (bVar = (b) a0Var2.d(bVar3.A().k())) != null) {
                bVar3.L(bVar);
            }
        }
        if (z() != null) {
            this.N = new km.c(this, this, z());
        }
    }

    @Override // rm.b
    protected void I(om.e eVar, int i11, List<om.e> list, om.e eVar2) {
        for (int i12 = 0; i12 < this.F.size(); i12++) {
            this.F.get(i12).e(eVar, i11, list, eVar2);
        }
    }

    @Override // rm.b
    public void K(boolean z11) {
        super.K(z11);
        Iterator<b> it = this.F.iterator();
        while (it.hasNext()) {
            it.next().K(z11);
        }
    }

    @Override // rm.b
    public void M(float f11) {
        if (hm.e.h()) {
            hm.e.b("CompositionLayer#setProgress");
        }
        this.L = f11;
        super.M(f11);
        if (this.E != null) {
            f11 = ((this.E.h().floatValue() * this.f66027q.c().i()) - this.f66027q.c().p()) / (this.f66026p.A().e() + 0.01f);
        }
        if (this.E == null) {
            f11 -= this.f66027q.s();
        }
        if (this.f66027q.w() != 0.0f && !"__container".equals(this.f66027q.j())) {
            f11 /= this.f66027q.w();
        }
        for (int size = this.F.size() - 1; size >= 0; size--) {
            this.F.get(size).M(f11);
        }
        if (hm.e.h()) {
            hm.e.c("CompositionLayer#setProgress");
        }
    }

    public float P() {
        return this.L;
    }

    public void Q(boolean z11) {
        this.M = z11;
    }

    @Override // rm.b, om.f
    public <T> void f(T t11, wm.c<T> cVar) {
        km.c cVar2;
        km.c cVar3;
        km.c cVar4;
        km.c cVar5;
        km.c cVar6;
        super.f(t11, cVar);
        if (t11 == g0.H) {
            if (cVar == null) {
                km.a<Float, Float> aVar = this.E;
                if (aVar != null) {
                    aVar.o(null);
                    return;
                }
                return;
            }
            t tVar = new t(cVar);
            this.E = tVar;
            tVar.a(this);
            j(this.E);
            return;
        }
        if (t11 == g0.f35442e && (cVar6 = this.N) != null) {
            cVar6.c(cVar);
            return;
        }
        if (t11 == g0.J && (cVar5 = this.N) != null) {
            cVar5.f(cVar);
            return;
        }
        if (t11 == g0.K && (cVar4 = this.N) != null) {
            cVar4.d(cVar);
            return;
        }
        if (t11 == g0.L && (cVar3 = this.N) != null) {
            cVar3.e(cVar);
        } else {
            if (t11 != g0.M || (cVar2 = this.N) == null) {
                return;
            }
            cVar2.g(cVar);
        }
    }

    @Override // rm.b, jm.e
    public void g(RectF rectF, Matrix matrix, boolean z11) {
        super.g(rectF, matrix, z11);
        for (int size = this.F.size() - 1; size >= 0; size--) {
            this.G.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.F.get(size).g(this.G, this.f66025o, true);
            rectF.union(this.G);
        }
    }

    @Override // rm.b
    void u(Canvas canvas, Matrix matrix, int i11, vm.b bVar) {
        Canvas canvasJ;
        if (hm.e.h()) {
            hm.e.b("CompositionLayer#draw");
        }
        boolean z11 = false;
        boolean z12 = (bVar == null && this.N == null) ? false : true;
        if ((this.f66026p.Q() && this.F.size() > 1 && i11 != 255) || (z12 && this.f66026p.R())) {
            z11 = true;
        }
        int i12 = z11 ? 255 : i11;
        km.c cVar = this.N;
        if (cVar != null) {
            bVar = cVar.b(matrix, i12);
        }
        if (this.M || !"__container".equals(this.f66027q.j())) {
            this.H.set(0.0f, 0.0f, this.f66027q.m(), this.f66027q.l());
            matrix.mapRect(this.H);
        } else {
            this.H.setEmpty();
            Iterator<b> it = this.F.iterator();
            while (it.hasNext()) {
                it.next().g(this.I, matrix, true);
                this.H.union(this.I);
            }
        }
        if (z11) {
            this.K.f();
            k.b bVar2 = this.K;
            bVar2.f81329a = i11;
            if (bVar != null) {
                bVar.b(bVar2);
                bVar = null;
            }
            canvasJ = this.J.j(canvas, this.H, this.K);
        } else {
            canvasJ = canvas;
        }
        canvas.save();
        if (canvas.clipRect(this.H)) {
            for (int size = this.F.size() - 1; size >= 0; size--) {
                this.F.get(size).c(canvasJ, matrix, i12, bVar);
            }
        }
        if (z11) {
            this.J.e();
        }
        canvas.restore();
        if (hm.e.h()) {
            hm.e.c("CompositionLayer#draw");
        }
    }
}
