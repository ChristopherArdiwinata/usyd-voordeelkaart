package rm;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import hm.a0;
import hm.d0;
import hm.g0;
import km.t;
import vm.k;
import vm.m;

/* JADX INFO: compiled from: ImageLayer.java */
/* JADX INFO: loaded from: classes3.dex */
public class d extends b {
    private final Paint E;
    private final Rect F;
    private final Rect G;
    private final RectF H;
    private final d0 I;
    private km.a<ColorFilter, ColorFilter> J;
    private km.a<Bitmap, Bitmap> K;
    private km.c L;
    private k M;
    private k.b N;

    d(a0 a0Var, e eVar) {
        super(a0Var, eVar);
        this.E = new im.a(3);
        this.F = new Rect();
        this.G = new Rect();
        this.H = new RectF();
        this.I = a0Var.E(eVar.n());
        if (z() != null) {
            this.L = new km.c(this, this, z());
        }
    }

    private Bitmap P() {
        Bitmap bitmapH;
        km.a<Bitmap, Bitmap> aVar = this.K;
        if (aVar != null && (bitmapH = aVar.h()) != null) {
            return bitmapH;
        }
        Bitmap bitmapY = this.f66026p.y(this.f66027q.n());
        if (bitmapY != null) {
            return bitmapY;
        }
        d0 d0Var = this.I;
        if (d0Var != null) {
            return d0Var.b();
        }
        return null;
    }

    @Override // rm.b, om.f
    public <T> void f(T t11, wm.c<T> cVar) {
        km.c cVar2;
        km.c cVar3;
        km.c cVar4;
        km.c cVar5;
        km.c cVar6;
        super.f(t11, cVar);
        if (t11 == g0.N) {
            if (cVar == null) {
                this.J = null;
                return;
            } else {
                this.J = new t(cVar);
                return;
            }
        }
        if (t11 == g0.Q) {
            if (cVar == null) {
                this.K = null;
                return;
            } else {
                this.K = new t(cVar);
                return;
            }
        }
        if (t11 == g0.f35442e && (cVar6 = this.L) != null) {
            cVar6.c(cVar);
            return;
        }
        if (t11 == g0.J && (cVar5 = this.L) != null) {
            cVar5.f(cVar);
            return;
        }
        if (t11 == g0.K && (cVar4 = this.L) != null) {
            cVar4.d(cVar);
            return;
        }
        if (t11 == g0.L && (cVar3 = this.L) != null) {
            cVar3.e(cVar);
        } else {
            if (t11 != g0.M || (cVar2 = this.L) == null) {
                return;
            }
            cVar2.g(cVar);
        }
    }

    @Override // rm.b, jm.e
    public void g(RectF rectF, Matrix matrix, boolean z11) {
        Bitmap bitmapP;
        super.g(rectF, matrix, z11);
        if (this.I != null) {
            float fE = m.e();
            if (this.f66026p.F() || (bitmapP = P()) == null) {
                rectF.set(0.0f, 0.0f, this.I.f() * fE, this.I.d() * fE);
            } else {
                rectF.set(0.0f, 0.0f, bitmapP.getWidth() * fE, bitmapP.getHeight() * fE);
            }
            this.f66025o.mapRect(rectF);
        }
    }

    @Override // rm.b
    public void u(@NonNull Canvas canvas, Matrix matrix, int i11, vm.b bVar) {
        Bitmap bitmapP = P();
        if (bitmapP == null || bitmapP.isRecycled() || this.I == null) {
            return;
        }
        float fE = m.e();
        this.E.setAlpha(i11);
        km.a<ColorFilter, ColorFilter> aVar = this.J;
        if (aVar != null) {
            this.E.setColorFilter(aVar.h());
        }
        km.c cVar = this.L;
        if (cVar != null) {
            bVar = cVar.b(matrix, i11);
        }
        this.F.set(0, 0, bitmapP.getWidth(), bitmapP.getHeight());
        if (this.f66026p.F()) {
            this.G.set(0, 0, (int) (this.I.f() * fE), (int) (this.I.d() * fE));
        } else {
            this.G.set(0, 0, (int) (bitmapP.getWidth() * fE), (int) (bitmapP.getHeight() * fE));
        }
        boolean z11 = bVar != null;
        if (z11) {
            if (this.M == null) {
                this.M = new k();
            }
            if (this.N == null) {
                this.N = new k.b();
            }
            this.N.f();
            bVar.d(i11, this.N);
            RectF rectF = this.H;
            Rect rect = this.G;
            rectF.set(rect.left, rect.top, rect.right, rect.bottom);
            matrix.mapRect(this.H);
            canvas = this.M.j(canvas, this.H, this.N);
        }
        canvas.save();
        canvas.concat(matrix);
        canvas.drawBitmap(bitmapP, this.F, this.G, this.E);
        if (z11) {
            this.M.e();
            if (this.M.f()) {
                return;
            }
        }
        canvas.restore();
    }
}
