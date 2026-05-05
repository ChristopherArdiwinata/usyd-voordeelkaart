package jm;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.annotation.NonNull;
import f2.a0;
import hm.g0;
import java.util.ArrayList;
import java.util.List;
import km.a;

/* JADX INFO: compiled from: GradientFillContent.java */
/* JADX INFO: loaded from: classes3.dex */
public class h implements e, a.b, k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final String f42313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f42314b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final rm.b f42315c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a0<LinearGradient> f42316d = new a0<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a0<RadialGradient> f42317e = new a0<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Path f42318f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Paint f42319g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final RectF f42320h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List<m> f42321i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final qm.g f42322j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final km.a<qm.d, qm.d> f42323k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final km.a<Integer, Integer> f42324l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final km.a<PointF, PointF> f42325m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final km.a<PointF, PointF> f42326n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private km.a<ColorFilter, ColorFilter> f42327o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private km.t f42328p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final hm.a0 f42329q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f42330r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private km.a<Float, Float> f42331s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    float f42332t;

    public h(hm.a0 a0Var, hm.f fVar, rm.b bVar, qm.e eVar) {
        Path path = new Path();
        this.f42318f = path;
        this.f42319g = new im.a(1);
        this.f42320h = new RectF();
        this.f42321i = new ArrayList();
        this.f42332t = 0.0f;
        this.f42315c = bVar;
        this.f42313a = eVar.f();
        this.f42314b = eVar.i();
        this.f42329q = a0Var;
        this.f42322j = eVar.e();
        path.setFillType(eVar.c());
        this.f42330r = (int) (fVar.d() / 32.0f);
        km.a<qm.d, qm.d> aVarA = eVar.d().a();
        this.f42323k = aVarA;
        aVarA.a(this);
        bVar.j(aVarA);
        km.a<Integer, Integer> aVarA2 = eVar.g().a();
        this.f42324l = aVarA2;
        aVarA2.a(this);
        bVar.j(aVarA2);
        km.a<PointF, PointF> aVarA3 = eVar.h().a();
        this.f42325m = aVarA3;
        aVarA3.a(this);
        bVar.j(aVarA3);
        km.a<PointF, PointF> aVarA4 = eVar.b().a();
        this.f42326n = aVarA4;
        aVarA4.a(this);
        bVar.j(aVarA4);
        if (bVar.x() != null) {
            km.d dVarA = bVar.x().a().a();
            this.f42331s = dVarA;
            dVarA.a(this);
            bVar.j(this.f42331s);
        }
    }

    private int[] h(int[] iArr) {
        km.t tVar = this.f42328p;
        if (tVar != null) {
            Integer[] numArr = (Integer[]) tVar.h();
            int i11 = 0;
            if (iArr.length == numArr.length) {
                while (i11 < iArr.length) {
                    iArr[i11] = numArr[i11].intValue();
                    i11++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i11 < numArr.length) {
                    iArr[i11] = numArr[i11].intValue();
                    i11++;
                }
            }
        }
        return iArr;
    }

    private int j() {
        int iRound = Math.round(this.f42325m.f() * this.f42330r);
        int iRound2 = Math.round(this.f42326n.f() * this.f42330r);
        int iRound3 = Math.round(this.f42323k.f() * this.f42330r);
        int i11 = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i11 = i11 * 31 * iRound2;
        }
        return iRound3 != 0 ? i11 * 31 * iRound3 : i11;
    }

    private LinearGradient k() {
        float[] fArr;
        int[] iArr;
        long j11 = j();
        LinearGradient linearGradientD = this.f42316d.d(j11);
        if (linearGradientD != null) {
            return linearGradientD;
        }
        PointF pointFH = this.f42325m.h();
        PointF pointFH2 = this.f42326n.h();
        qm.d dVarH = this.f42323k.h();
        int[] iArrH = h(dVarH.d());
        float[] fArrE = dVarH.e();
        if (iArrH.length < 2) {
            iArr = new int[]{iArrH[0], iArrH[0]};
            fArr = new float[]{0.0f, 1.0f};
        } else {
            fArr = fArrE;
            iArr = iArrH;
        }
        LinearGradient linearGradient = new LinearGradient(pointFH.x, pointFH.y, pointFH2.x, pointFH2.y, iArr, fArr, Shader.TileMode.CLAMP);
        this.f42316d.k(j11, linearGradient);
        return linearGradient;
    }

    private RadialGradient l() {
        float[] fArr;
        int[] iArr;
        long j11 = j();
        RadialGradient radialGradientD = this.f42317e.d(j11);
        if (radialGradientD != null) {
            return radialGradientD;
        }
        PointF pointFH = this.f42325m.h();
        PointF pointFH2 = this.f42326n.h();
        qm.d dVarH = this.f42323k.h();
        int[] iArrH = h(dVarH.d());
        float[] fArrE = dVarH.e();
        if (iArrH.length < 2) {
            iArr = new int[]{iArrH[0], iArrH[0]};
            fArr = new float[]{0.0f, 1.0f};
        } else {
            fArr = fArrE;
            iArr = iArrH;
        }
        float f11 = pointFH.x;
        float f12 = pointFH.y;
        float fHypot = (float) Math.hypot(pointFH2.x - f11, pointFH2.y - f12);
        if (fHypot <= 0.0f) {
            fHypot = 0.001f;
        }
        RadialGradient radialGradient = new RadialGradient(f11, f12, fHypot, iArr, fArr, Shader.TileMode.CLAMP);
        this.f42317e.k(j11, radialGradient);
        return radialGradient;
    }

    @Override // km.a.b
    public void a() {
        this.f42329q.invalidateSelf();
    }

    @Override // jm.c
    public void b(List<c> list, List<c> list2) {
        for (int i11 = 0; i11 < list2.size(); i11++) {
            c cVar = list2.get(i11);
            if (cVar instanceof m) {
                this.f42321i.add((m) cVar);
            }
        }
    }

    @Override // jm.e
    public void c(Canvas canvas, Matrix matrix, int i11, vm.b bVar) {
        if (this.f42314b) {
            return;
        }
        if (hm.e.h()) {
            hm.e.b("GradientFillContent#draw");
        }
        this.f42318f.reset();
        for (int i12 = 0; i12 < this.f42321i.size(); i12++) {
            this.f42318f.addPath(this.f42321i.get(i12).getPath(), matrix);
        }
        this.f42318f.computeBounds(this.f42320h, false);
        Shader shaderK = this.f42322j == qm.g.LINEAR ? k() : l();
        shaderK.setLocalMatrix(matrix);
        this.f42319g.setShader(shaderK);
        km.a<ColorFilter, ColorFilter> aVar = this.f42327o;
        if (aVar != null) {
            this.f42319g.setColorFilter(aVar.h());
        }
        km.a<Float, Float> aVar2 = this.f42331s;
        if (aVar2 != null) {
            float fFloatValue = aVar2.h().floatValue();
            if (fFloatValue == 0.0f) {
                this.f42319g.setMaskFilter(null);
            } else if (fFloatValue != this.f42332t) {
                this.f42319g.setMaskFilter(new BlurMaskFilter(fFloatValue, BlurMaskFilter.Blur.NORMAL));
            }
            this.f42332t = fFloatValue;
        }
        float fIntValue = this.f42324l.h().intValue() / 100.0f;
        this.f42319g.setAlpha(vm.j.c((int) (i11 * fIntValue), 0, 255));
        if (bVar != null) {
            bVar.c((int) (fIntValue * 255.0f), this.f42319g);
        }
        canvas.drawPath(this.f42318f, this.f42319g);
        if (hm.e.h()) {
            hm.e.c("GradientFillContent#draw");
        }
    }

    @Override // om.f
    public void e(om.e eVar, int i11, List<om.e> list, om.e eVar2) {
        vm.j.k(eVar, i11, list, eVar2, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // om.f
    public <T> void f(T t11, wm.c<T> cVar) {
        if (t11 == g0.f35441d) {
            this.f42324l.o(cVar);
            return;
        }
        if (t11 == g0.N) {
            km.a<ColorFilter, ColorFilter> aVar = this.f42327o;
            if (aVar != null) {
                this.f42315c.H(aVar);
            }
            if (cVar == null) {
                this.f42327o = null;
                return;
            }
            km.t tVar = new km.t(cVar);
            this.f42327o = tVar;
            tVar.a(this);
            this.f42315c.j(this.f42327o);
            return;
        }
        if (t11 != g0.O) {
            if (t11 == g0.f35447j) {
                km.a<Float, Float> aVar2 = this.f42331s;
                if (aVar2 != null) {
                    aVar2.o(cVar);
                    return;
                }
                km.t tVar2 = new km.t(cVar);
                this.f42331s = tVar2;
                tVar2.a(this);
                this.f42315c.j(this.f42331s);
                return;
            }
            return;
        }
        km.t tVar3 = this.f42328p;
        if (tVar3 != null) {
            this.f42315c.H(tVar3);
        }
        if (cVar == null) {
            this.f42328p = null;
            return;
        }
        this.f42316d.a();
        this.f42317e.a();
        km.t tVar4 = new km.t(cVar);
        this.f42328p = tVar4;
        tVar4.a(this);
        this.f42315c.j(this.f42328p);
    }

    @Override // jm.e
    public void g(RectF rectF, Matrix matrix, boolean z11) {
        this.f42318f.reset();
        for (int i11 = 0; i11 < this.f42321i.size(); i11++) {
            this.f42318f.addPath(this.f42321i.get(i11).getPath(), matrix);
        }
        this.f42318f.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // jm.c
    public String getName() {
        return this.f42313a;
    }
}
