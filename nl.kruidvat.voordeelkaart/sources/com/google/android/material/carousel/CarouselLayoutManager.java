package com.google.android.material.carousel;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.m;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.google.android.material.carousel.c;
import com.google.android.material.carousel.e;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import xr.l;

/* JADX INFO: loaded from: classes4.dex */
public class CarouselLayoutManager extends RecyclerView.q implements bs.a, RecyclerView.b0.b {
    int A;
    private boolean B;
    private final c C;

    @NonNull
    private com.google.android.material.carousel.c D;
    private f E;
    private e F;
    private int H;
    private Map<Integer, e> L;
    private com.google.android.material.carousel.b M;
    private final View.OnLayoutChangeListener N;
    private int Q;
    private int X;
    private int Y;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    int f17403x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    int f17404y;

    class a extends m {
        a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.b0
        public PointF a(int i11) {
            return CarouselLayoutManager.this.b(i11);
        }

        @Override // androidx.recyclerview.widget.m
        public int t(View view, int i11) {
            if (CarouselLayoutManager.this.E == null || !CarouselLayoutManager.this.e()) {
                return 0;
            }
            CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
            return carouselLayoutManager.p2(carouselLayoutManager.r0(view));
        }

        @Override // androidx.recyclerview.widget.m
        public int u(View view, int i11) {
            if (CarouselLayoutManager.this.E == null || CarouselLayoutManager.this.e()) {
                return 0;
            }
            CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
            return carouselLayoutManager.p2(carouselLayoutManager.r0(view));
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final View f17406a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final float f17407b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final float f17408c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final d f17409d;

        b(View view, float f11, float f12, d dVar) {
            this.f17406a = view;
            this.f17407b = f11;
            this.f17408c = f12;
            this.f17409d = dVar;
        }
    }

    private static class c extends RecyclerView.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Paint f17410a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<e.c> f17411b;

