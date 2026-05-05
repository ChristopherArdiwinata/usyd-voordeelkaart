package com.caverock.androidsvg;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.util.Base64;
import android.util.Log;
import com.caverock.androidsvg.b;
import com.caverock.androidsvg.e;
import com.caverock.androidsvg.g;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.Stack;

/* JADX INFO: compiled from: SVGAndroidRenderer.java */
/* JADX INFO: loaded from: classes3.dex */
class h {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static HashSet<String> f14613i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Canvas f14614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f14615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.caverock.androidsvg.g f14616c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private C0237h f14617d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Stack<C0237h> f14618e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Stack<g.j0> f14619f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Stack<Matrix> f14620g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private b.q f14621h = null;

    /* JADX INFO: compiled from: SVGAndroidRenderer.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14622a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f14623b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f14624c;

        static {
            int[] iArr = new int[g.e0.d.values().length];
            f14624c = iArr;
            try {
                iArr[g.e0.d.Miter.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14624c[g.e0.d.Round.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14624c[g.e0.d.Bevel.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[g.e0.c.values().length];
            f14623b = iArr2;
            try {
                iArr2[g.e0.c.Butt.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14623b[g.e0.c.Round.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14623b[g.e0.c.Square.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr3 = new int[e.a.values().length];
            f14622a = iArr3;
            try {
                iArr3[e.a.xMidYMin.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f14622a[e.a.xMidYMid.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f14622a[e.a.xMidYMax.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f14622a[e.a.xMaxYMin.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f14622a[e.a.xMaxYMid.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f14622a[e.a.xMaxYMax.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f14622a[e.a.xMinYMid.ordinal()] = 7;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f14622a[e.a.xMinYMax.ordinal()] = 8;
            } catch (NoSuchFieldError unused14) {
            }
        }
    }

    /* JADX INFO: compiled from: SVGAndroidRenderer.java */
    private class b implements g.x {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f14626b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f14627c;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f14632h;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List<c> f14625a = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private c f14628d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f14629e = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f14630f = true;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f14631g = -1;

        b(g.w wVar) {
            if (wVar == null) {
                return;
            }
            wVar.h(this);
            if (this.f14632h) {
                this.f14628d.b(this.f14625a.get(this.f14631g));
                this.f14625a.set(this.f14631g, this.f14628d);
                this.f14632h = false;
            }
            c cVar = this.f14628d;
            if (cVar != null) {
                this.f14625a.add(cVar);
            }
        }

        @Override // com.caverock.androidsvg.g.x
        public void a(float f11, float f12) {
            if (this.f14632h) {
                this.f14628d.b(this.f14625a.get(this.f14631g));
                this.f14625a.set(this.f14631g, this.f14628d);
                this.f14632h = false;
            }
            c cVar = this.f14628d;
            if (cVar != null) {
                this.f14625a.add(cVar);
            }
            this.f14626b = f11;
            this.f14627c = f12;
            this.f14628d = h.this.new c(f11, f12, 0.0f, 0.0f);
            this.f14631g = this.f14625a.size();
        }

        List<c> b() {
            return this.f14625a;
        }

        @Override // com.caverock.androidsvg.g.x
        public void c(float f11, float f12, float f13, float f14, float f15, float f16) {
            if (this.f14630f || this.f14629e) {
                this.f14628d.a(f11, f12);
                this.f14625a.add(this.f14628d);
                this.f14629e = false;
            }
            this.f14628d = h.this.new c(f15, f16, f15 - f13, f16 - f14);
            this.f14632h = false;
        }

        @Override // com.caverock.androidsvg.g.x
        public void close() {
            this.f14625a.add(this.f14628d);
            d(this.f14626b, this.f14627c);
            this.f14632h = true;
        }

        @Override // com.caverock.androidsvg.g.x
        public void d(float f11, float f12) {
            this.f14628d.a(f11, f12);
            this.f14625a.add(this.f14628d);
            h hVar = h.this;
            c cVar = this.f14628d;
            this.f14628d = hVar.new c(f11, f12, f11 - cVar.f14634a, f12 - cVar.f14635b);
            this.f14632h = false;
        }

        @Override // com.caverock.androidsvg.g.x
        public void e(float f11, float f12, float f13, float f14) {
            this.f14628d.a(f11, f12);
            this.f14625a.add(this.f14628d);
            this.f14628d = h.this.new c(f13, f14, f13 - f11, f14 - f12);
            this.f14632h = false;
        }

        @Override // com.caverock.androidsvg.g.x
        public void f(float f11, float f12, float f13, boolean z11, boolean z12, float f14, float f15) {
            this.f14629e = true;
            this.f14630f = false;
            c cVar = this.f14628d;
            h.h(cVar.f14634a, cVar.f14635b, f11, f12, f13, z11, z12, f14, f15, this);
            this.f14630f = true;
            this.f14632h = false;
        }
    }

    /* JADX INFO: compiled from: SVGAndroidRenderer.java */
    private class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f14634a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f14635b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f14636c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f14637d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f14638e = false;

        c(float f11, float f12, float f13, float f14) {
            this.f14636c = 0.0f;
            this.f14637d = 0.0f;
            this.f14634a = f11;
            this.f14635b = f12;
            double dSqrt = Math.sqrt((f13 * f13) + (f14 * f14));
            if (dSqrt != 0.0d) {
                this.f14636c = (float) (((double) f13) / dSqrt);
                this.f14637d = (float) (((double) f14) / dSqrt);
            }
        }

        void a(float f11, float f12) {
            float f13 = f11 - this.f14634a;
            float f14 = f12 - this.f14635b;
            double dSqrt = Math.sqrt((f13 * f13) + (f14 * f14));
            if (dSqrt != 0.0d) {
                f13 = (float) (((double) f13) / dSqrt);
                f14 = (float) (((double) f14) / dSqrt);
            }
            float f15 = this.f14636c;
            if (f13 != (-f15) || f14 != (-this.f14637d)) {
                this.f14636c = f15 + f13;
                this.f14637d += f14;
            } else {
                this.f14638e = true;
                this.f14636c = -f14;
                this.f14637d = f13;
            }
        }

        void b(c cVar) {
            float f11 = cVar.f14636c;
            float f12 = this.f14636c;
            if (f11 == (-f12)) {
                float f13 = cVar.f14637d;
                if (f13 == (-this.f14637d)) {
                    this.f14638e = true;
                    this.f14636c = -f13;
                    this.f14637d = cVar.f14636c;
                    return;
                }
            }
            this.f14636c = f12 + f11;
            this.f14637d += cVar.f14637d;
        }

