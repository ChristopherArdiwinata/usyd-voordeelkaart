package jm;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import f2.a0;
import hm.g0;

/* JADX INFO: compiled from: GradientStrokeContent.java */
/* JADX INFO: loaded from: classes3.dex */
public class i extends a {
    private km.t A;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f42333q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f42334r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final a0<LinearGradient> f42335s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final a0<RadialGradient> f42336t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final RectF f42337u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final qm.g f42338v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final int f42339w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final km.a<qm.d, qm.d> f42340x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final km.a<PointF, PointF> f42341y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final km.a<PointF, PointF> f42342z;

    public i(hm.a0 a0Var, rm.b bVar, qm.f fVar) {
        super(a0Var, bVar, fVar.b().b(), fVar.g().b(), fVar.i(), fVar.k(), fVar.m(), fVar.h(), fVar.c());
        this.f42335s = new a0<>();
        this.f42336t = new a0<>();
        this.f42337u = new RectF();
        this.f42333q = fVar.j();
        this.f42338v = fVar.f();
        this.f42334r = fVar.n();
        this.f42339w = (int) (a0Var.A().d() / 32.0f);
        km.a<qm.d, qm.d> aVarA = fVar.e().a();
        this.f42340x = aVarA;
        aVarA.a(this);
        bVar.j(aVarA);
        km.a<PointF, PointF> aVarA2 = fVar.l().a();
        this.f42341y = aVarA2;
        aVarA2.a(this);
        bVar.j(aVarA2);
        km.a<PointF, PointF> aVarA3 = fVar.d().a();
        this.f42342z = aVarA3;
        aVarA3.a(this);
        bVar.j(aVarA3);
    }

    private int[] k(int[] iArr) {
        km.t tVar = this.A;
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

    private int l() {
        int iRound = Math.round(this.f42341y.f() * this.f42339w);
        int iRound2 = Math.round(this.f42342z.f() * this.f42339w);
        int iRound3 = Math.round(this.f42340x.f() * this.f42339w);
        int i11 = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i11 = i11 * 31 * iRound2;
        }
        return iRound3 != 0 ? i11 * 31 * iRound3 : i11;
    }

    private LinearGradient m() {
        long jL = l();
        LinearGradient linearGradientD = this.f42335s.d(jL);
        if (linearGradientD != null) {
            return linearGradientD;
        }
        PointF pointFH = this.f42341y.h();
        PointF pointFH2 = this.f42342z.h();
        qm.d dVarH = this.f42340x.h();
        LinearGradient linearGradient = new LinearGradient(pointFH.x, pointFH.y, pointFH2.x, pointFH2.y, k(dVarH.d()), dVarH.e(), Shader.TileMode.CLAMP);
        this.f42335s.k(jL, linearGradient);
        return linearGradient;
    }

    private RadialGradient n() {
        long jL = l();
        RadialGradient radialGradientD = this.f42336t.d(jL);
        if (radialGradientD != null) {
            return radialGradientD;
        }
        PointF pointFH = this.f42341y.h();
        PointF pointFH2 = this.f42342z.h();
        qm.d dVarH = this.f42340x.h();
        int[] iArrK = k(dVarH.d());
        float[] fArrE = dVarH.e();
        RadialGradient radialGradient = new RadialGradient(pointFH.x, pointFH.y, (float) Math.hypot(pointFH2.x - r7, pointFH2.y - r8), iArrK, fArrE, Shader.TileMode.CLAMP);
        this.f42336t.k(jL, radialGradient);
        return radialGradient;
    }

    @Override // jm.a, jm.e
    public void c(Canvas canvas, Matrix matrix, int i11, vm.b bVar) {
        if (this.f42334r) {
            return;
        }
        g(this.f42337u, matrix, false);
        this.f42270i.setShader(this.f42338v == qm.g.LINEAR ? m() : n());
        super.c(canvas, matrix, i11, bVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jm.a, om.f
    public <T> void f(T t11, wm.c<T> cVar) {
        super.f(t11, cVar);
        if (t11 == g0.O) {
            km.t tVar = this.A;
            if (tVar != null) {
                this.f42267f.H(tVar);
            }
            if (cVar == null) {
                this.A = null;
                return;
            }
            km.t tVar2 = new km.t(cVar);
            this.A = tVar2;
            tVar2.a(this);
            this.f42267f.j(this.A);
        }
    }

    @Override // jm.c
    public String getName() {
        return this.f42333q;
    }
}