        c() {
            Paint paint = new Paint();
            this.f17410a = paint;
            this.f17411b = Collections.unmodifiableList(new ArrayList());
            paint.setStrokeWidth(5.0f);
            paint.setColor(-65281);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.p
        public void i(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.c0 c0Var) {
            super.i(canvas, recyclerView, c0Var);
            this.f17410a.setStrokeWidth(recyclerView.getResources().getDimension(xr.e.f87908q));
            for (e.c cVar : this.f17411b) {
                this.f17410a.setColor(e7.c.c(-65281, -16776961, cVar.f17444c));
                if (((CarouselLayoutManager) recyclerView.getLayoutManager()).e()) {
                    canvas.drawLine(cVar.f17443b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).J2(), cVar.f17443b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).F2(), this.f17410a);
                } else {
                    canvas.drawLine(((CarouselLayoutManager) recyclerView.getLayoutManager()).G2(), cVar.f17443b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).H2(), cVar.f17443b, this.f17410a);
                }
            }
        }

        void j(List<e.c> list) {
            this.f17411b = Collections.unmodifiableList(list);
        }
    }

    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final e.c f17412a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final e.c f17413b;

        d(e.c cVar, e.c cVar2) {
            n7.g.a(cVar.f17442a <= cVar2.f17442a);
            this.f17412a = cVar;
            this.f17413b = cVar2;
        }
    }

    public CarouselLayoutManager() {
        this(new h());
    }

    private e A2(int i11) {
        e eVar;
        Map<Integer, e> map = this.L;
        return (map == null || (eVar = map.get(Integer.valueOf(h7.a.b(i11, 0, Math.max(0, a() + (-1)))))) == null) ? this.E.g() : eVar;
    }

    private int B2() {
        if (b0()) {
            return 0;
        }
        return E2() == 1 ? getPaddingTop() : getPaddingLeft();
    }

    private float C2(float f11, d dVar) {
        e.c cVar = dVar.f17412a;
        float f12 = cVar.f17445d;
        e.c cVar2 = dVar.f17413b;
        return yr.b.b(f12, cVar2.f17445d, cVar.f17443b, cVar2.f17443b, f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int F2() {
        return this.M.f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int G2() {
        return this.M.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int H2() {
        return this.M.h();
    }

    private int I2() {
        return this.M.i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int J2() {
        return this.M.j();
    }

    private int K2() {
        if (b0()) {
            return 0;
        }
        return E2() == 1 ? getPaddingBottom() : getPaddingRight();
    }

    private int L2(int i11, e eVar) {
        return O2() ? (int) (((w2() - eVar.i().f17442a) - (i11 * eVar.g())) - (eVar.g() / 2.0f)) : (int) (((i11 * eVar.g()) - eVar.b().f17442a) + (eVar.g() / 2.0f));
    }

    private int M2(int i11, @NonNull e eVar) {
        int i12 = Integer.MAX_VALUE;
        for (e.c cVar : eVar.f()) {
            float fG = (i11 * eVar.g()) + (eVar.g() / 2.0f);
            int iW2 = (O2() ? (int) ((w2() - cVar.f17442a) - fG) : (int) (fG - cVar.f17442a)) - this.f17403x;
            if (Math.abs(i12) > Math.abs(iW2)) {
                i12 = iW2;
            }
        }
        return i12;
    }

    private static d N2(List<e.c> list, float f11, boolean z11) {
        float f12 = Float.MAX_VALUE;
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        int i14 = -1;
        float f13 = -3.4028235E38f;
        float f14 = Float.MAX_VALUE;
        float f15 = Float.MAX_VALUE;
        for (int i15 = 0; i15 < list.size(); i15++) {
            e.c cVar = list.get(i15);
            float f16 = z11 ? cVar.f17443b : cVar.f17442a;
            float fAbs = Math.abs(f16 - f11);
            if (f16 <= f11 && fAbs <= f12) {
                i11 = i15;
                f12 = fAbs;
            }
            if (f16 > f11 && fAbs <= f14) {
                i13 = i15;
                f14 = fAbs;
            }
            if (f16 <= f15) {
                i12 = i15;
                f15 = f16;
            }
            if (f16 > f13) {
                i14 = i15;
                f13 = f16;
            }
        }
        if (i11 == -1) {
            i11 = i12;
        }
        if (i13 == -1) {
            i13 = i14;
        }
        return new d(list.get(i11), list.get(i13));
    }

    private boolean P2(float f11, d dVar) {
        float fI2 = i2(f11, C2(f11, dVar) / 2.0f);
        return O2() ? fI2 < 0.0f : fI2 > ((float) w2());
    }

    private boolean Q2(float f11, d dVar) {
        float fH2 = h2(f11, C2(f11, dVar) / 2.0f);
        return O2() ? fH2 > ((float) w2()) : fH2 < 0.0f;
    }

    private void R2() {
        if (this.B && Log.isLoggable("CarouselLayoutManager", 3)) {
            Log.d("CarouselLayoutManager", "internal representation of views on the screen");
            for (int i11 = 0; i11 < Y(); i11++) {
                View viewX = X(i11);
                Log.d("CarouselLayoutManager", "item position " + r0(viewX) + ", center:" + x2(viewX) + ", child index:" + i11);
            }
            Log.d("CarouselLayoutManager", "==============");
        }
    }

    private b S2(RecyclerView.x xVar, float f11, int i11) {
        View viewO = xVar.o(i11);
        M0(viewO, 0, 0);
        float fH2 = h2(f11, this.F.g() / 2.0f);
        d dVarN2 = N2(this.F.h(), fH2, false);
        return new b(viewO, fH2, m2(fH2, dVarN2), dVarN2);
    }

    private float T2(View view, float f11, float f12, Rect rect) {
        float fH2 = h2(f11, f12);
        d dVarN2 = N2(this.F.h(), fH2, false);
        float fM2 = m2(fH2, dVarN2);
        super.e0(view, rect);
        d3(view, fH2, dVarN2);
        this.M.m(view, rect, f12, fM2);
        return fM2;
    }

    private void U2(RecyclerView.x xVar) {
        View viewO = xVar.o(0);
        M0(viewO, 0, 0);
        e eVarG = this.D.g(this, viewO);
        if (O2()) {
            eVarG = e.p(eVarG, w2());
        }
        this.E = f.f(this, eVarG, y2(), B2(), K2(), this.D.e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V2() {
        this.E = null;
        G1();
    }

    private void W2(RecyclerView.x xVar) {
        while (Y() > 0) {
            View viewX = X(0);
            float fX2 = x2(viewX);
            if (!Q2(fX2, N2(this.F.h(), fX2, true))) {
                break;
            } else {
                z1(viewX, xVar);
            }
        }
        while (Y() - 1 >= 0) {
            View viewX2 = X(Y() - 1);
            float fX22 = x2(viewX2);
            if (!P2(fX22, N2(this.F.h(), fX22, true))) {
                return;
            } else {
                z1(viewX2, xVar);
            }
        }
    }

    private int X2(int i11, RecyclerView.x xVar, RecyclerView.c0 c0Var) {
        if (Y() == 0 || i11 == 0) {
            return 0;
        }
        if (this.E == null) {
            U2(xVar);
        }
        if (a() <= z2(this.E).n()) {
            return 0;
        }
        int iQ2 = q2(i11, this.f17403x, this.f17404y, this.A);
        this.f17403x += iQ2;
        e3(this.E);
        float fG = this.F.g() / 2.0f;
        float fN2 = n2(r0(X(0)));
        Rect rect = new Rect();
        float f11 = O2() ? this.F.i().f17443b : this.F.b().f17443b;
        float f12 = Float.MAX_VALUE;
        for (int i12 = 0; i12 < Y(); i12++) {
            View viewX = X(i12);
            float fAbs = Math.abs(f11 - T2(viewX, fN2, fG, rect));
            if (viewX != null && fAbs < f12) {
                this.X = r0(viewX);
                f12 = fAbs;
            }
            fN2 = h2(fN2, this.F.g());
        }
        t2(xVar, c0Var);
        return iQ2;
    }

    private void Y2(RecyclerView recyclerView, int i11) {
        if (e()) {
            recyclerView.scrollBy(i11, 0);
        } else {
            recyclerView.scrollBy(0, i11);
        }
    }

    public static /* synthetic */ void a2(final CarouselLayoutManager carouselLayoutManager, View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        carouselLayoutManager.getClass();
        if (i13 - i11 == i17 - i15 && i14 - i12 == i18 - i16) {
            return;
        }
        view.post(new Runnable() { // from class: bs.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f11410a.V2();
            }
        });
    }

    private void a3(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l.f88286y0);
            Z2(typedArrayObtainStyledAttributes.getInt(l.f88295z0, 0));
            c3(typedArrayObtainStyledAttributes.getInt(t9.c.f71307b, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void d3(View view, float f11, d dVar) {
        if (view instanceof g) {
            e.c cVar = dVar.f17412a;
            float f12 = cVar.f17444c;
            e.c cVar2 = dVar.f17413b;
            float fB = yr.b.b(f12, cVar2.f17444c, cVar.f17442a, cVar2.f17442a, f11);
            float height = view.getHeight();
            float width = view.getWidth();
            RectF rectFE = this.M.e(height, width, yr.b.b(0.0f, height / 2.0f, 0.0f, 1.0f, fB), yr.b.b(0.0f, width / 2.0f, 0.0f, 1.0f, fB));
            float fM2 = m2(f11, dVar);
            RectF rectF = new RectF(fM2 - (rectFE.width() / 2.0f), fM2 - (rectFE.height() / 2.0f), fM2 + (rectFE.width() / 2.0f), (rectFE.height() / 2.0f) + fM2);
            RectF rectF2 = new RectF(G2(), J2(), H2(), F2());
            if (this.D.e() == c.a.CONTAINED) {
                this.M.a(rectFE, rectF, rectF2);
            }
            this.M.l(rectFE, rectF, rectF2);
            ((g) view).a(rectFE);
        }
    }

    private void e3(@NonNull f fVar) {
        int i11 = this.A;
        int i12 = this.f17404y;
        if (i11 <= i12) {
            this.F = z2(fVar);
        } else {
            this.F = fVar.j(this.f17403x, i12, i11);
        }
        this.C.j(this.F.h());
    }

    private void f3() {
        int iA = a();
        int i11 = this.Q;
        if (iA == i11 || this.E == null) {
            return;
        }
        if (this.D.h(this, i11)) {
            V2();
        }
        this.Q = iA;
    }

    private void g2(View view, int i11, b bVar) {
        float fG = this.F.g() / 2.0f;
        t(view, i11);
        M0(view, 0, 0);
        float f11 = bVar.f17408c;
        this.M.k(view, (int) (f11 - fG), (int) (f11 + fG));
        d3(view, bVar.f17407b, bVar.f17409d);
    }

    private void g3() {
        if (!this.B || Y() < 1) {
            return;
        }
        int i11 = 0;
        while (i11 < Y() - 1) {
            int iR0 = r0(X(i11));
            int i12 = i11 + 1;
            int iR02 = r0(X(i12));
            if (iR0 > iR02) {
                R2();
                throw new IllegalStateException("Detected invalid child order. Child at index [" + i11 + "] had adapter position [" + iR0 + "] and child at index [" + i12 + "] had adapter position [" + iR02 + "].");
            }
            i11 = i12;
        }
    }

    private float h2(float f11, float f12) {
        return O2() ? f11 - f12 : f11 + f12;
    }

    private float i2(float f11, float f12) {
        return O2() ? f11 + f12 : f11 - f12;
    }

    private void j2(@NonNull RecyclerView.x xVar, int i11, int i12) {
        if (i11 < 0 || i11 >= a()) {
            return;
        }
        b bVarS2 = S2(xVar, n2(i11), i11);
        g2(bVarS2.f17406a, i12, bVarS2);
    }

    private void k2(RecyclerView.x xVar, RecyclerView.c0 c0Var, int i11) {
        float fN2 = n2(i11);
        while (i11 < c0Var.b()) {
            float fH2 = h2(fN2, this.F.g() / 2.0f);
            d dVarN2 = N2(this.F.h(), fH2, false);
            float fM2 = m2(fH2, dVarN2);
            if (P2(fM2, dVarN2)) {
                return;
            }
            fN2 = h2(fN2, this.F.g());
            if (!Q2(fM2, dVarN2)) {
                View viewO = xVar.o(i11);
                g2(viewO, -1, new b(viewO, fH2, fM2, dVarN2));
            }
            i11++;
        }
    }

    private void l2(RecyclerView.x xVar, int i11) {
        float fN2 = n2(i11);
        while (i11 >= 0) {
            float fH2 = h2(fN2, this.F.g() / 2.0f);
            d dVarN2 = N2(this.F.h(), fH2, false);
            float fM2 = m2(fH2, dVarN2);
            if (Q2(fM2, dVarN2)) {
                return;
            }
            fN2 = i2(fN2, this.F.g());
            if (!P2(fM2, dVarN2)) {
                View viewO = xVar.o(i11);
                g2(viewO, 0, new b(viewO, fH2, fM2, dVarN2));
            }
            i11--;
        }
    }

    private float m2(float f11, d dVar) {
        e.c cVar = dVar.f17412a;
        float f12 = cVar.f17443b;
        e.c cVar2 = dVar.f17413b;
        float fB = yr.b.b(f12, cVar2.f17443b, cVar.f17442a, cVar2.f17442a, f11);
        if (dVar.f17413b != this.F.d() && dVar.f17412a != this.F.k()) {
            return fB;
        }
        e.c cVar3 = dVar.f17413b;
        return fB + ((f11 - cVar3.f17442a) * (1.0f - cVar3.f17444c));
    }

    private float n2(int i11) {
        return h2(I2() - this.f17403x, this.F.g() * i11);
    }

    private int o2(RecyclerView.c0 c0Var, f fVar) {
        boolean zO2 = O2();
        e eVarL = zO2 ? fVar.l() : fVar.h();
        e.c cVarB = zO2 ? eVarL.b() : eVarL.i();
        int iB = (int) (((((c0Var.b() - 1) * eVarL.g()) * (zO2 ? -1.0f : 1.0f)) - (cVarB.f17442a - I2())) + (((zO2 ? -1 : 1) * cVarB.f17445d) / 2.0f));
        return zO2 ? Math.min(0, iB) : Math.max(0, iB);
    }

    private static int q2(int i11, int i12, int i13, int i14) {
        int i15 = i12 + i11;
        return i15 < i13 ? i13 - i12 : i15 > i14 ? i14 - i12 : i11;
    }

    private int r2(@NonNull f fVar) {
        boolean zO2 = O2();
        e eVarH = zO2 ? fVar.h() : fVar.l();
        return (int) (I2() - i2((zO2 ? eVarH.i() : eVarH.b()).f17442a, eVarH.g() / 2.0f));
    }

    private int s2(int i11) {
        int iE2 = E2();
        if (i11 == 1) {
            return -1;
        }
        if (i11 == 2) {
            return 1;
        }
        if (i11 == 17) {
            if (iE2 == 0) {
                return O2() ? 1 : -1;
            }
            return Integer.MIN_VALUE;
        }
        if (i11 == 33) {
            return iE2 == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i11 == 66) {
            if (iE2 == 0) {
                return O2() ? -1 : 1;
            }
            return Integer.MIN_VALUE;
        }
        if (i11 == 130) {
            return iE2 == 1 ? 1 : Integer.MIN_VALUE;
        }
        Log.d("CarouselLayoutManager", "Unknown focus request:" + i11);
        return Integer.MIN_VALUE;
    }

    private void t2(RecyclerView.x xVar, RecyclerView.c0 c0Var) {
        W2(xVar);
        if (Y() == 0) {
            l2(xVar, this.H - 1);
            k2(xVar, c0Var, this.H);
        } else {
            int iR0 = r0(X(0));
            int iR02 = r0(X(Y() - 1));
            l2(xVar, iR0 - 1);
            k2(xVar, c0Var, iR02 + 1);
        }
        g3();
    }

    private View u2() {
        return X(O2() ? 0 : Y() - 1);
    }

    private View v2() {
        return X(O2() ? Y() - 1 : 0);
    }

    private int w2() {
        return e() ? f() : g();
    }

    private float x2(View view) {
        super.e0(view, new Rect());
        return e() ? r0.centerX() : r0.centerY();
    }

    private int y2() {
        int i11;
        int i12;
        if (Y() <= 0) {
            return 0;
        }
        RecyclerView.r rVar = (RecyclerView.r) X(0).getLayoutParams();
        if (this.M.f17422a == 0) {
            i11 = ((ViewGroup.MarginLayoutParams) rVar).leftMargin;
            i12 = ((ViewGroup.MarginLayoutParams) rVar).rightMargin;
        } else {
            i11 = ((ViewGroup.MarginLayoutParams) rVar).topMargin;
            i12 = ((ViewGroup.MarginLayoutParams) rVar).bottomMargin;
        }
        return i11 + i12;
    }

    private e z2(f fVar) {
        return O2() ? fVar.h() : fVar.l();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public boolean A() {
        return !e();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public boolean C0() {
        return true;
    }

    int D2(int i11, @NonNull e eVar) {
        return L2(i11, eVar) - this.f17403x;
    }

    public int E2() {
        return this.M.f17422a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public int F(@NonNull RecyclerView.c0 c0Var) {
        if (Y() == 0 || this.E == null || a() <= 1) {
            return 0;
        }
        return (int) (y0() * (this.E.g().g() / H(c0Var)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public boolean F1(@NonNull RecyclerView recyclerView, @NonNull View view, @NonNull Rect rect, boolean z11, boolean z12) {
        int iM2;
        if (this.E == null || (iM2 = M2(r0(view), A2(r0(view)))) == 0) {
            return false;
        }
        Y2(recyclerView, M2(r0(view), this.E.j(this.f17403x + q2(iM2, this.f17403x, this.f17404y, this.A), this.f17404y, this.A)));
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public int G(@NonNull RecyclerView.c0 c0Var) {
        return this.f17403x;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public int H(@NonNull RecyclerView.c0 c0Var) {
        return this.A - this.f17404y;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public int I(@NonNull RecyclerView.c0 c0Var) {
        if (Y() == 0 || this.E == null || a() <= 1) {
            return 0;
        }
        return (int) (l0() * (this.E.g().g() / K(c0Var)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public int J(@NonNull RecyclerView.c0 c0Var) {
        return this.f17403x;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public int J1(int i11, RecyclerView.x xVar, RecyclerView.c0 c0Var) {
        if (z()) {
            return X2(i11, xVar, c0Var);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public int K(@NonNull RecyclerView.c0 c0Var) {
        return this.A - this.f17404y;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void K1(int i11) {
        this.X = i11;
        if (this.E == null) {
            return;
        }
        this.f17403x = L2(i11, A2(i11));
        this.H = h7.a.b(i11, 0, Math.max(0, a() - 1));
        e3(this.E);
        G1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public int L1(int i11, RecyclerView.x xVar, RecyclerView.c0 c0Var) {
        if (A()) {
            return X2(i11, xVar, c0Var);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void M0(@NonNull View view, int i11, int i12) {
        if (!(view instanceof g)) {
            throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
        }
        RecyclerView.r rVar = (RecyclerView.r) view.getLayoutParams();
        Rect rect = new Rect();
        y(view, rect);
        int i13 = i11 + rect.left + rect.right;
        int i14 = i12 + rect.top + rect.bottom;
        f fVar = this.E;
        float fG = (fVar == null || this.M.f17422a != 0) ? ((ViewGroup.MarginLayoutParams) rVar).width : fVar.g().g();
        f fVar2 = this.E;
        view.measure(RecyclerView.q.Z(y0(), z0(), getPaddingLeft() + getPaddingRight() + ((ViewGroup.MarginLayoutParams) rVar).leftMargin + ((ViewGroup.MarginLayoutParams) rVar).rightMargin + i13, (int) fG, z()), RecyclerView.q.Z(l0(), m0(), getPaddingTop() + getPaddingBottom() + ((ViewGroup.MarginLayoutParams) rVar).topMargin + ((ViewGroup.MarginLayoutParams) rVar).bottomMargin + i14, (int) ((fVar2 == null || this.M.f17422a != 1) ? ((ViewGroup.MarginLayoutParams) rVar).height : fVar2.g().g()), A()));
    }

    boolean O2() {
        return e() && n0() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public RecyclerView.r S() {
        return new RecyclerView.r(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void S0(RecyclerView recyclerView) {
        super.S0(recyclerView);
        this.D.f(recyclerView.getContext());
        V2();
        recyclerView.addOnLayoutChangeListener(this.N);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void U0(RecyclerView recyclerView, RecyclerView.x xVar) {
        super.U0(recyclerView, xVar);
        recyclerView.removeOnLayoutChangeListener(this.N);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public View V0(@NonNull View view, int i11, @NonNull RecyclerView.x xVar, @NonNull RecyclerView.c0 c0Var) {
        int iS2;
        if (Y() == 0 || (iS2 = s2(i11)) == Integer.MIN_VALUE) {
            return null;
        }
        if (iS2 == -1) {
            if (r0(view) == 0) {
                return null;
            }
            j2(xVar, r0(X(0)) - 1, 0);
            return v2();
        }
        if (r0(view) == a() - 1) {
            return null;
        }
        j2(xVar, r0(X(Y() - 1)) + 1, -1);
        return u2();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void V1(RecyclerView recyclerView, RecyclerView.c0 c0Var, int i11) {
        a aVar = new a(recyclerView.getContext());
        aVar.p(i11);
        W1(aVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void W0(@NonNull AccessibilityEvent accessibilityEvent) {
        super.W0(accessibilityEvent);
        if (Y() > 0) {
            accessibilityEvent.setFromIndex(r0(X(0)));
            accessibilityEvent.setToIndex(r0(X(Y() - 1)));
        }
    }

    public void Z2(int i11) {
        this.Y = i11;
        V2();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.b0.b
    public PointF b(int i11) {
        if (this.E == null) {
            return null;
        }
        int iD2 = D2(i11, A2(i11));
        return e() ? new PointF(iD2, 0.0f) : new PointF(0.0f, iD2);
    }

    public void b3(@NonNull com.google.android.material.carousel.c cVar) {
        this.D = cVar;
        V2();
    }

    public void c3(int i11) {
        if (i11 != 0 && i11 != 1) {
            throw new IllegalArgumentException("invalid orientation:" + i11);
        }
        v(null);
        com.google.android.material.carousel.b bVar = this.M;
        if (bVar == null || i11 != bVar.f17422a) {
            this.M = com.google.android.material.carousel.b.c(this, i11);
            V2();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void d1(@NonNull RecyclerView recyclerView, int i11, int i12) {
        super.d1(recyclerView, i11, i12);
        f3();
    }

    @Override // bs.a
    public boolean e() {
        return this.M.f17422a == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void e0(@NonNull View view, @NonNull Rect rect) {
        super.e0(view, rect);
        float fCenterY = rect.centerY();
        if (e()) {
            fCenterY = rect.centerX();
        }
        float fC2 = C2(fCenterY, N2(this.F.h(), fCenterY, true));
        float fWidth = e() ? (rect.width() - fC2) / 2.0f : 0.0f;
        float fHeight = e() ? 0.0f : (rect.height() - fC2) / 2.0f;
        rect.set((int) (rect.left + fWidth), (int) (rect.top + fHeight), (int) (rect.right - fWidth), (int) (rect.bottom - fHeight));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void e1(@NonNull RecyclerView recyclerView) {
        super.e1(recyclerView);
        f3();
    }

    @Override // bs.a
    public int f() {
        return y0();
    }

    @Override // bs.a
    public int g() {
        return l0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void g1(@NonNull RecyclerView recyclerView, int i11, int i12) {
        super.g1(recyclerView, i11, i12);
        f3();
    }

    @Override // bs.a
    public int i() {
        return this.Y;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void j1(RecyclerView.x xVar, RecyclerView.c0 c0Var) {
        if (c0Var.b() <= 0 || w2() <= 0.0f) {
            x1(xVar);
            this.H = 0;
            return;
        }
        boolean zO2 = O2();
        f fVar = this.E;
        boolean z11 = fVar == null;
        if (z11 || fVar.g().a() != w2()) {
            U2(xVar);
        }
        int iR2 = r2(this.E);
        int iO2 = o2(c0Var, this.E);
        this.f17404y = zO2 ? iO2 : iR2;
        if (zO2) {
            iO2 = iR2;
        }
        this.A = iO2;
        if (z11) {
            this.f17403x = iR2;
            this.L = this.E.i(a(), this.f17404y, this.A, O2());
            int i11 = this.X;
            if (i11 != -1) {
                this.f17403x = L2(i11, A2(i11));
            }
        }
        int i12 = this.f17403x;
        this.f17403x = i12 + q2(0, i12, this.f17404y, this.A);
        this.H = h7.a.b(this.H, 0, c0Var.b());
        e3(this.E);
        L(xVar);
        t2(xVar, c0Var);
        this.Q = a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void k1(RecyclerView.c0 c0Var) {
        super.k1(c0Var);
        if (Y() == 0) {
            this.H = 0;
        } else {
            this.H = r0(X(0));
        }
        g3();
    }

    int p2(int i11) {
        return (int) (this.f17403x - L2(i11, A2(i11)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public boolean z() {
        return e();
    }

    public CarouselLayoutManager(@NonNull com.google.android.material.carousel.c cVar) {
        this(cVar, 0);
    }

    public CarouselLayoutManager(@NonNull com.google.android.material.carousel.c cVar, int i11) {
        this.B = false;
        this.C = new c();
        this.H = 0;
        this.N = new View.OnLayoutChangeListener() { // from class: bs.b
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19) {
                CarouselLayoutManager.a2(this.f11409a, view, i12, i13, i14, i15, i16, i17, i18, i19);
            }
        };
        this.X = -1;
        this.Y = 0;
        b3(cVar);
        c3(i11);
    }

    public CarouselLayoutManager(Context context, AttributeSet attributeSet, int i11, int i12) {
        this.B = false;
        this.C = new c();
        this.H = 0;
        this.N = new View.OnLayoutChangeListener() { // from class: bs.b
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i122, int i13, int i14, int i15, int i16, int i17, int i18, int i19) {
                CarouselLayoutManager.a2(this.f11409a, view, i122, i13, i14, i15, i16, i17, i18, i19);
            }
        };
        this.X = -1;
        this.Y = 0;
        b3(new h());
        a3(context, attributeSet);
    }
}