        public String toString() {
            return "(" + this.f14634a + "," + this.f14635b + " " + this.f14636c + "," + this.f14637d + ")";
        }
    }

    /* JADX INFO: compiled from: SVGAndroidRenderer.java */
    private class d implements g.x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Path f14640a = new Path();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f14641b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f14642c;

        d(g.w wVar) {
            if (wVar == null) {
                return;
            }
            wVar.h(this);
        }

        @Override // com.caverock.androidsvg.g.x
        public void a(float f11, float f12) {
            this.f14640a.moveTo(f11, f12);
            this.f14641b = f11;
            this.f14642c = f12;
        }

        Path b() {
            return this.f14640a;
        }

        @Override // com.caverock.androidsvg.g.x
        public void c(float f11, float f12, float f13, float f14, float f15, float f16) {
            this.f14640a.cubicTo(f11, f12, f13, f14, f15, f16);
            this.f14641b = f15;
            this.f14642c = f16;
        }

        @Override // com.caverock.androidsvg.g.x
        public void close() {
            this.f14640a.close();
        }

        @Override // com.caverock.androidsvg.g.x
        public void d(float f11, float f12) {
            this.f14640a.lineTo(f11, f12);
            this.f14641b = f11;
            this.f14642c = f12;
        }

        @Override // com.caverock.androidsvg.g.x
        public void e(float f11, float f12, float f13, float f14) {
            this.f14640a.quadTo(f11, f12, f13, f14);
            this.f14641b = f13;
            this.f14642c = f14;
        }

        @Override // com.caverock.androidsvg.g.x
        public void f(float f11, float f12, float f13, boolean z11, boolean z12, float f14, float f15) {
            h.h(this.f14641b, this.f14642c, f11, f12, f13, z11, z12, f14, f15, this);
            this.f14641b = f14;
            this.f14642c = f15;
        }
    }

    /* JADX INFO: compiled from: SVGAndroidRenderer.java */
    private class e extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Path f14644e;

        e(Path path, float f11, float f12) {
            super(f11, f12);
            this.f14644e = path;
        }

        @Override // com.caverock.androidsvg.h.f, com.caverock.androidsvg.h.j
        public void b(String str) {
            String str2;
            if (h.this.Y0()) {
                if (h.this.f14617d.f14654b) {
                    str2 = str;
                    h.this.f14614a.drawTextOnPath(str2, this.f14644e, this.f14646b, this.f14647c, h.this.f14617d.f14656d);
                } else {
                    str2 = str;
                }
                if (h.this.f14617d.f14655c) {
                    h.this.f14614a.drawTextOnPath(str2, this.f14644e, this.f14646b, this.f14647c, h.this.f14617d.f14657e);
                }
            } else {
                str2 = str;
            }
            this.f14646b += h.this.f14617d.f14656d.measureText(str2);
        }
    }

    /* JADX INFO: compiled from: SVGAndroidRenderer.java */
    private class f extends j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f14646b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f14647c;

        f(float f11, float f12) {
            super(h.this, null);
            this.f14646b = f11;
            this.f14647c = f12;
        }

        @Override // com.caverock.androidsvg.h.j
        public void b(String str) {
            h.y("TextSequence render", new Object[0]);
            if (h.this.Y0()) {
                if (h.this.f14617d.f14654b) {
                    h.this.f14614a.drawText(str, this.f14646b, this.f14647c, h.this.f14617d.f14656d);
                }
                if (h.this.f14617d.f14655c) {
                    h.this.f14614a.drawText(str, this.f14646b, this.f14647c, h.this.f14617d.f14657e);
                }
            }
            this.f14646b += h.this.f14617d.f14656d.measureText(str);
        }
    }

    /* JADX INFO: compiled from: SVGAndroidRenderer.java */
    private class g extends j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f14649b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f14650c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Path f14651d;

        g(float f11, float f12, Path path) {
            super(h.this, null);
            this.f14649b = f11;
            this.f14650c = f12;
            this.f14651d = path;
        }

        @Override // com.caverock.androidsvg.h.j
        public boolean a(g.y0 y0Var) {
            if (!(y0Var instanceof g.z0)) {
                return true;
            }
            h.Z0("Using <textPath> elements in a clip path is not supported.", new Object[0]);
            return false;
        }

        @Override // com.caverock.androidsvg.h.j
        public void b(String str) {
            String str2;
            if (h.this.Y0()) {
                Path path = new Path();
                str2 = str;
                h.this.f14617d.f14656d.getTextPath(str2, 0, str.length(), this.f14649b, this.f14650c, path);
                this.f14651d.addPath(path);
            } else {
                str2 = str;
            }
            this.f14649b += h.this.f14617d.f14656d.measureText(str2);
        }
    }

    /* JADX INFO: compiled from: SVGAndroidRenderer.java */
    private class i extends j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f14662b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f14663c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        RectF f14664d;

        i(float f11, float f12) {
            super(h.this, null);
            this.f14664d = new RectF();
            this.f14662b = f11;
            this.f14663c = f12;
        }

        @Override // com.caverock.androidsvg.h.j
        public boolean a(g.y0 y0Var) {
            if (!(y0Var instanceof g.z0)) {
                return true;
            }
            g.z0 z0Var = (g.z0) y0Var;
            g.n0 n0VarP = y0Var.f14556a.p(z0Var.f14610o);
            if (n0VarP == null) {
                h.F("TextPath path reference '%s' not found", z0Var.f14610o);
                return false;
            }
            g.v vVar = (g.v) n0VarP;
            Path pathB = h.this.new d(vVar.f14593o).b();
            Matrix matrix = vVar.f14545n;
            if (matrix != null) {
                pathB.transform(matrix);
            }
            RectF rectF = new RectF();
            pathB.computeBounds(rectF, true);
            this.f14664d.union(rectF);
            return false;
        }

        @Override // com.caverock.androidsvg.h.j
        public void b(String str) {
            if (h.this.Y0()) {
                Rect rect = new Rect();
                h.this.f14617d.f14656d.getTextBounds(str, 0, str.length(), rect);
                RectF rectF = new RectF(rect);
                rectF.offset(this.f14662b, this.f14663c);
                this.f14664d.union(rectF);
            }
            this.f14662b += h.this.f14617d.f14656d.measureText(str);
        }
    }

    /* JADX INFO: compiled from: SVGAndroidRenderer.java */
    private abstract class j {
        private j() {
        }

        public boolean a(g.y0 y0Var) {
            return true;
        }

        public abstract void b(String str);

        /* synthetic */ j(h hVar, a aVar) {
            this();
        }
    }

    h(Canvas canvas, float f11) {
        this.f14614a = canvas;
        this.f14615b = f11;
    }

    private boolean A() {
        Boolean bool = this.f14617d.f14653a.H;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    private void A0(g.n0 n0Var) {
        if (n0Var instanceof g.t) {
            return;
        }
        S0();
        u(n0Var);
        if (n0Var instanceof g.f0) {
            x0((g.f0) n0Var);
        } else if (n0Var instanceof g.e1) {
            E0((g.e1) n0Var);
        } else if (n0Var instanceof g.s0) {
            B0((g.s0) n0Var);
        } else if (n0Var instanceof g.m) {
            q0((g.m) n0Var);
        } else if (n0Var instanceof g.o) {
            r0((g.o) n0Var);
        } else if (n0Var instanceof g.v) {
            t0((g.v) n0Var);
        } else if (n0Var instanceof g.b0) {
            w0((g.b0) n0Var);
        } else if (n0Var instanceof g.d) {
            o0((g.d) n0Var);
        } else if (n0Var instanceof g.i) {
            p0((g.i) n0Var);
        } else if (n0Var instanceof g.q) {
            s0((g.q) n0Var);
        } else if (n0Var instanceof g.a0) {
            v0((g.a0) n0Var);
        } else if (n0Var instanceof g.z) {
            u0((g.z) n0Var);
        } else if (n0Var instanceof g.w0) {
            D0((g.w0) n0Var);
        }
        R0();
    }

    private void B(g.k0 k0Var, Path path) {
        g.o0 o0Var = this.f14617d.f14653a.f14487b;
        if (o0Var instanceof g.u) {
            g.n0 n0VarP = this.f14616c.p(((g.u) o0Var).f14589a);
            if (n0VarP instanceof g.y) {
                L(k0Var, path, (g.y) n0VarP);
                return;
            }
        }
        this.f14614a.drawPath(path, this.f14617d.f14656d);
    }

    private void B0(g.s0 s0Var) {
        y("Switch render", new Object[0]);
        W0(this.f14617d, s0Var);
        if (A()) {
            Matrix matrix = s0Var.f14551o;
            if (matrix != null) {
                this.f14614a.concat(matrix);
            }
            p(s0Var);
            boolean zM0 = m0();
            K0(s0Var);
            if (zM0) {
                j0(s0Var);
            }
            U0(s0Var);
        }
    }

    private void C(Path path) {
        C0237h c0237h = this.f14617d;
        if (c0237h.f14653a.f14509y1 != g.e0.i.NonScalingStroke) {
            this.f14614a.drawPath(path, c0237h.f14657e);
            return;
        }
        Matrix matrix = this.f14614a.getMatrix();
        Path path2 = new Path();
        path.transform(matrix, path2);
        this.f14614a.setMatrix(new Matrix());
        Shader shader = this.f14617d.f14657e.getShader();
        Matrix matrix2 = new Matrix();
        if (shader != null) {
            shader.getLocalMatrix(matrix2);
            Matrix matrix3 = new Matrix(matrix2);
            matrix3.postConcat(matrix);
            shader.setLocalMatrix(matrix3);
        }
        this.f14614a.drawPath(path2, this.f14617d.f14657e);
        this.f14614a.setMatrix(matrix);
        if (shader != null) {
            shader.setLocalMatrix(matrix2);
        }
    }

    private void C0(g.t0 t0Var, g.b bVar) {
        y("Symbol render", new Object[0]);
        if (bVar.f14459c == 0.0f || bVar.f14460d == 0.0f) {
            return;
        }
        com.caverock.androidsvg.e eVar = t0Var.f14566o;
        if (eVar == null) {
            eVar = com.caverock.androidsvg.e.f14430e;
        }
        W0(this.f14617d, t0Var);
        C0237h c0237h = this.f14617d;
        c0237h.f14658f = bVar;
        if (!c0237h.f14653a.B.booleanValue()) {
            g.b bVar2 = this.f14617d.f14658f;
            O0(bVar2.f14457a, bVar2.f14458b, bVar2.f14459c, bVar2.f14460d);
        }
        g.b bVar3 = t0Var.f14582p;
        if (bVar3 != null) {
            this.f14614a.concat(o(this.f14617d.f14658f, bVar3, eVar));
            this.f14617d.f14659g = t0Var.f14582p;
        } else {
            Canvas canvas = this.f14614a;
            g.b bVar4 = this.f14617d.f14658f;
            canvas.translate(bVar4.f14457a, bVar4.f14458b);
        }
        boolean zM0 = m0();
        F0(t0Var, true);
        if (zM0) {
            j0(t0Var);
        }
        U0(t0Var);
    }

    private float D(float f11, float f12, float f13, float f14) {
        return (f11 * f13) + (f12 * f14);
    }

    private void D0(g.w0 w0Var) {
        y("Text render", new Object[0]);
        W0(this.f14617d, w0Var);
        if (A()) {
            Matrix matrix = w0Var.f14600s;
            if (matrix != null) {
                this.f14614a.concat(matrix);
            }
            List<g.p> list = w0Var.f14453o;
            float fI = 0.0f;
            float fE = (list == null || list.size() == 0) ? 0.0f : w0Var.f14453o.get(0).e(this);
            List<g.p> list2 = w0Var.f14454p;
            float fI2 = (list2 == null || list2.size() == 0) ? 0.0f : w0Var.f14454p.get(0).i(this);
            List<g.p> list3 = w0Var.f14455q;
            float fE2 = (list3 == null || list3.size() == 0) ? 0.0f : w0Var.f14455q.get(0).e(this);
            List<g.p> list4 = w0Var.f14456r;
            if (list4 != null && list4.size() != 0) {
                fI = w0Var.f14456r.get(0).i(this);
            }
            g.e0.f fVarO = O();
            if (fVarO != g.e0.f.Start) {
                float fN = n(w0Var);
                if (fVarO == g.e0.f.Middle) {
                    fN /= 2.0f;
                }
                fE -= fN;
            }
            if (w0Var.f14544h == null) {
                i iVar = new i(fE, fI2);
                E(w0Var, iVar);
                RectF rectF = iVar.f14664d;
                w0Var.f14544h = new g.b(rectF.left, rectF.top, rectF.width(), iVar.f14664d.height());
            }
            U0(w0Var);
            r(w0Var);
            p(w0Var);
            boolean zM0 = m0();
            E(w0Var, new f(fE + fE2, fI2 + fI));
            if (zM0) {
                j0(w0Var);
            }
        }
    }

    private void E(g.y0 y0Var, j jVar) {
        if (A()) {
            Iterator<g.n0> it = y0Var.f14524i.iterator();
            boolean z11 = true;
            while (it.hasNext()) {
                g.n0 next = it.next();
                if (next instanceof g.c1) {
                    jVar.b(T0(((g.c1) next).f14471c, z11, !it.hasNext()));
                } else {
                    l0(next, jVar);
                }
                z11 = false;
            }
        }
    }

    private void E0(g.e1 e1Var) {
        y("Use render", new Object[0]);
        g.p pVar = e1Var.f14513s;
        if (pVar == null || !pVar.k()) {
            g.p pVar2 = e1Var.f14514t;
            if (pVar2 == null || !pVar2.k()) {
                W0(this.f14617d, e1Var);
                if (A()) {
                    g.n0 n0VarP = e1Var.f14556a.p(e1Var.f14510p);
                    if (n0VarP == null) {
                        F("Use reference '%s' not found", e1Var.f14510p);
                        return;
                    }
                    Matrix matrix = e1Var.f14551o;
                    if (matrix != null) {
                        this.f14614a.concat(matrix);
                    }
                    g.p pVar3 = e1Var.f14511q;
                    float fE = pVar3 != null ? pVar3.e(this) : 0.0f;
                    g.p pVar4 = e1Var.f14512r;
                    this.f14614a.translate(fE, pVar4 != null ? pVar4.i(this) : 0.0f);
                    p(e1Var);
                    boolean zM0 = m0();
                    i0(e1Var);
                    if (n0VarP instanceof g.f0) {
                        g.b bVarF0 = f0(null, null, e1Var.f14513s, e1Var.f14514t);
                        S0();
                        y0((g.f0) n0VarP, bVarF0);
                        R0();
                    } else if (n0VarP instanceof g.t0) {
                        g.p pVar5 = e1Var.f14513s;
                        if (pVar5 == null) {
                            pVar5 = new g.p(100.0f, g.d1.percent);
                        }
                        g.p pVar6 = e1Var.f14514t;
                        if (pVar6 == null) {
                            pVar6 = new g.p(100.0f, g.d1.percent);
                        }
                        g.b bVarF02 = f0(null, null, pVar5, pVar6);
                        S0();
                        C0((g.t0) n0VarP, bVarF02);
                        R0();
                    } else {
                        A0(n0VarP);
                    }
                    h0();
                    if (zM0) {
                        j0(e1Var);
                    }
                    U0(e1Var);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void F(String str, Object... objArr) {
        Log.e("SVGAndroidRenderer", String.format(str, objArr));
    }

    private void F0(g.j0 j0Var, boolean z11) {
        if (z11) {
            i0(j0Var);
        }
        Iterator<g.n0> it = j0Var.f().iterator();
        while (it.hasNext()) {
            A0(it.next());
        }
        if (z11) {
            h0();
        }
    }

    private void G(g.y0 y0Var, StringBuilder sb2) {
        Iterator<g.n0> it = y0Var.f14524i.iterator();
        boolean z11 = true;
        while (it.hasNext()) {
            g.n0 next = it.next();
            if (next instanceof g.y0) {
                G((g.y0) next, sb2);
            } else if (next instanceof g.c1) {
                sb2.append(T0(((g.c1) next).f14471c, z11, !it.hasNext()));
            }
            z11 = false;
        }
    }

    private void H(g.j jVar, String str) {
        g.n0 n0VarP = jVar.f14556a.p(str);
        if (n0VarP == null) {
            Z0("Gradient reference '%s' not found", str);
            return;
        }
        if (!(n0VarP instanceof g.j)) {
            F("Gradient href attributes must point to other gradient elements", new Object[0]);
            return;
        }
        if (n0VarP == jVar) {
            F("Circular reference in gradient href attribute '%s'", str);
            return;
        }
        g.j jVar2 = (g.j) n0VarP;
        if (jVar.f14540i == null) {
            jVar.f14540i = jVar2.f14540i;
        }
        if (jVar.f14541j == null) {
            jVar.f14541j = jVar2.f14541j;
        }
        if (jVar.f14542k == null) {
            jVar.f14542k = jVar2.f14542k;
        }
        if (jVar.f14539h.isEmpty()) {
            jVar.f14539h = jVar2.f14539h;
        }
        try {
            if (jVar instanceof g.m0) {
                I((g.m0) jVar, (g.m0) n0VarP);
            } else {
                J((g.q0) jVar, (g.q0) n0VarP);
            }
        } catch (ClassCastException unused) {
        }
        String str2 = jVar2.f14543l;
        if (str2 != null) {
            H(jVar, str2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x0101, code lost:
    
        if (r7 != 8) goto L68;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0118  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void H0(com.caverock.androidsvg.g.r r12, com.caverock.androidsvg.h.c r13) {
        /*
            Method dump skipped, instruction units count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.caverock.androidsvg.h.H0(com.caverock.androidsvg.g$r, com.caverock.androidsvg.h$c):void");
    }

    private void I(g.m0 m0Var, g.m0 m0Var2) {
        if (m0Var.f14552m == null) {
            m0Var.f14552m = m0Var2.f14552m;
        }
        if (m0Var.f14553n == null) {
            m0Var.f14553n = m0Var2.f14553n;
        }
        if (m0Var.f14554o == null) {
            m0Var.f14554o = m0Var2.f14554o;
        }
        if (m0Var.f14555p == null) {
            m0Var.f14555p = m0Var2.f14555p;
        }
    }

    private void I0(g.l lVar) {
        g.r rVar;
        g.r rVar2;
        g.r rVar3;
        int size;
        g.e0 e0Var = this.f14617d.f14653a;
        String str = e0Var.D;
        if (str == null && e0Var.E == null && e0Var.F == null) {
            return;
        }
        if (str == null) {
            rVar = null;
        } else {
            g.n0 n0VarP = lVar.f14556a.p(str);
            if (n0VarP != null) {
                rVar = (g.r) n0VarP;
            } else {
                F("Marker reference '%s' not found", this.f14617d.f14653a.D);
                rVar = null;
            }
        }
        String str2 = this.f14617d.f14653a.E;
        if (str2 == null) {
            rVar2 = null;
        } else {
            g.n0 n0VarP2 = lVar.f14556a.p(str2);
            if (n0VarP2 != null) {
                rVar2 = (g.r) n0VarP2;
            } else {
                F("Marker reference '%s' not found", this.f14617d.f14653a.E);
                rVar2 = null;
            }
        }
        String str3 = this.f14617d.f14653a.F;
        if (str3 == null) {
            rVar3 = null;
        } else {
            g.n0 n0VarP3 = lVar.f14556a.p(str3);
            if (n0VarP3 != null) {
                rVar3 = (g.r) n0VarP3;
            } else {
                F("Marker reference '%s' not found", this.f14617d.f14653a.F);
                rVar3 = null;
            }
        }
        List<c> listB = lVar instanceof g.v ? new b(((g.v) lVar).f14593o).b() : lVar instanceof g.q ? k((g.q) lVar) : l((g.z) lVar);
        if (listB == null || (size = listB.size()) == 0) {
            return;
        }
        g.e0 e0Var2 = this.f14617d.f14653a;
        e0Var2.F = null;
        e0Var2.E = null;
        e0Var2.D = null;
        if (rVar != null) {
            H0(rVar, listB.get(0));
        }
        if (rVar2 != null && listB.size() > 2) {
            c cVarN0 = listB.get(0);
            c cVar = listB.get(1);
            int i11 = 1;
            while (i11 < size - 1) {
                i11++;
                c cVar2 = listB.get(i11);
                cVarN0 = cVar.f14638e ? n0(cVarN0, cVar, cVar2) : cVar;
                H0(rVar2, cVarN0);
                cVar = cVar2;
            }
        }
        if (rVar3 != null) {
            H0(rVar3, listB.get(size - 1));
        }
    }

    private void J(g.q0 q0Var, g.q0 q0Var2) {
        if (q0Var.f14571m == null) {
            q0Var.f14571m = q0Var2.f14571m;
        }
        if (q0Var.f14572n == null) {
            q0Var.f14572n = q0Var2.f14572n;
        }
        if (q0Var.f14573o == null) {
            q0Var.f14573o = q0Var2.f14573o;
        }
        if (q0Var.f14574p == null) {
            q0Var.f14574p = q0Var2.f14574p;
        }
        if (q0Var.f14575q == null) {
            q0Var.f14575q = q0Var2.f14575q;
        }
    }

    private void J0(g.s sVar, g.k0 k0Var, g.b bVar) {
        float fE;
        float fI;
        y("Mask render", new Object[0]);
        Boolean bool = sVar.f14583o;
        if (bool == null || !bool.booleanValue()) {
            g.p pVar = sVar.f14587s;
            float fD = pVar != null ? pVar.d(this, 1.0f) : 1.2f;
            g.p pVar2 = sVar.f14588t;
            float fD2 = pVar2 != null ? pVar2.d(this, 1.0f) : 1.2f;
            fE = fD * bVar.f14459c;
            fI = fD2 * bVar.f14460d;
        } else {
            g.p pVar3 = sVar.f14587s;
            fE = pVar3 != null ? pVar3.e(this) : bVar.f14459c;
            g.p pVar4 = sVar.f14588t;
            fI = pVar4 != null ? pVar4.i(this) : bVar.f14460d;
        }
        if (fE == 0.0f || fI == 0.0f) {
            return;
        }
        S0();
        C0237h c0237hM = M(sVar);
        this.f14617d = c0237hM;
        c0237hM.f14653a.f14499m = Float.valueOf(1.0f);
        boolean zM0 = m0();
        this.f14614a.save();
        Boolean bool2 = sVar.f14584p;
        if (bool2 != null && !bool2.booleanValue()) {
            this.f14614a.translate(bVar.f14457a, bVar.f14458b);
            this.f14614a.scale(bVar.f14459c, bVar.f14460d);
        }
        F0(sVar, false);
        this.f14614a.restore();
        if (zM0) {
            k0(k0Var, bVar);
        }
        R0();
    }

    private void K(g.y yVar, String str) {
        g.n0 n0VarP = yVar.f14556a.p(str);
        if (n0VarP == null) {
            Z0("Pattern reference '%s' not found", str);
            return;
        }
        if (!(n0VarP instanceof g.y)) {
            F("Pattern href attributes must point to other pattern elements", new Object[0]);
            return;
        }
        if (n0VarP == yVar) {
            F("Circular reference in pattern href attribute '%s'", str);
            return;
        }
        g.y yVar2 = (g.y) n0VarP;
        if (yVar.f14601q == null) {
            yVar.f14601q = yVar2.f14601q;
        }
        if (yVar.f14602r == null) {
            yVar.f14602r = yVar2.f14602r;
        }
        if (yVar.f14603s == null) {
            yVar.f14603s = yVar2.f14603s;
        }
        if (yVar.f14604t == null) {
            yVar.f14604t = yVar2.f14604t;
        }
        if (yVar.f14605u == null) {
            yVar.f14605u = yVar2.f14605u;
        }
        if (yVar.f14606v == null) {
            yVar.f14606v = yVar2.f14606v;
        }
        if (yVar.f14607w == null) {
            yVar.f14607w = yVar2.f14607w;
        }
        if (yVar.f14524i.isEmpty()) {
            yVar.f14524i = yVar2.f14524i;
        }
        if (yVar.f14582p == null) {
            yVar.f14582p = yVar2.f14582p;
        }
        if (yVar.f14566o == null) {
            yVar.f14566o = yVar2.f14566o;
        }
        String str2 = yVar2.f14608x;
        if (str2 != null) {
            K(yVar, str2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void K0(g.s0 s0Var) {
        Set<String> setA;
        String language = Locale.getDefault().getLanguage();
        com.caverock.androidsvg.g.k();
        for (g.n0 n0Var : s0Var.f()) {
            if (n0Var instanceof g.g0) {
                g.g0 g0Var = (g.g0) n0Var;
                if (g0Var.b() == null && ((setA = g0Var.a()) == null || (!setA.isEmpty() && setA.contains(language)))) {
                    Set<String> setG = g0Var.g();
                    if (setG != null) {
                        if (f14613i == null) {
                            V();
                        }
                        if (setG.isEmpty() || !f14613i.containsAll(setG)) {
                        }
                    }
                    Set<String> setM = g0Var.m();
                    if (setM != null) {
                        setM.isEmpty();
                    } else {
                        Set<String> setN = g0Var.n();
                        if (setN == null) {
                            A0(n0Var);
                            return;
                        }
                        setN.isEmpty();
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x015a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void L(com.caverock.androidsvg.g.k0 r21, android.graphics.Path r22, com.caverock.androidsvg.g.y r23) {
        /*
            Method dump skipped, instruction units count: 530
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.caverock.androidsvg.h.L(com.caverock.androidsvg.g$k0, android.graphics.Path, com.caverock.androidsvg.g$y):void");
    }

    private void L0(g.z0 z0Var) {
        y("TextPath render", new Object[0]);
        W0(this.f14617d, z0Var);
        if (A() && Y0()) {
            g.n0 n0VarP = z0Var.f14556a.p(z0Var.f14610o);
            if (n0VarP == null) {
                F("TextPath reference '%s' not found", z0Var.f14610o);
                return;
            }
            g.v vVar = (g.v) n0VarP;
            Path pathB = new d(vVar.f14593o).b();
            Matrix matrix = vVar.f14545n;
            if (matrix != null) {
                pathB.transform(matrix);
            }
            PathMeasure pathMeasure = new PathMeasure(pathB, false);
            g.p pVar = z0Var.f14611p;
            float fD = pVar != null ? pVar.d(this, pathMeasure.getLength()) : 0.0f;
            g.e0.f fVarO = O();
            if (fVarO != g.e0.f.Start) {
                float fN = n(z0Var);
                if (fVarO == g.e0.f.Middle) {
                    fN /= 2.0f;
                }
                fD -= fN;
            }
            r((g.k0) z0Var.d());
            boolean zM0 = m0();
            E(z0Var, new e(pathB, fD, 0.0f));
            if (zM0) {
                j0(z0Var);
            }
        }
    }

    private C0237h M(g.n0 n0Var) {
        C0237h c0237h = new C0237h();
        V0(c0237h, g.e0.a());
        return N(n0Var, c0237h);
    }

    private boolean M0() {
        return this.f14617d.f14653a.f14499m.floatValue() < 1.0f || this.f14617d.f14653a.Y != null;
    }

    private C0237h N(g.n0 n0Var, C0237h c0237h) {
        ArrayList arrayList = new ArrayList();
        while (true) {
            if (n0Var instanceof g.l0) {
                arrayList.add(0, (g.l0) n0Var);
            }
            Object obj = n0Var.f14557b;
            if (obj == null) {
                break;
            }
            n0Var = (g.n0) obj;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            W0(c0237h, (g.l0) it.next());
        }
        C0237h c0237h2 = this.f14617d;
        c0237h.f14659g = c0237h2.f14659g;
        c0237h.f14658f = c0237h2.f14658f;
        return c0237h;
    }

    private void N0() {
        this.f14617d = new C0237h();
        this.f14618e = new Stack<>();
        V0(this.f14617d, g.e0.a());
        C0237h c0237h = this.f14617d;
        c0237h.f14658f = null;
        c0237h.f14660h = false;
        this.f14618e.push(new C0237h(c0237h));
        this.f14620g = new Stack<>();
        this.f14619f = new Stack<>();
    }

    private g.e0.f O() {
        g.e0.f fVar;
        g.e0 e0Var = this.f14617d.f14653a;
        if (e0Var.f14508y == g.e0.h.LTR || (fVar = e0Var.A) == g.e0.f.Middle) {
            return e0Var.A;
        }
        g.e0.f fVar2 = g.e0.f.Start;
        return fVar == fVar2 ? g.e0.f.End : fVar2;
    }

    private void O0(float f11, float f12, float f13, float f14) {
        float fE = f13 + f11;
        float fI = f14 + f12;
        g.c cVar = this.f14617d.f14653a.C;
        if (cVar != null) {
            f11 += cVar.f14470d.e(this);
            f12 += this.f14617d.f14653a.C.f14467a.i(this);
            fE -= this.f14617d.f14653a.C.f14468b.e(this);
            fI -= this.f14617d.f14653a.C.f14469c.i(this);
        }
        this.f14614a.clipRect(f11, f12, fE, fI);
    }

    private Path.FillType P() {
        g.e0.a aVar = this.f14617d.f14653a.X;
        return (aVar == null || aVar != g.e0.a.EvenOdd) ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
    }

    private void P0(C0237h c0237h, boolean z11, g.o0 o0Var) {
        int i11;
        g.e0 e0Var = c0237h.f14653a;
        float fFloatValue = (z11 ? e0Var.f14489d : e0Var.f14492f).floatValue();
        if (o0Var instanceof g.f) {
            i11 = ((g.f) o0Var).f14517a;
        } else if (!(o0Var instanceof g.C0236g)) {
            return;
        } else {
            i11 = c0237h.f14653a.f14500n.f14517a;
        }
        int iX = x(i11, fFloatValue);
        if (z11) {
            c0237h.f14656d.setColor(iX);
        } else {
            c0237h.f14657e.setColor(iX);
        }
    }

    private void Q0(boolean z11, g.c0 c0Var) {
        if (z11) {
            if (W(c0Var.f14548e, 2147483648L)) {
                C0237h c0237h = this.f14617d;
                g.e0 e0Var = c0237h.f14653a;
                g.o0 o0Var = c0Var.f14548e.Z;
                e0Var.f14487b = o0Var;
                c0237h.f14654b = o0Var != null;
            }
            if (W(c0Var.f14548e, 4294967296L)) {
                this.f14617d.f14653a.f14489d = c0Var.f14548e.f14490d1;
            }
            if (W(c0Var.f14548e, 6442450944L)) {
                C0237h c0237h2 = this.f14617d;
                P0(c0237h2, z11, c0237h2.f14653a.f14487b);
                return;
            }
            return;
        }
        if (W(c0Var.f14548e, 2147483648L)) {
            C0237h c0237h3 = this.f14617d;
            g.e0 e0Var2 = c0237h3.f14653a;
            g.o0 o0Var2 = c0Var.f14548e.Z;
            e0Var2.f14491e = o0Var2;
            c0237h3.f14655c = o0Var2 != null;
        }
        if (W(c0Var.f14548e, 4294967296L)) {
            this.f14617d.f14653a.f14492f = c0Var.f14548e.f14490d1;
        }
        if (W(c0Var.f14548e, 6442450944L)) {
            C0237h c0237h4 = this.f14617d;
            P0(c0237h4, z11, c0237h4.f14653a.f14491e);
        }
    }

    private void R0() {
        this.f14614a.restore();
        this.f14617d = this.f14618e.pop();
    }

    private void S0() {
        this.f14614a.save();
        this.f14618e.push(this.f14617d);
        this.f14617d = new C0237h(this.f14617d);
    }

    private String T0(String str, boolean z11, boolean z12) {
        if (this.f14617d.f14660h) {
            return str.replaceAll("[\\n\\t]", " ");
        }
        String strReplaceAll = str.replaceAll("\\n", "").replaceAll("\\t", " ");
        if (z11) {
            strReplaceAll = strReplaceAll.replaceAll("^\\s+", "");
        }
        if (z12) {
            strReplaceAll = strReplaceAll.replaceAll("\\s+$", "");
        }
        return strReplaceAll.replaceAll("\\s{2,}", " ");
    }

    private Path.FillType U() {
        g.e0.a aVar = this.f14617d.f14653a.f14488c;
        return (aVar == null || aVar != g.e0.a.EvenOdd) ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
    }

    private void U0(g.k0 k0Var) {
        if (k0Var.f14557b == null || k0Var.f14544h == null) {
            return;
        }
        Matrix matrix = new Matrix();
        if (this.f14620g.peek().invert(matrix)) {
            g.b bVar = k0Var.f14544h;
            float f11 = bVar.f14457a;
            float f12 = bVar.f14458b;
            float fB = bVar.b();
            g.b bVar2 = k0Var.f14544h;
            float f13 = bVar2.f14458b;
            float fB2 = bVar2.b();
            float fC = k0Var.f14544h.c();
            g.b bVar3 = k0Var.f14544h;
            float[] fArr = {f11, f12, fB, f13, fB2, fC, bVar3.f14457a, bVar3.c()};
            matrix.preConcat(this.f14614a.getMatrix());
            matrix.mapPoints(fArr);
            float f14 = fArr[0];
            float f15 = fArr[1];
            RectF rectF = new RectF(f14, f15, f14, f15);
            for (int i11 = 2; i11 <= 6; i11 += 2) {
                float f16 = fArr[i11];
                if (f16 < rectF.left) {
                    rectF.left = f16;
                }
                if (f16 > rectF.right) {
                    rectF.right = f16;
                }
                float f17 = fArr[i11 + 1];
                if (f17 < rectF.top) {
                    rectF.top = f17;
                }
                if (f17 > rectF.bottom) {
                    rectF.bottom = f17;
                }
            }
            g.k0 k0Var2 = (g.k0) this.f14619f.peek();
            g.b bVar4 = k0Var2.f14544h;
            if (bVar4 == null) {
                k0Var2.f14544h = g.b.a(rectF.left, rectF.top, rectF.right, rectF.bottom);
            } else {
                bVar4.e(g.b.a(rectF.left, rectF.top, rectF.right, rectF.bottom));
            }
        }
    }

    private static synchronized void V() {
        HashSet<String> hashSet = new HashSet<>();
        f14613i = hashSet;
        hashSet.add("Structure");
        f14613i.add("BasicStructure");
        f14613i.add("ConditionalProcessing");
        f14613i.add("Image");
        f14613i.add("Style");
        f14613i.add("ViewportAttribute");
        f14613i.add("Shape");
        f14613i.add("BasicText");
        f14613i.add("PaintAttribute");
        f14613i.add("BasicPaintAttribute");
        f14613i.add("OpacityAttribute");
        f14613i.add("BasicGraphicsAttribute");
        f14613i.add("Marker");
        f14613i.add("Gradient");
        f14613i.add("Pattern");
        f14613i.add("Clip");
        f14613i.add("BasicClip");
        f14613i.add("Mask");
        f14613i.add("View");
    }

    private void V0(C0237h c0237h, g.e0 e0Var) {
        if (W(e0Var, ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_PDF)) {
            c0237h.f14653a.f14500n = e0Var.f14500n;
        }
        if (W(e0Var, ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLSX)) {
            c0237h.f14653a.f14499m = e0Var.f14499m;
        }
        if (W(e0Var, 1L)) {
            c0237h.f14653a.f14487b = e0Var.f14487b;
            g.o0 o0Var = e0Var.f14487b;
            c0237h.f14654b = (o0Var == null || o0Var == g.f.f14516c) ? false : true;
        }
        if (W(e0Var, 4L)) {
            c0237h.f14653a.f14489d = e0Var.f14489d;
        }
        if (W(e0Var, 6149L)) {
            P0(c0237h, true, c0237h.f14653a.f14487b);
        }
        if (W(e0Var, 2L)) {
            c0237h.f14653a.f14488c = e0Var.f14488c;
        }
        if (W(e0Var, 8L)) {
            c0237h.f14653a.f14491e = e0Var.f14491e;
            g.o0 o0Var2 = e0Var.f14491e;
            c0237h.f14655c = (o0Var2 == null || o0Var2 == g.f.f14516c) ? false : true;
        }
        if (W(e0Var, 16L)) {
            c0237h.f14653a.f14492f = e0Var.f14492f;
        }
        if (W(e0Var, 6168L)) {
            P0(c0237h, false, c0237h.f14653a.f14491e);
        }
        if (W(e0Var, 34359738368L)) {
            c0237h.f14653a.f14509y1 = e0Var.f14509y1;
        }
        if (W(e0Var, 32L)) {
            g.e0 e0Var2 = c0237h.f14653a;
            g.p pVar = e0Var.f14493g;
            e0Var2.f14493g = pVar;
            c0237h.f14657e.setStrokeWidth(pVar.c(this));
        }
        if (W(e0Var, 64L)) {
            c0237h.f14653a.f14494h = e0Var.f14494h;
            int i11 = a.f14623b[e0Var.f14494h.ordinal()];
            if (i11 == 1) {
                c0237h.f14657e.setStrokeCap(Paint.Cap.BUTT);
            } else if (i11 == 2) {
                c0237h.f14657e.setStrokeCap(Paint.Cap.ROUND);
            } else if (i11 == 3) {
                c0237h.f14657e.setStrokeCap(Paint.Cap.SQUARE);
            }
        }
        if (W(e0Var, 128L)) {
            c0237h.f14653a.f14495i = e0Var.f14495i;
            int i12 = a.f14624c[e0Var.f14495i.ordinal()];
            if (i12 == 1) {
                c0237h.f14657e.setStrokeJoin(Paint.Join.MITER);
            } else if (i12 == 2) {
                c0237h.f14657e.setStrokeJoin(Paint.Join.ROUND);
            } else if (i12 == 3) {
                c0237h.f14657e.setStrokeJoin(Paint.Join.BEVEL);
            }
        }
        if (W(e0Var, 256L)) {
            c0237h.f14653a.f14496j = e0Var.f14496j;
            c0237h.f14657e.setStrokeMiter(e0Var.f14496j.floatValue());
        }
        if (W(e0Var, 512L)) {
            c0237h.f14653a.f14497k = e0Var.f14497k;
        }
        if (W(e0Var, ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS)) {
            c0237h.f14653a.f14498l = e0Var.f14498l;
        }
        Typeface typefaceT = null;
        if (W(e0Var, 1536L)) {
            g.p[] pVarArr = c0237h.f14653a.f14497k;
            if (pVarArr == null) {
                c0237h.f14657e.setPathEffect(null);
            } else {
                int length = pVarArr.length;
                int i13 = length % 2 == 0 ? length : length * 2;
                float[] fArr = new float[i13];
                float f11 = 0.0f;
                for (int i14 = 0; i14 < i13; i14++) {
                    float fC = c0237h.f14653a.f14497k[i14 % length].c(this);
                    fArr[i14] = fC;
                    f11 += fC;
                }
                if (f11 == 0.0f) {
                    c0237h.f14657e.setPathEffect(null);
                } else {
                    float fC2 = c0237h.f14653a.f14498l.c(this);
                    if (fC2 < 0.0f) {
                        fC2 = (fC2 % f11) + f11;
                    }
                    c0237h.f14657e.setPathEffect(new DashPathEffect(fArr, fC2));
                }
            }
        }
        if (W(e0Var, 16384L)) {
            float fQ = Q();
            c0237h.f14653a.f14502p = e0Var.f14502p;
            c0237h.f14656d.setTextSize(e0Var.f14502p.d(this, fQ));
            c0237h.f14657e.setTextSize(e0Var.f14502p.d(this, fQ));
        }
        if (W(e0Var, 8192L)) {
            c0237h.f14653a.f14501o = e0Var.f14501o;
        }
        if (W(e0Var, 32768L)) {
            if (e0Var.f14503q.intValue() == -1 && c0237h.f14653a.f14503q.intValue() > 100) {
                g.e0 e0Var3 = c0237h.f14653a;
                e0Var3.f14503q = Integer.valueOf(e0Var3.f14503q.intValue() - 100);
            } else if (e0Var.f14503q.intValue() != 1 || c0237h.f14653a.f14503q.intValue() >= 900) {
                c0237h.f14653a.f14503q = e0Var.f14503q;
            } else {
                g.e0 e0Var4 = c0237h.f14653a;
                e0Var4.f14503q = Integer.valueOf(e0Var4.f14503q.intValue() + 100);
            }
        }
        if (W(e0Var, 65536L)) {
            c0237h.f14653a.f14504r = e0Var.f14504r;
        }
        if (W(e0Var, 106496L)) {
            if (c0237h.f14653a.f14501o != null && this.f14616c != null) {
                com.caverock.androidsvg.g.k();
                for (String str : c0237h.f14653a.f14501o) {
                    g.e0 e0Var5 = c0237h.f14653a;
                    typefaceT = t(str, e0Var5.f14503q, e0Var5.f14504r);
                    if (typefaceT != null) {
                        break;
                    }
                }
            }
            if (typefaceT == null) {
                g.e0 e0Var6 = c0237h.f14653a;
                typefaceT = t("serif", e0Var6.f14503q, e0Var6.f14504r);
            }
            c0237h.f14656d.setTypeface(typefaceT);
            c0237h.f14657e.setTypeface(typefaceT);
        }
        if (W(e0Var, 131072L)) {
            c0237h.f14653a.f14506x = e0Var.f14506x;
            Paint paint = c0237h.f14656d;
            g.e0.EnumC0235g enumC0235g = e0Var.f14506x;
            g.e0.EnumC0235g enumC0235g2 = g.e0.EnumC0235g.LineThrough;
            paint.setStrikeThruText(enumC0235g == enumC0235g2);
            Paint paint2 = c0237h.f14656d;
            g.e0.EnumC0235g enumC0235g3 = e0Var.f14506x;
            g.e0.EnumC0235g enumC0235g4 = g.e0.EnumC0235g.Underline;
            paint2.setUnderlineText(enumC0235g3 == enumC0235g4);
            c0237h.f14657e.setStrikeThruText(e0Var.f14506x == enumC0235g2);
            c0237h.f14657e.setUnderlineText(e0Var.f14506x == enumC0235g4);
        }
        if (W(e0Var, 68719476736L)) {
            c0237h.f14653a.f14508y = e0Var.f14508y;
        }
        if (W(e0Var, 262144L)) {
            c0237h.f14653a.A = e0Var.A;
        }
        if (W(e0Var, 524288L)) {
            c0237h.f14653a.B = e0Var.B;
        }
        if (W(e0Var, 2097152L)) {
            c0237h.f14653a.D = e0Var.D;
        }
        if (W(e0Var, 4194304L)) {
            c0237h.f14653a.E = e0Var.E;
        }
        if (W(e0Var, 8388608L)) {
            c0237h.f14653a.F = e0Var.F;
        }
        if (W(e0Var, 16777216L)) {
            c0237h.f14653a.H = e0Var.H;
        }
        if (W(e0Var, 33554432L)) {
            c0237h.f14653a.L = e0Var.L;
        }
        if (W(e0Var, 1048576L)) {
            c0237h.f14653a.C = e0Var.C;
        }
        if (W(e0Var, 268435456L)) {
            c0237h.f14653a.Q = e0Var.Q;
        }
        if (W(e0Var, 536870912L)) {
            c0237h.f14653a.X = e0Var.X;
        }
        if (W(e0Var, 1073741824L)) {
            c0237h.f14653a.Y = e0Var.Y;
        }
        if (W(e0Var, 67108864L)) {
            c0237h.f14653a.M = e0Var.M;
        }
        if (W(e0Var, 134217728L)) {
            c0237h.f14653a.N = e0Var.N;
        }
        if (W(e0Var, 8589934592L)) {
            c0237h.f14653a.f14505s1 = e0Var.f14505s1;
        }
        if (W(e0Var, 17179869184L)) {
            c0237h.f14653a.f14507x1 = e0Var.f14507x1;
        }
        if (W(e0Var, 137438953472L)) {
            c0237h.f14653a.W1 = e0Var.W1;
        }
    }

    private boolean W(g.e0 e0Var, long j11) {
        return (e0Var.f14486a & j11) != 0;
    }

    private void W0(C0237h c0237h, g.l0 l0Var) {
        c0237h.f14653a.b(l0Var.f14557b == null);
        g.e0 e0Var = l0Var.f14548e;
        if (e0Var != null) {
            V0(c0237h, e0Var);
        }
        if (this.f14616c.n()) {
            for (b.p pVar : this.f14616c.d()) {
                if (com.caverock.androidsvg.b.l(this.f14621h, pVar.f14412a, l0Var)) {
                    V0(c0237h, pVar.f14413b);
                }
            }
        }
        g.e0 e0Var2 = l0Var.f14549f;
        if (e0Var2 != null) {
            V0(c0237h, e0Var2);
        }
    }

    private void X(boolean z11, g.b bVar, g.m0 m0Var) {
        float fD;
        float f11;
        float fD2;
        float f12;
        String str = m0Var.f14543l;
        if (str != null) {
            H(m0Var, str);
        }
        Boolean bool = m0Var.f14540i;
        int i11 = 0;
        boolean z12 = bool != null && bool.booleanValue();
        C0237h c0237h = this.f14617d;
        Paint paint = z11 ? c0237h.f14656d : c0237h.f14657e;
        if (z12) {
            g.b bVarS = S();
            g.p pVar = m0Var.f14552m;
            float fE = pVar != null ? pVar.e(this) : 0.0f;
            g.p pVar2 = m0Var.f14553n;
            fD = pVar2 != null ? pVar2.i(this) : 0.0f;
            g.p pVar3 = m0Var.f14554o;
            float fE2 = pVar3 != null ? pVar3.e(this) : bVarS.f14459c;
            g.p pVar4 = m0Var.f14555p;
            f12 = fE2;
            f11 = fE;
            fD2 = pVar4 != null ? pVar4.i(this) : 0.0f;
        } else {
            g.p pVar5 = m0Var.f14552m;
            float fD3 = pVar5 != null ? pVar5.d(this, 1.0f) : 0.0f;
            g.p pVar6 = m0Var.f14553n;
            fD = pVar6 != null ? pVar6.d(this, 1.0f) : 0.0f;
            g.p pVar7 = m0Var.f14554o;
            float fD4 = pVar7 != null ? pVar7.d(this, 1.0f) : 1.0f;
            g.p pVar8 = m0Var.f14555p;
            f11 = fD3;
            fD2 = pVar8 != null ? pVar8.d(this, 1.0f) : 0.0f;
            f12 = fD4;
        }
        float f13 = fD;
        S0();
        this.f14617d = M(m0Var);
        Matrix matrix = new Matrix();
        if (!z12) {
            matrix.preTranslate(bVar.f14457a, bVar.f14458b);
            matrix.preScale(bVar.f14459c, bVar.f14460d);
        }
        Matrix matrix2 = m0Var.f14541j;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
        int size = m0Var.f14539h.size();
        if (size == 0) {
            R0();
            if (z11) {
                this.f14617d.f14654b = false;
                return;
            } else {
                this.f14617d.f14655c = false;
                return;
            }
        }
        int[] iArr = new int[size];
        float[] fArr = new float[size];
        Iterator<g.n0> it = m0Var.f14539h.iterator();
        float f14 = -1.0f;
        while (it.hasNext()) {
            g.d0 d0Var = (g.d0) it.next();
            Float f15 = d0Var.f14476h;
            float fFloatValue = f15 != null ? f15.floatValue() : 0.0f;
            if (i11 == 0 || fFloatValue >= f14) {
                fArr[i11] = fFloatValue;
                f14 = fFloatValue;
            } else {
                fArr[i11] = f14;
            }
            S0();
            W0(this.f14617d, d0Var);
            g.e0 e0Var = this.f14617d.f14653a;
            g.f fVar = (g.f) e0Var.M;
            if (fVar == null) {
                fVar = g.f.f14515b;
            }
            iArr[i11] = x(fVar.f14517a, e0Var.N.floatValue());
            i11++;
            R0();
        }
        if ((f11 == f12 && f13 == fD2) || size == 1) {
            R0();
            paint.setColor(iArr[size - 1]);
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        g.k kVar = m0Var.f14542k;
        if (kVar != null) {
            if (kVar == g.k.reflect) {
                tileMode = Shader.TileMode.MIRROR;
            } else if (kVar == g.k.repeat) {
                tileMode = Shader.TileMode.REPEAT;
            }
        }
        Shader.TileMode tileMode2 = tileMode;
        R0();
        LinearGradient linearGradient = new LinearGradient(f11, f13, f12, fD2, iArr, fArr, tileMode2);
        linearGradient.setLocalMatrix(matrix);
        paint.setShader(linearGradient);
        paint.setAlpha(w(this.f14617d.f14653a.f14489d.floatValue()));
    }

    private void X0() {
        int iX;
        g.e0 e0Var = this.f14617d.f14653a;
        g.o0 o0Var = e0Var.f14505s1;
        if (o0Var instanceof g.f) {
            iX = ((g.f) o0Var).f14517a;
        } else if (!(o0Var instanceof g.C0236g)) {
            return;
        } else {
            iX = e0Var.f14500n.f14517a;
        }
        Float f11 = e0Var.f14507x1;
        if (f11 != null) {
            iX = x(iX, f11.floatValue());
        }
        this.f14614a.drawColor(iX);
    }

    private Path Y(g.d dVar) {
        g.p pVar = dVar.f14473o;
        float fE = pVar != null ? pVar.e(this) : 0.0f;
        g.p pVar2 = dVar.f14474p;
        float fI = pVar2 != null ? pVar2.i(this) : 0.0f;
        float fC = dVar.f14475q.c(this);
        float f11 = fE - fC;
        float f12 = fI - fC;
        float f13 = fE + fC;
        float f14 = fI + fC;
        if (dVar.f14544h == null) {
            float f15 = 2.0f * fC;
            dVar.f14544h = new g.b(f11, f12, f15, f15);
        }
        float f16 = fC * 0.5522848f;
        Path path = new Path();
        path.moveTo(fE, f12);
        float f17 = fE + f16;
        float f18 = fI - f16;
        path.cubicTo(f17, f12, f13, f18, f13, fI);
        float f19 = fI + f16;
        path.cubicTo(f13, f19, f17, f14, fE, f14);
        float f21 = fE - f16;
        path.cubicTo(f21, f14, f11, f19, f11, fI);
        path.cubicTo(f11, f18, f21, f12, fE, f12);
        path.close();
        return path;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Y0() {
        Boolean bool = this.f14617d.f14653a.L;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    private Path Z(g.i iVar) {
        g.p pVar = iVar.f14530o;
        float fE = pVar != null ? pVar.e(this) : 0.0f;
        g.p pVar2 = iVar.f14531p;
        float fI = pVar2 != null ? pVar2.i(this) : 0.0f;
        float fE2 = iVar.f14532q.e(this);
        float fI2 = iVar.f14533r.i(this);
        float f11 = fE - fE2;
        float f12 = fI - fI2;
        float f13 = fE + fE2;
        float f14 = fI + fI2;
        if (iVar.f14544h == null) {
            iVar.f14544h = new g.b(f11, f12, fE2 * 2.0f, 2.0f * fI2);
        }
        float f15 = fE2 * 0.5522848f;
        float f16 = fI2 * 0.5522848f;
        Path path = new Path();
        path.moveTo(fE, f12);
        float f17 = fE + f15;
        float f18 = fI - f16;
        path.cubicTo(f17, f12, f13, f18, f13, fI);
        float f19 = fI + f16;
        path.cubicTo(f13, f19, f17, f14, fE, f14);
        float f21 = fE - f15;
        path.cubicTo(f21, f14, f11, f19, f11, fI);
        path.cubicTo(f11, f18, f21, f12, fE, f12);
        path.close();
        return path;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void Z0(String str, Object... objArr) {
        Log.w("SVGAndroidRenderer", String.format(str, objArr));
    }

    private Path a0(g.q qVar) {
        g.p pVar = qVar.f14567o;
        float fE = pVar == null ? 0.0f : pVar.e(this);
        g.p pVar2 = qVar.f14568p;
        float fI = pVar2 == null ? 0.0f : pVar2.i(this);
        g.p pVar3 = qVar.f14569q;
        float fE2 = pVar3 == null ? 0.0f : pVar3.e(this);
        g.p pVar4 = qVar.f14570r;
        float fI2 = pVar4 != null ? pVar4.i(this) : 0.0f;
        if (qVar.f14544h == null) {
            qVar.f14544h = new g.b(Math.min(fE, fE2), Math.min(fI, fI2), Math.abs(fE2 - fE), Math.abs(fI2 - fI));
        }
        Path path = new Path();
        path.moveTo(fE, fI);
        path.lineTo(fE2, fI2);
        return path;
    }

    private Path b0(g.z zVar) {
        Path path = new Path();
        float[] fArr = zVar.f14609o;
        path.moveTo(fArr[0], fArr[1]);
        int i11 = 2;
        while (true) {
            float[] fArr2 = zVar.f14609o;
            if (i11 >= fArr2.length) {
                break;
            }
            path.lineTo(fArr2[i11], fArr2[i11 + 1]);
            i11 += 2;
        }
        if (zVar instanceof g.a0) {
            path.close();
        }
        if (zVar.f14544h == null) {
            zVar.f14544h = m(path);
        }
        return path;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.graphics.Path c0(com.caverock.androidsvg.g.b0 r20) {
        /*
            Method dump skipped, instruction units count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.caverock.androidsvg.h.c0(com.caverock.androidsvg.g$b0):android.graphics.Path");
    }

    private Path d0(g.w0 w0Var) {
        List<g.p> list = w0Var.f14453o;
        float fI = 0.0f;
        float fE = (list == null || list.size() == 0) ? 0.0f : w0Var.f14453o.get(0).e(this);
        List<g.p> list2 = w0Var.f14454p;
        float fI2 = (list2 == null || list2.size() == 0) ? 0.0f : w0Var.f14454p.get(0).i(this);
        List<g.p> list3 = w0Var.f14455q;
        float fE2 = (list3 == null || list3.size() == 0) ? 0.0f : w0Var.f14455q.get(0).e(this);
        List<g.p> list4 = w0Var.f14456r;
        if (list4 != null && list4.size() != 0) {
            fI = w0Var.f14456r.get(0).i(this);
        }
        if (this.f14617d.f14653a.A != g.e0.f.Start) {
            float fN = n(w0Var);
            if (this.f14617d.f14653a.A == g.e0.f.Middle) {
                fN /= 2.0f;
            }
            fE -= fN;
        }
        if (w0Var.f14544h == null) {
            i iVar = new i(fE, fI2);
            E(w0Var, iVar);
            RectF rectF = iVar.f14664d;
            w0Var.f14544h = new g.b(rectF.left, rectF.top, rectF.width(), iVar.f14664d.height());
        }
        Path path = new Path();
        E(w0Var, new g(fE + fE2, fI2 + fI, path));
        return path;
    }

    private void e0(boolean z11, g.b bVar, g.q0 q0Var) {
        float f11;
        float fD;
        float f12;
        String str = q0Var.f14543l;
        if (str != null) {
            H(q0Var, str);
        }
        Boolean bool = q0Var.f14540i;
        int i11 = 0;
        boolean z12 = bool != null && bool.booleanValue();
        C0237h c0237h = this.f14617d;
        Paint paint = z11 ? c0237h.f14656d : c0237h.f14657e;
        if (z12) {
            g.p pVar = new g.p(50.0f, g.d1.percent);
            g.p pVar2 = q0Var.f14571m;
            float fE = pVar2 != null ? pVar2.e(this) : pVar.e(this);
            g.p pVar3 = q0Var.f14572n;
            float fI = pVar3 != null ? pVar3.i(this) : pVar.i(this);
            g.p pVar4 = q0Var.f14573o;
            fD = pVar4 != null ? pVar4.c(this) : pVar.c(this);
            f11 = fE;
            f12 = fI;
        } else {
            g.p pVar5 = q0Var.f14571m;
            float fD2 = pVar5 != null ? pVar5.d(this, 1.0f) : 0.5f;
            g.p pVar6 = q0Var.f14572n;
            float fD3 = pVar6 != null ? pVar6.d(this, 1.0f) : 0.5f;
            g.p pVar7 = q0Var.f14573o;
            f11 = fD2;
            fD = pVar7 != null ? pVar7.d(this, 1.0f) : 0.5f;
            f12 = fD3;
        }
        S0();
        this.f14617d = M(q0Var);
        Matrix matrix = new Matrix();
        if (!z12) {
            matrix.preTranslate(bVar.f14457a, bVar.f14458b);
            matrix.preScale(bVar.f14459c, bVar.f14460d);
        }
        Matrix matrix2 = q0Var.f14541j;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
        int size = q0Var.f14539h.size();
        if (size == 0) {
            R0();
            if (z11) {
                this.f14617d.f14654b = false;
                return;
            } else {
                this.f14617d.f14655c = false;
                return;
            }
        }
        int[] iArr = new int[size];
        float[] fArr = new float[size];
        Iterator<g.n0> it = q0Var.f14539h.iterator();
        float f13 = -1.0f;
        while (it.hasNext()) {
            g.d0 d0Var = (g.d0) it.next();
            Float f14 = d0Var.f14476h;
            float fFloatValue = f14 != null ? f14.floatValue() : 0.0f;
            if (i11 == 0 || fFloatValue >= f13) {
                fArr[i11] = fFloatValue;
                f13 = fFloatValue;
            } else {
                fArr[i11] = f13;
            }
            S0();
            W0(this.f14617d, d0Var);
            g.e0 e0Var = this.f14617d.f14653a;
            g.f fVar = (g.f) e0Var.M;
            if (fVar == null) {
                fVar = g.f.f14515b;
            }
            iArr[i11] = x(fVar.f14517a, e0Var.N.floatValue());
            i11++;
            R0();
        }
        if (fD == 0.0f || size == 1) {
            R0();
            paint.setColor(iArr[size - 1]);
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        g.k kVar = q0Var.f14542k;
        if (kVar != null) {
            if (kVar == g.k.reflect) {
                tileMode = Shader.TileMode.MIRROR;
            } else if (kVar == g.k.repeat) {
                tileMode = Shader.TileMode.REPEAT;
            }
        }
        Shader.TileMode tileMode2 = tileMode;
        R0();
        RadialGradient radialGradient = new RadialGradient(f11, f12, fD, iArr, fArr, tileMode2);
        radialGradient.setLocalMatrix(matrix);
        paint.setShader(radialGradient);
        paint.setAlpha(w(this.f14617d.f14653a.f14489d.floatValue()));
    }

    private g.b f0(g.p pVar, g.p pVar2, g.p pVar3, g.p pVar4) {
        float fE = pVar != null ? pVar.e(this) : 0.0f;
        float fI = pVar2 != null ? pVar2.i(this) : 0.0f;
        g.b bVarS = S();
        return new g.b(fE, fI, pVar3 != null ? pVar3.e(this) : bVarS.f14459c, pVar4 != null ? pVar4.i(this) : bVarS.f14460d);
    }

    private Path g0(g.k0 k0Var, boolean z11) {
        Path pathD0;
        Path pathJ;
        this.f14618e.push(this.f14617d);
        C0237h c0237h = new C0237h(this.f14617d);
        this.f14617d = c0237h;
        W0(c0237h, k0Var);
        if (!A() || !Y0()) {
            this.f14617d = this.f14618e.pop();
            return null;
        }
        if (k0Var instanceof g.e1) {
            if (!z11) {
                F("<use> elements inside a <clipPath> cannot reference another <use>", new Object[0]);
            }
            g.e1 e1Var = (g.e1) k0Var;
            g.n0 n0VarP = k0Var.f14556a.p(e1Var.f14510p);
            if (n0VarP == null) {
                F("Use reference '%s' not found", e1Var.f14510p);
                this.f14617d = this.f14618e.pop();
                return null;
            }
            if (!(n0VarP instanceof g.k0)) {
                this.f14617d = this.f14618e.pop();
                return null;
            }
            pathD0 = g0((g.k0) n0VarP, false);
            if (pathD0 == null) {
                return null;
            }
            if (e1Var.f14544h == null) {
                e1Var.f14544h = m(pathD0);
            }
            Matrix matrix = e1Var.f14551o;
            if (matrix != null) {
                pathD0.transform(matrix);
            }
        } else if (k0Var instanceof g.l) {
            g.l lVar = (g.l) k0Var;
            if (k0Var instanceof g.v) {
                pathD0 = new d(((g.v) k0Var).f14593o).b();
                if (k0Var.f14544h == null) {
                    k0Var.f14544h = m(pathD0);
                }
            } else {
                pathD0 = k0Var instanceof g.b0 ? c0((g.b0) k0Var) : k0Var instanceof g.d ? Y((g.d) k0Var) : k0Var instanceof g.i ? Z((g.i) k0Var) : k0Var instanceof g.z ? b0((g.z) k0Var) : null;
            }
            if (pathD0 == null) {
                return null;
            }
            if (lVar.f14544h == null) {
                lVar.f14544h = m(pathD0);
            }
            Matrix matrix2 = lVar.f14545n;
            if (matrix2 != null) {
                pathD0.transform(matrix2);
            }
            pathD0.setFillType(P());
        } else {
            if (!(k0Var instanceof g.w0)) {
                F("Invalid %s element found in clipPath definition", k0Var.o());
                return null;
            }
            g.w0 w0Var = (g.w0) k0Var;
            pathD0 = d0(w0Var);
            if (pathD0 == null) {
                return null;
            }
            Matrix matrix3 = w0Var.f14600s;
            if (matrix3 != null) {
                pathD0.transform(matrix3);
            }
            pathD0.setFillType(P());
        }
        if (this.f14617d.f14653a.Q != null && (pathJ = j(k0Var, k0Var.f14544h)) != null) {
            pathD0.op(pathJ, Path.Op.INTERSECT);
        }
        this.f14617d = this.f14618e.pop();
        return pathD0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void h(float f11, float f12, float f13, float f14, float f15, boolean z11, boolean z12, float f16, float f17, g.x xVar) {
        if (f11 == f16 && f12 == f17) {
            return;
        }
        if (f13 == 0.0f || f14 == 0.0f) {
            xVar.d(f16, f17);
            return;
        }
        float fAbs = Math.abs(f13);
        float fAbs2 = Math.abs(f14);
        double radians = Math.toRadians(((double) f15) % 360.0d);
        double dCos = Math.cos(radians);
        double dSin = Math.sin(radians);
        double d11 = ((double) (f11 - f16)) / 2.0d;
        double d12 = ((double) (f12 - f17)) / 2.0d;
        double d13 = (dCos * d11) + (dSin * d12);
        double d14 = ((-dSin) * d11) + (dCos * d12);
        double d15 = fAbs * fAbs;
        double d16 = fAbs2 * fAbs2;
        double d17 = d13 * d13;
        double d18 = d14 * d14;
        double d19 = (d17 / d15) + (d18 / d16);
        if (d19 > 0.99999d) {
            double dSqrt = Math.sqrt(d19) * 1.00001d;
            fAbs = (float) (((double) fAbs) * dSqrt);
            fAbs2 = (float) (dSqrt * ((double) fAbs2));
            d15 = fAbs * fAbs;
            d16 = fAbs2 * fAbs2;
        }
        double d21 = z11 == z12 ? -1.0d : 1.0d;
        double d22 = d15 * d16;
        double d23 = d15 * d18;
        double d24 = d16 * d17;
        double d25 = ((d22 - d23) - d24) / (d23 + d24);
        if (d25 < 0.0d) {
            d25 = 0.0d;
        }
        double dSqrt2 = d21 * Math.sqrt(d25);
        double d26 = fAbs;
        double d27 = fAbs2;
        double d28 = ((d26 * d14) / d27) * dSqrt2;
        double d29 = (-((d27 * d13) / d26)) * dSqrt2;
        double d31 = (((double) (f11 + f16)) / 2.0d) + ((dCos * d28) - (dSin * d29));
        double d32 = (((double) (f12 + f17)) / 2.0d) + (dSin * d28) + (dCos * d29);
        double d33 = (d13 - d28) / d26;
        double d34 = (d14 - d29) / d27;
        double d35 = ((-d13) - d28) / d26;
        double d36 = ((-d14) - d29) / d27;
        double d37 = (d33 * d33) + (d34 * d34);
        double dAcos = (d34 < 0.0d ? -1.0d : 1.0d) * Math.acos(d33 / Math.sqrt(d37));
        double dV = ((d33 * d36) - (d34 * d35) < 0.0d ? -1.0d : 1.0d) * v(((d33 * d35) + (d34 * d36)) / Math.sqrt(d37 * ((d35 * d35) + (d36 * d36))));
        if (!z12 && dV > 0.0d) {
            dV -= 6.283185307179586d;
        } else if (z12 && dV < 0.0d) {
            dV += 6.283185307179586d;
        }
        float[] fArrI = i(dAcos % 6.283185307179586d, dV % 6.283185307179586d);
        Matrix matrix = new Matrix();
        matrix.postScale(fAbs, fAbs2);
        matrix.postRotate(f15);
        matrix.postTranslate((float) d31, (float) d32);
        matrix.mapPoints(fArrI);
        fArrI[fArrI.length - 2] = f16;
        fArrI[fArrI.length - 1] = f17;
        for (int i11 = 0; i11 < fArrI.length; i11 += 6) {
            xVar.c(fArrI[i11], fArrI[i11 + 1], fArrI[i11 + 2], fArrI[i11 + 3], fArrI[i11 + 4], fArrI[i11 + 5]);
        }
    }

    private void h0() {
        this.f14619f.pop();
        this.f14620g.pop();
    }

    private static float[] i(double d11, double d12) {
        int iCeil = (int) Math.ceil((Math.abs(d12) * 2.0d) / 3.141592653589793d);
        double d13 = d12 / ((double) iCeil);
        double d14 = d13 / 2.0d;
        double dSin = (Math.sin(d14) * 1.3333333333333333d) / (Math.cos(d14) + 1.0d);
        float[] fArr = new float[iCeil * 6];
        int i11 = 0;
        int i12 = 0;
        while (i11 < iCeil) {
            double d15 = d11 + (((double) i11) * d13);
            double dCos = Math.cos(d15);
            double dSin2 = Math.sin(d15);
            float[] fArr2 = fArr;
            fArr2[i12] = (float) (dCos - (dSin * dSin2));
            fArr2[i12 + 1] = (float) (dSin2 + (dCos * dSin));
            double d16 = d15 + d13;
            double dCos2 = Math.cos(d16);
            double dSin3 = Math.sin(d16);
            fArr2[i12 + 2] = (float) ((dSin * dSin3) + dCos2);
            fArr2[i12 + 3] = (float) (dSin3 - (dSin * dCos2));
            int i13 = i12 + 5;
            fArr2[i12 + 4] = (float) dCos2;
            i12 += 6;
            fArr2[i13] = (float) dSin3;
            i11++;
            fArr = fArr2;
            iCeil = iCeil;
        }
        return fArr;
    }

    private void i0(g.j0 j0Var) {
        this.f14619f.push(j0Var);
        this.f14620g.push(this.f14614a.getMatrix());
    }

    private Path j(g.k0 k0Var, g.b bVar) {
        Path pathG0;
        g.n0 n0VarP = k0Var.f14556a.p(this.f14617d.f14653a.Q);
        if (n0VarP == null) {
            F("ClipPath reference '%s' not found", this.f14617d.f14653a.Q);
            return null;
        }
        g.e eVar = (g.e) n0VarP;
        this.f14618e.push(this.f14617d);
        this.f14617d = M(eVar);
        Boolean bool = eVar.f14485p;
        boolean z11 = bool == null || bool.booleanValue();
        Matrix matrix = new Matrix();
        if (!z11) {
            matrix.preTranslate(bVar.f14457a, bVar.f14458b);
            matrix.preScale(bVar.f14459c, bVar.f14460d);
        }
        Matrix matrix2 = eVar.f14551o;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
        Path path = new Path();
        for (g.n0 n0Var : eVar.f14524i) {
            if ((n0Var instanceof g.k0) && (pathG0 = g0((g.k0) n0Var, true)) != null) {
                path.op(pathG0, Path.Op.UNION);
            }
        }
        if (this.f14617d.f14653a.Q != null) {
            if (eVar.f14544h == null) {
                eVar.f14544h = m(path);
            }
            Path pathJ = j(eVar, eVar.f14544h);
            if (pathJ != null) {
                path.op(pathJ, Path.Op.INTERSECT);
            }
        }
        path.transform(matrix);
        this.f14617d = this.f14618e.pop();
        return path;
    }

    private void j0(g.k0 k0Var) {
        k0(k0Var, k0Var.f14544h);
    }

    private List<c> k(g.q qVar) {
        g.p pVar = qVar.f14567o;
        float fE = pVar != null ? pVar.e(this) : 0.0f;
        g.p pVar2 = qVar.f14568p;
        float fI = pVar2 != null ? pVar2.i(this) : 0.0f;
        g.p pVar3 = qVar.f14569q;
        float fE2 = pVar3 != null ? pVar3.e(this) : 0.0f;
        g.p pVar4 = qVar.f14570r;
        float fI2 = pVar4 != null ? pVar4.i(this) : 0.0f;
        ArrayList arrayList = new ArrayList(2);
        float f11 = fE2 - fE;
        float f12 = fI2 - fI;
        arrayList.add(new c(fE, fI, f11, f12));
        arrayList.add(new c(fE2, fI2, f11, f12));
        return arrayList;
    }

    private void k0(g.k0 k0Var, g.b bVar) {
        if (this.f14617d.f14653a.Y != null) {
            Paint paint = new Paint();
            PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
            paint.setXfermode(new PorterDuffXfermode(mode));
            this.f14614a.saveLayer(null, paint, 31);
            Paint paint2 = new Paint();
            paint2.setColorFilter(new ColorMatrixColorFilter(new ColorMatrix(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.2127f, 0.7151f, 0.0722f, 0.0f, 0.0f})));
            this.f14614a.saveLayer(null, paint2, 31);
            g.s sVar = (g.s) this.f14616c.p(this.f14617d.f14653a.Y);
            J0(sVar, k0Var, bVar);
            this.f14614a.restore();
            Paint paint3 = new Paint();
            paint3.setXfermode(new PorterDuffXfermode(mode));
            this.f14614a.saveLayer(null, paint3, 31);
            J0(sVar, k0Var, bVar);
            this.f14614a.restore();
            this.f14614a.restore();
        }
        R0();
    }

    private List<c> l(g.z zVar) {
        int length = zVar.f14609o.length;
        int i11 = 2;
        if (length < 2) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        float[] fArr = zVar.f14609o;
        c cVar = new c(fArr[0], fArr[1], 0.0f, 0.0f);
        float f11 = 0.0f;
        float f12 = 0.0f;
        while (i11 < length) {
            float[] fArr2 = zVar.f14609o;
            float f13 = fArr2[i11];
            float f14 = fArr2[i11 + 1];
            cVar.a(f13, f14);
            arrayList.add(cVar);
            i11 += 2;
            cVar = new c(f13, f14, f13 - cVar.f14634a, f14 - cVar.f14635b);
            f11 = f13;
            f12 = f14;
        }
        if (!(zVar instanceof g.a0)) {
            arrayList.add(cVar);
            return arrayList;
        }
        float[] fArr3 = zVar.f14609o;
        float f15 = fArr3[0];
        if (f11 != f15) {
            float f16 = fArr3[1];
            if (f12 != f16) {
                cVar.a(f15, f16);
                arrayList.add(cVar);
                c cVar2 = new c(f15, f16, f15 - cVar.f14634a, f16 - cVar.f14635b);
                cVar2.b((c) arrayList.get(0));
                arrayList.add(cVar2);
                arrayList.set(0, cVar2);
            }
        }
        return arrayList;
    }

    private void l0(g.n0 n0Var, j jVar) {
        float f11;
        float fI;
        float fE;
        g.e0.f fVarO;
        if (jVar.a((g.y0) n0Var)) {
            if (n0Var instanceof g.z0) {
                S0();
                L0((g.z0) n0Var);
                R0();
                return;
            }
            if (!(n0Var instanceof g.v0)) {
                if (n0Var instanceof g.u0) {
                    S0();
                    g.u0 u0Var = (g.u0) n0Var;
                    W0(this.f14617d, u0Var);
                    if (A()) {
                        r((g.k0) u0Var.d());
                        g.n0 n0VarP = n0Var.f14556a.p(u0Var.f14591o);
                        if (n0VarP == null || !(n0VarP instanceof g.y0)) {
                            F("Tref reference '%s' not found", u0Var.f14591o);
                        } else {
                            StringBuilder sb2 = new StringBuilder();
                            G((g.y0) n0VarP, sb2);
                            if (sb2.length() > 0) {
                                jVar.b(sb2.toString());
                            }
                        }
                    }
                    R0();
                    return;
                }
                return;
            }
            y("TSpan render", new Object[0]);
            S0();
            g.v0 v0Var = (g.v0) n0Var;
            W0(this.f14617d, v0Var);
            if (A()) {
                List<g.p> list = v0Var.f14453o;
                boolean z11 = list != null && list.size() > 0;
                boolean z12 = jVar instanceof f;
                float fI2 = 0.0f;
                if (z12) {
                    float fE2 = !z11 ? ((f) jVar).f14646b : v0Var.f14453o.get(0).e(this);
                    List<g.p> list2 = v0Var.f14454p;
                    fI = (list2 == null || list2.size() == 0) ? ((f) jVar).f14647c : v0Var.f14454p.get(0).i(this);
                    List<g.p> list3 = v0Var.f14455q;
                    fE = (list3 == null || list3.size() == 0) ? 0.0f : v0Var.f14455q.get(0).e(this);
                    List<g.p> list4 = v0Var.f14456r;
                    if (list4 != null && list4.size() != 0) {
                        fI2 = v0Var.f14456r.get(0).i(this);
                    }
                    f11 = fI2;
                    fI2 = fE2;
                } else {
                    f11 = 0.0f;
                    fI = 0.0f;
                    fE = 0.0f;
                }
                if (z11 && (fVarO = O()) != g.e0.f.Start) {
                    float fN = n(v0Var);
                    if (fVarO == g.e0.f.Middle) {
                        fN /= 2.0f;
                    }
                    fI2 -= fN;
                }
                r((g.k0) v0Var.d());
                if (z12) {
                    f fVar = (f) jVar;
                    fVar.f14646b = fI2 + fE;
                    fVar.f14647c = fI + f11;
                }
                boolean zM0 = m0();
                E(v0Var, jVar);
                if (zM0) {
                    j0(v0Var);
                }
            }
            R0();
        }
    }

    private g.b m(Path path) {
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        return new g.b(rectF.left, rectF.top, rectF.width(), rectF.height());
    }

    private boolean m0() {
        g.n0 n0VarP;
        if (!M0()) {
            return false;
        }
        this.f14614a.saveLayerAlpha(null, w(this.f14617d.f14653a.f14499m.floatValue()), 31);
        this.f14618e.push(this.f14617d);
        C0237h c0237h = new C0237h(this.f14617d);
        this.f14617d = c0237h;
        String str = c0237h.f14653a.Y;
        if (str != null && ((n0VarP = this.f14616c.p(str)) == null || !(n0VarP instanceof g.s))) {
            F("Mask reference '%s' not found", this.f14617d.f14653a.Y);
            this.f14617d.f14653a.Y = null;
        }
        return true;
    }

    private float n(g.y0 y0Var) {
        k kVar = new k(this, null);
        E(y0Var, kVar);
        return kVar.f14667b;
    }

    private c n0(c cVar, c cVar2, c cVar3) {
        float fD = D(cVar2.f14636c, cVar2.f14637d, cVar2.f14634a - cVar.f14634a, cVar2.f14635b - cVar.f14635b);
        if (fD == 0.0f) {
            fD = D(cVar2.f14636c, cVar2.f14637d, cVar3.f14634a - cVar2.f14634a, cVar3.f14635b - cVar2.f14635b);
        }
        if (fD > 0.0f || (fD == 0.0f && (cVar2.f14636c > 0.0f || cVar2.f14637d >= 0.0f))) {
            return cVar2;
        }
        cVar2.f14636c = -cVar2.f14636c;
        cVar2.f14637d = -cVar2.f14637d;
        return cVar2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0083, code lost:
    
        if (r12 != 8) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.graphics.Matrix o(com.caverock.androidsvg.g.b r10, com.caverock.androidsvg.g.b r11, com.caverock.androidsvg.e r12) {
        /*
            r9 = this;
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            if (r12 == 0) goto L9d
            com.caverock.androidsvg.e$a r1 = r12.a()
            if (r1 != 0) goto Lf
            goto L9d
        Lf:
            float r1 = r10.f14459c
            float r2 = r11.f14459c
            float r1 = r1 / r2
            float r2 = r10.f14460d
            float r3 = r11.f14460d
            float r2 = r2 / r3
            float r3 = r11.f14457a
            float r3 = -r3
            float r4 = r11.f14458b
            float r4 = -r4
            com.caverock.androidsvg.e r5 = com.caverock.androidsvg.e.f14429d
            boolean r5 = r12.equals(r5)
            if (r5 == 0) goto L35
            float r11 = r10.f14457a
            float r10 = r10.f14458b
            r0.preTranslate(r11, r10)
            r0.preScale(r1, r2)
            r0.preTranslate(r3, r4)
            return r0
        L35:
            com.caverock.androidsvg.e$b r5 = r12.b()
            com.caverock.androidsvg.e$b r6 = com.caverock.androidsvg.e.b.slice
            if (r5 != r6) goto L42
            float r1 = java.lang.Math.max(r1, r2)
            goto L46
        L42:
            float r1 = java.lang.Math.min(r1, r2)
        L46:
            float r2 = r10.f14459c
            float r2 = r2 / r1
            float r5 = r10.f14460d
            float r5 = r5 / r1
            int[] r6 = com.caverock.androidsvg.h.a.f14622a
            com.caverock.androidsvg.e$a r7 = r12.a()
            int r7 = r7.ordinal()
            r7 = r6[r7]
            r8 = 1073741824(0x40000000, float:2.0)
            switch(r7) {
                case 1: goto L63;
                case 2: goto L63;
                case 3: goto L63;
                case 4: goto L5e;
                case 5: goto L5e;
                case 6: goto L5e;
                default: goto L5d;
            }
        L5d:
            goto L68
        L5e:
            float r7 = r11.f14459c
            float r7 = r7 - r2
        L61:
            float r3 = r3 - r7
            goto L68
        L63:
            float r7 = r11.f14459c
            float r7 = r7 - r2
            float r7 = r7 / r8
            goto L61
        L68:
            com.caverock.androidsvg.e$a r12 = r12.a()
            int r12 = r12.ordinal()
            r12 = r6[r12]
            r2 = 2
            if (r12 == r2) goto L8b
            r2 = 3
            if (r12 == r2) goto L86
            r2 = 5
            if (r12 == r2) goto L8b
            r2 = 6
            if (r12 == r2) goto L86
            r2 = 7
            if (r12 == r2) goto L8b
            r2 = 8
            if (r12 == r2) goto L86
            goto L90
        L86:
            float r11 = r11.f14460d
            float r11 = r11 - r5
        L89:
            float r4 = r4 - r11
            goto L90
        L8b:
            float r11 = r11.f14460d
            float r11 = r11 - r5
            float r11 = r11 / r8
            goto L89
        L90:
            float r11 = r10.f14457a
            float r10 = r10.f14458b
            r0.preTranslate(r11, r10)
            r0.preScale(r1, r1)
            r0.preTranslate(r3, r4)
        L9d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.caverock.androidsvg.h.o(com.caverock.androidsvg.g$b, com.caverock.androidsvg.g$b, com.caverock.androidsvg.e):android.graphics.Matrix");
    }

    private void o0(g.d dVar) {
        y("Circle render", new Object[0]);
        g.p pVar = dVar.f14475q;
        if (pVar == null || pVar.k()) {
            return;
        }
        W0(this.f14617d, dVar);
        if (A() && Y0()) {
            Matrix matrix = dVar.f14545n;
            if (matrix != null) {
                this.f14614a.concat(matrix);
            }
            Path pathY = Y(dVar);
            U0(dVar);
            r(dVar);
            p(dVar);
            boolean zM0 = m0();
            if (this.f14617d.f14654b) {
                B(dVar, pathY);
            }
            if (this.f14617d.f14655c) {
                C(pathY);
            }
            if (zM0) {
                j0(dVar);
            }
        }
    }

    private void p(g.k0 k0Var) {
        q(k0Var, k0Var.f14544h);
    }

    private void p0(g.i iVar) {
        y("Ellipse render", new Object[0]);
        g.p pVar = iVar.f14532q;
        if (pVar == null || iVar.f14533r == null || pVar.k() || iVar.f14533r.k()) {
            return;
        }
        W0(this.f14617d, iVar);
        if (A() && Y0()) {
            Matrix matrix = iVar.f14545n;
            if (matrix != null) {
                this.f14614a.concat(matrix);
            }
            Path pathZ = Z(iVar);
            U0(iVar);
            r(iVar);
            p(iVar);
            boolean zM0 = m0();
            if (this.f14617d.f14654b) {
                B(iVar, pathZ);
            }
            if (this.f14617d.f14655c) {
                C(pathZ);
            }
            if (zM0) {
                j0(iVar);
            }
        }
    }

    private void q(g.k0 k0Var, g.b bVar) {
        Path pathJ;
        if (this.f14617d.f14653a.Q == null || (pathJ = j(k0Var, bVar)) == null) {
            return;
        }
        this.f14614a.clipPath(pathJ);
    }

    private void q0(g.m mVar) {
        y("Group render", new Object[0]);
        W0(this.f14617d, mVar);
        if (A()) {
            Matrix matrix = mVar.f14551o;
            if (matrix != null) {
                this.f14614a.concat(matrix);
            }
            p(mVar);
            boolean zM0 = m0();
            F0(mVar, true);
            if (zM0) {
                j0(mVar);
            }
            U0(mVar);
        }
    }

    private void r(g.k0 k0Var) {
        g.o0 o0Var = this.f14617d.f14653a.f14487b;
        if (o0Var instanceof g.u) {
            z(true, k0Var.f14544h, (g.u) o0Var);
        }
        g.o0 o0Var2 = this.f14617d.f14653a.f14491e;
        if (o0Var2 instanceof g.u) {
            z(false, k0Var.f14544h, (g.u) o0Var2);
        }
    }

    private void r0(g.o oVar) {
        g.p pVar;
        String str;
        y("Image render", new Object[0]);
        g.p pVar2 = oVar.f14561s;
        if (pVar2 == null || pVar2.k() || (pVar = oVar.f14562t) == null || pVar.k() || (str = oVar.f14558p) == null) {
            return;
        }
        com.caverock.androidsvg.e eVar = oVar.f14566o;
        if (eVar == null) {
            eVar = com.caverock.androidsvg.e.f14430e;
        }
        Bitmap bitmapS = s(str);
        if (bitmapS == null) {
            com.caverock.androidsvg.g.k();
            return;
        }
        g.b bVar = new g.b(0.0f, 0.0f, bitmapS.getWidth(), bitmapS.getHeight());
        W0(this.f14617d, oVar);
        if (A() && Y0()) {
            Matrix matrix = oVar.f14563u;
            if (matrix != null) {
                this.f14614a.concat(matrix);
            }
            g.p pVar3 = oVar.f14559q;
            float fE = pVar3 != null ? pVar3.e(this) : 0.0f;
            g.p pVar4 = oVar.f14560r;
            this.f14617d.f14658f = new g.b(fE, pVar4 != null ? pVar4.i(this) : 0.0f, oVar.f14561s.e(this), oVar.f14562t.e(this));
            if (!this.f14617d.f14653a.B.booleanValue()) {
                g.b bVar2 = this.f14617d.f14658f;
                O0(bVar2.f14457a, bVar2.f14458b, bVar2.f14459c, bVar2.f14460d);
            }
            oVar.f14544h = this.f14617d.f14658f;
            U0(oVar);
            p(oVar);
            boolean zM0 = m0();
            X0();
            this.f14614a.save();
            this.f14614a.concat(o(this.f14617d.f14658f, bVar, eVar));
            this.f14614a.drawBitmap(bitmapS, 0.0f, 0.0f, new Paint(this.f14617d.f14653a.W1 != g.e0.e.optimizeSpeed ? 2 : 0));
            this.f14614a.restore();
            if (zM0) {
                j0(oVar);
            }
        }
    }

    private Bitmap s(String str) {
        int iIndexOf;
        if (!str.startsWith("data:") || str.length() < 14 || (iIndexOf = str.indexOf(44)) < 12 || !";base64".equals(str.substring(iIndexOf - 7, iIndexOf))) {
            return null;
        }
        try {
            byte[] bArrDecode = Base64.decode(str.substring(iIndexOf + 1), 0);
            return BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
        } catch (Exception e11) {
            Log.e("SVGAndroidRenderer", "Could not decode bad Data URL", e11);
            return null;
        }
    }

    private void s0(g.q qVar) {
        y("Line render", new Object[0]);
        W0(this.f14617d, qVar);
        if (A() && Y0() && this.f14617d.f14655c) {
            Matrix matrix = qVar.f14545n;
            if (matrix != null) {
                this.f14614a.concat(matrix);
            }
            Path pathA0 = a0(qVar);
            U0(qVar);
            r(qVar);
            p(qVar);
            boolean zM0 = m0();
            C(pathA0);
            I0(qVar);
            if (zM0) {
                j0(qVar);
            }
        }
    }

    private Typeface t(String str, Integer num, g.e0.b bVar) {
        int i11;
        boolean z11 = bVar == g.e0.b.Italic;
        i11 = num.intValue() > 500 ? z11 ? 3 : 1 : z11 ? 2 : 0;
        str.getClass();
        switch (str) {
            case "sans-serif":
                return Typeface.create(Typeface.SANS_SERIF, i11);
            case "monospace":
                return Typeface.create(Typeface.MONOSPACE, i11);
            case "fantasy":
                return Typeface.create(Typeface.SANS_SERIF, i11);
            case "serif":
                return Typeface.create(Typeface.SERIF, i11);
            case "cursive":
                return Typeface.create(Typeface.SANS_SERIF, i11);
            default:
                return null;
        }
    }

    private void t0(g.v vVar) {
        y("Path render", new Object[0]);
        if (vVar.f14593o == null) {
            return;
        }
        W0(this.f14617d, vVar);
        if (A() && Y0()) {
            C0237h c0237h = this.f14617d;
            if (c0237h.f14655c || c0237h.f14654b) {
                Matrix matrix = vVar.f14545n;
                if (matrix != null) {
                    this.f14614a.concat(matrix);
                }
                Path pathB = new d(vVar.f14593o).b();
                if (vVar.f14544h == null) {
                    vVar.f14544h = m(pathB);
                }
                U0(vVar);
                r(vVar);
                p(vVar);
                boolean zM0 = m0();
                if (this.f14617d.f14654b) {
                    pathB.setFillType(U());
                    B(vVar, pathB);
                }
                if (this.f14617d.f14655c) {
                    C(pathB);
                }
                I0(vVar);
                if (zM0) {
                    j0(vVar);
                }
            }
        }
    }

    private void u(g.n0 n0Var) {
        Boolean bool;
        if ((n0Var instanceof g.l0) && (bool = ((g.l0) n0Var).f14547d) != null) {
            this.f14617d.f14660h = bool.booleanValue();
        }
    }

    private void u0(g.z zVar) {
        y("PolyLine render", new Object[0]);
        W0(this.f14617d, zVar);
        if (A() && Y0()) {
            C0237h c0237h = this.f14617d;
            if (c0237h.f14655c || c0237h.f14654b) {
                Matrix matrix = zVar.f14545n;
                if (matrix != null) {
                    this.f14614a.concat(matrix);
                }
                if (zVar.f14609o.length < 2) {
                    return;
                }
                Path pathB0 = b0(zVar);
                U0(zVar);
                pathB0.setFillType(U());
                r(zVar);
                p(zVar);
                boolean zM0 = m0();
                if (this.f14617d.f14654b) {
                    B(zVar, pathB0);
                }
                if (this.f14617d.f14655c) {
                    C(pathB0);
                }
                I0(zVar);
                if (zM0) {
                    j0(zVar);
                }
            }
        }
    }

    private static double v(double d11) {
        if (d11 < -1.0d) {
            return 3.141592653589793d;
        }
        if (d11 > 1.0d) {
            return 0.0d;
        }
        return Math.acos(d11);
    }

    private void v0(g.a0 a0Var) {
        y("Polygon render", new Object[0]);
        W0(this.f14617d, a0Var);
        if (A() && Y0()) {
            C0237h c0237h = this.f14617d;
            if (c0237h.f14655c || c0237h.f14654b) {
                Matrix matrix = a0Var.f14545n;
                if (matrix != null) {
                    this.f14614a.concat(matrix);
                }
                if (a0Var.f14609o.length < 2) {
                    return;
                }
                Path pathB0 = b0(a0Var);
                U0(a0Var);
                r(a0Var);
                p(a0Var);
                boolean zM0 = m0();
                if (this.f14617d.f14654b) {
                    B(a0Var, pathB0);
                }
                if (this.f14617d.f14655c) {
                    C(pathB0);
                }
                I0(a0Var);
                if (zM0) {
                    j0(a0Var);
                }
            }
        }
    }

    private static int w(float f11) {
        int i11 = (int) (f11 * 256.0f);
        if (i11 < 0) {
            return 0;
        }
        if (i11 > 255) {
            return 255;
        }
        return i11;
    }

    private void w0(g.b0 b0Var) {
        y("Rect render", new Object[0]);
        g.p pVar = b0Var.f14463q;
        if (pVar == null || b0Var.f14464r == null || pVar.k() || b0Var.f14464r.k()) {
            return;
        }
        W0(this.f14617d, b0Var);
        if (A() && Y0()) {
            Matrix matrix = b0Var.f14545n;
            if (matrix != null) {
                this.f14614a.concat(matrix);
            }
            Path pathC0 = c0(b0Var);
            U0(b0Var);
            r(b0Var);
            p(b0Var);
            boolean zM0 = m0();
            if (this.f14617d.f14654b) {
                B(b0Var, pathC0);
            }
            if (this.f14617d.f14655c) {
                C(pathC0);
            }
            if (zM0) {
                j0(b0Var);
            }
        }
    }

    private static int x(int i11, float f11) {
        int i12 = 255;
        int iRound = Math.round(((i11 >> 24) & 255) * f11);
        if (iRound < 0) {
            i12 = 0;
        } else if (iRound <= 255) {
            i12 = iRound;
        }
        return (i11 & 16777215) | (i12 << 24);
    }

    private void x0(g.f0 f0Var) {
        z0(f0Var, f0(f0Var.f14518q, f0Var.f14519r, f0Var.f14520s, f0Var.f14521t), f0Var.f14582p, f0Var.f14566o);
    }

    private void y0(g.f0 f0Var, g.b bVar) {
        z0(f0Var, bVar, f0Var.f14582p, f0Var.f14566o);
    }

    private void z(boolean z11, g.b bVar, g.u uVar) {
        g.n0 n0VarP = this.f14616c.p(uVar.f14589a);
        if (n0VarP == null) {
            F("%s reference '%s' not found", z11 ? "Fill" : "Stroke", uVar.f14589a);
            g.o0 o0Var = uVar.f14590b;
            if (o0Var != null) {
                P0(this.f14617d, z11, o0Var);
                return;
            } else if (z11) {
                this.f14617d.f14654b = false;
                return;
            } else {
                this.f14617d.f14655c = false;
                return;
            }
        }
        if (n0VarP instanceof g.m0) {
            X(z11, bVar, (g.m0) n0VarP);
        } else if (n0VarP instanceof g.q0) {
            e0(z11, bVar, (g.q0) n0VarP);
        } else if (n0VarP instanceof g.c0) {
            Q0(z11, (g.c0) n0VarP);
        }
    }

    private void z0(g.f0 f0Var, g.b bVar, g.b bVar2, com.caverock.androidsvg.e eVar) {
        y("Svg render", new Object[0]);
        if (bVar.f14459c == 0.0f || bVar.f14460d == 0.0f) {
            return;
        }
        if (eVar == null && (eVar = f0Var.f14566o) == null) {
            eVar = com.caverock.androidsvg.e.f14430e;
        }
        W0(this.f14617d, f0Var);
        if (A()) {
            C0237h c0237h = this.f14617d;
            c0237h.f14658f = bVar;
            if (!c0237h.f14653a.B.booleanValue()) {
                g.b bVar3 = this.f14617d.f14658f;
                O0(bVar3.f14457a, bVar3.f14458b, bVar3.f14459c, bVar3.f14460d);
            }
            q(f0Var, this.f14617d.f14658f);
            if (bVar2 != null) {
                this.f14614a.concat(o(this.f14617d.f14658f, bVar2, eVar));
                this.f14617d.f14659g = f0Var.f14582p;
            } else {
                Canvas canvas = this.f14614a;
                g.b bVar4 = this.f14617d.f14658f;
                canvas.translate(bVar4.f14457a, bVar4.f14458b);
            }
            boolean zM0 = m0();
            X0();
            F0(f0Var, true);
            if (zM0) {
                j0(f0Var);
            }
            U0(f0Var);
        }
    }

    void G0(com.caverock.androidsvg.g gVar, com.caverock.androidsvg.f fVar) {
        g.b bVar;
        com.caverock.androidsvg.e eVar;
        if (fVar == null) {
            throw new NullPointerException("renderOptions shouldn't be null");
        }
        this.f14616c = gVar;
        g.f0 f0VarM = gVar.m();
        if (f0VarM == null) {
            Z0("Nothing to render. Document is empty.", new Object[0]);
            return;
        }
        if (fVar.e()) {
            g.l0 l0VarJ = this.f14616c.j(fVar.f14443e);
            if (l0VarJ == null || !(l0VarJ instanceof g.f1)) {
                Log.w("SVGAndroidRenderer", String.format("View element with id \"%s\" not found.", fVar.f14443e));
                return;
            }
            g.f1 f1Var = (g.f1) l0VarJ;
            bVar = f1Var.f14582p;
            if (bVar == null) {
                Log.w("SVGAndroidRenderer", String.format("View element with id \"%s\" is missing a viewBox attribute.", fVar.f14443e));
                return;
            }
            eVar = f1Var.f14566o;
        } else {
            bVar = fVar.f() ? fVar.f14442d : f0VarM.f14582p;
            eVar = fVar.c() ? fVar.f14440b : f0VarM.f14566o;
        }
        if (fVar.b()) {
            gVar.a(fVar.f14439a);
        }
        if (fVar.d()) {
            b.q qVar = new b.q();
            this.f14621h = qVar;
            qVar.f14415a = gVar.j(fVar.f14441c);
        }
        N0();
        u(f0VarM);
        S0();
        g.b bVar2 = new g.b(fVar.f14444f);
        g.p pVar = f0VarM.f14520s;
        if (pVar != null) {
            bVar2.f14459c = pVar.d(this, bVar2.f14459c);
        }
        g.p pVar2 = f0VarM.f14521t;
        if (pVar2 != null) {
            bVar2.f14460d = pVar2.d(this, bVar2.f14460d);
        }
        z0(f0VarM, bVar2, bVar, eVar);
        R0();
        if (fVar.b()) {
            gVar.b();
        }
    }

    float Q() {
        return this.f14617d.f14656d.getTextSize();
    }

    float R() {
        return this.f14617d.f14656d.getTextSize() / 2.0f;
    }

    g.b S() {
        C0237h c0237h = this.f14617d;
        g.b bVar = c0237h.f14659g;
        return bVar != null ? bVar : c0237h.f14658f;
    }

    float T() {
        return this.f14615b;
    }

    /* JADX INFO: compiled from: SVGAndroidRenderer.java */
    private class k extends j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f14667b;

        private k() {
            super(h.this, null);
            this.f14667b = 0.0f;
        }

        @Override // com.caverock.androidsvg.h.j
        public void b(String str) {
            this.f14667b += h.this.f14617d.f14656d.measureText(str);
        }

        /* synthetic */ k(h hVar, a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.caverock.androidsvg.h$h, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SVGAndroidRenderer.java */
    private class C0237h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        g.e0 f14653a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f14654b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f14655c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Paint f14656d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Paint f14657e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        g.b f14658f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        g.b f14659g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f14660h;

        C0237h() {
            Paint paint = new Paint();
            this.f14656d = paint;
            paint.setFlags(193);
            this.f14656d.setHinting(0);
            this.f14656d.setStyle(Paint.Style.FILL);
            Paint paint2 = this.f14656d;
            Typeface typeface = Typeface.DEFAULT;
            paint2.setTypeface(typeface);
            Paint paint3 = new Paint();
            this.f14657e = paint3;
            paint3.setFlags(193);
            this.f14657e.setHinting(0);
            this.f14657e.setStyle(Paint.Style.STROKE);
            this.f14657e.setTypeface(typeface);
            this.f14653a = g.e0.a();
        }

        C0237h(C0237h c0237h) {
            this.f14654b = c0237h.f14654b;
            this.f14655c = c0237h.f14655c;
            this.f14656d = new Paint(c0237h.f14656d);
            this.f14657e = new Paint(c0237h.f14657e);
            g.b bVar = c0237h.f14658f;
            if (bVar != null) {
                this.f14658f = new g.b(bVar);
            }
            g.b bVar2 = c0237h.f14659g;
            if (bVar2 != null) {
                this.f14659g = new g.b(bVar2);
            }
            this.f14660h = c0237h.f14660h;
            try {
                this.f14653a = (g.e0) c0237h.f14653a.clone();
            } catch (CloneNotSupportedException e11) {
                Log.e("SVGAndroidRenderer", "Unexpected clone error", e11);
                this.f14653a = g.e0.a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void y(String str, Object... objArr) {
    }
}
