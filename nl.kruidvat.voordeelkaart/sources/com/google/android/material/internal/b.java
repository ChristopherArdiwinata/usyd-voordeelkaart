package com.google.android.material.internal;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import androidx.annotation.NonNull;
import com.adyen.threeds2.R;
import com.google.android.material.internal.StaticLayoutBuilderCompat;
import ns.a;

/* JADX INFO: compiled from: CollapsingTextHelper.java */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    private Typeface A;
    private Typeface B;
    private Typeface C;
    private Typeface D;
    private ns.a E;
    private ns.a F;
    private CharSequence H;
    private CharSequence I;
    private boolean J;
    private float L;
    private float M;
    private float N;
    private float O;
    private float P;
    private int Q;
    private int R;
    private int[] S;
    private boolean T;

    @NonNull
    private final TextPaint U;

    @NonNull
    private final TextPaint V;
    private TimeInterpolator W;
    private TimeInterpolator X;
    private float Y;
    private float Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f17861a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private float f17862a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f17863b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private ColorStateList f17864b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f17865c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private float f17866c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f17867d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private float f17868d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f17869e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private float f17870e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f17871f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private ColorStateList f17872f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final Rect f17873g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private float f17874g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    private final Rect f17875h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private float f17876h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Rect f17877i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private float f17878i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NonNull
    private final RectF f17879j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private StaticLayout f17880j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private float f17882k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private float f17884l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private float f17886m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private CharSequence f17888n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ColorStateList f17889o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ColorStateList f17891p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f17893q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f17895r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f17897s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f17899t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private t f17900t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f17901u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f17903v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f17905w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private boolean f17906w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Typeface f17907x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Typeface f17908y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Typeface f17909z;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f17881k = 16;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f17883l = 16;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f17885m = 15.0f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f17887n = 15.0f;
    private TextUtils.TruncateAt G = TextUtils.TruncateAt.END;
    private boolean K = true;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private int f17890o0 = 1;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f17892p0 = 1;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private float f17894q0 = 0.0f;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private float f17896r0 = 1.0f;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private int f17898s0 = StaticLayoutBuilderCompat.f17838o;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private int f17902u0 = -1;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private int f17904v0 = -1;

    /* JADX INFO: compiled from: CollapsingTextHelper.java */
    class a implements a.InterfaceC0863a {
        a() {
        }

        @Override // ns.a.InterfaceC0863a
        public void a(Typeface typeface) {
            b.this.Y(typeface);
        }
    }

    public b(View view) {
        this.f17861a = view;
        TextPaint textPaint = new TextPaint(129);
        this.U = textPaint;
        this.V = new TextPaint(textPaint);
        this.f17875h = new Rect();
        this.f17873g = new Rect();
        this.f17879j = new RectF();
        this.f17869e = e();
        L(view.getContext().getResources().getConfiguration());
    }

    private Layout.Alignment C() {
        int absoluteGravity = Gravity.getAbsoluteGravity(this.f17881k, this.J ? 1 : 0) & 7;
        return absoluteGravity != 1 ? absoluteGravity != 5 ? this.J ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL : this.J ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_CENTER;
    }

    private void D(@NonNull TextPaint textPaint) {
        textPaint.setTextSize(this.f17887n);
        textPaint.setTypeface(this.f17907x);
        textPaint.setLetterSpacing(this.f17874g0);
    }

    private void E(@NonNull TextPaint textPaint) {
        textPaint.setTextSize(this.f17885m);
        textPaint.setTypeface(this.A);
        textPaint.setLetterSpacing(this.f17876h0);
    }

    private void F(float f11) {
        if (this.f17865c) {
            this.f17879j.set(f11 < this.f17869e ? this.f17873g : this.f17875h);
            return;
        }
        this.f17879j.left = K(this.f17873g.left, this.f17875h.left, f11, this.W);
        this.f17879j.top = K(this.f17895r, this.f17897s, f11, this.W);
        this.f17879j.right = K(this.f17873g.right, this.f17875h.right, f11, this.W);
        this.f17879j.bottom = K(this.f17873g.bottom, this.f17875h.bottom, f11, this.W);
    }

    private static boolean G(float f11, float f12) {
        return Math.abs(f11 - f12) < 1.0E-5f;
    }

    private boolean H() {
        return this.f17861a.getLayoutDirection() == 1;
    }

    private boolean J(@NonNull CharSequence charSequence, boolean z11) {
        return (z11 ? m7.h.f49523d : m7.h.f49522c).isRtl(charSequence, 0, charSequence.length());
    }

    private static float K(float f11, float f12, float f13, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f13 = timeInterpolator.getInterpolation(f13);
        }
        return yr.b.a(f11, f12, f13);
    }

    private float M(TextPaint textPaint, CharSequence charSequence) {
        return textPaint.measureText(charSequence, 0, charSequence.length());
    }

    private static boolean P(@NonNull Rect rect, int i11, int i12, int i13, int i14) {
        return rect.left == i11 && rect.top == i12 && rect.right == i13 && rect.bottom == i14;
    }

    private void V(float f11) {
        this.f17884l0 = f11;
        this.f17861a.postInvalidateOnAnimation();
    }

    private boolean Z(Typeface typeface) {
        ns.a aVar = this.F;
        if (aVar != null) {
            aVar.c();
        }
        if (this.f17909z == typeface) {
            return false;
        }
        this.f17909z = typeface;
        Typeface typefaceB = ns.g.b(this.f17861a.getContext().getResources().getConfiguration(), typeface);
        this.f17908y = typefaceB;
        if (typefaceB == null) {
            typefaceB = this.f17909z;
        }
        this.f17907x = typefaceB;
        return true;
    }

    private static int a(int i11, int i12, float f11) {
        float f12 = 1.0f - f11;
        return Color.argb(Math.round((Color.alpha(i11) * f12) + (Color.alpha(i12) * f11)), Math.round((Color.red(i11) * f12) + (Color.red(i12) * f11)), Math.round((Color.green(i11) * f12) + (Color.green(i12) * f11)), Math.round((Color.blue(i11) * f12) + (Color.blue(i12) * f11)));
    }

    private void b(boolean z11) {
        float fM;
        i(1.0f, z11);
        if (this.I != null && this.f17880j0 != null) {
            this.f17888n0 = r0() ? TextUtils.ellipsize(this.I, this.U, this.f17880j0.getWidth(), this.G) : this.I;
        }
        CharSequence charSequence = this.f17888n0;
        if (charSequence != null) {
            this.f17882k0 = M(this.U, charSequence);
        } else {
            this.f17882k0 = 0.0f;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(this.f17883l, this.J ? 1 : 0);
        Rect rect = this.f17877i;
        if (rect == null) {
            rect = this.f17875h;
        }
        int i11 = absoluteGravity & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
        if (i11 == 48) {
            this.f17897s = rect.top;
        } else if (i11 != 80) {
            this.f17897s = rect.centerY() - ((this.U.descent() - this.U.ascent()) / 2.0f);
        } else {
            this.f17897s = rect.bottom + this.U.ascent();
        }
        int i12 = absoluteGravity & 8388615;
        if (i12 == 1) {
            this.f17901u = rect.centerX() - (this.f17882k0 / 2.0f);
        } else if (i12 != 5) {
            this.f17901u = rect.left;
        } else {
            this.f17901u = rect.right - this.f17882k0;
        }
        if (this.f17882k0 <= this.f17875h.width()) {
            float f11 = this.f17901u;
            float fMax = f11 + Math.max(0.0f, this.f17875h.left - f11);
            this.f17901u = fMax;
            this.f17901u = fMax + Math.min(0.0f, this.f17875h.right - (this.f17882k0 + fMax));
        }
        if (m() <= this.f17875h.height()) {
            float f12 = this.f17897s;
            float fMax2 = f12 + Math.max(0.0f, this.f17875h.top - f12);
            this.f17897s = fMax2;
            this.f17897s = fMax2 + Math.min(0.0f, this.f17875h.bottom - (q() + fMax2));
        }
        i(0.0f, z11);
        float height = this.f17880j0 != null ? r11.getHeight() : 0.0f;
        StaticLayout staticLayout = this.f17880j0;
        if (staticLayout == null || this.f17890o0 <= 1) {
            CharSequence charSequence2 = this.I;
            fM = charSequence2 != null ? M(this.U, charSequence2) : 0.0f;
        } else {
            fM = staticLayout.getWidth();
        }
        StaticLayout staticLayout2 = this.f17880j0;
        this.f17893q = staticLayout2 != null ? staticLayout2.getLineCount() : 0;
        int absoluteGravity2 = Gravity.getAbsoluteGravity(this.f17881k, this.J ? 1 : 0);
        int i13 = absoluteGravity2 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
        if (i13 == 48) {
            this.f17895r = this.f17873g.top;
        } else if (i13 != 80) {
            this.f17895r = this.f17873g.centerY() - (height / 2.0f);
        } else {
            this.f17895r = (this.f17873g.bottom - height) + (this.f17906w0 ? this.U.descent() : 0.0f);
        }
        int i14 = absoluteGravity2 & 8388615;
        if (i14 == 1) {
            this.f17899t = this.f17873g.centerX() - (fM / 2.0f);
        } else if (i14 != 5) {
            this.f17899t = this.f17873g.left;
        } else {
            this.f17899t = this.f17873g.right - fM;
        }
        k0(this.f17863b);
    }

    private void c() {
        g(this.f17863b);
    }

    private float d(float f11) {
        float f12 = this.f17869e;
        return f11 <= f12 ? yr.b.b(1.0f, 0.0f, this.f17867d, f12, f11) : yr.b.b(0.0f, 1.0f, f12, 1.0f, f11);
    }

    private float e() {
        float f11 = this.f17867d;
        return f11 + ((1.0f - f11) * 0.5f);
    }

    private boolean f(@NonNull CharSequence charSequence) {
        boolean zH = H();
        return this.K ? J(charSequence, zH) : zH;
    }

    private void f0(float f11) {
        this.f17886m0 = f11;
        this.f17861a.postInvalidateOnAnimation();
    }

    private void g(float f11) {
        float f12;
        F(f11);
        if (!this.f17865c) {
            this.f17903v = K(this.f17899t, this.f17901u, f11, this.W);
            this.f17905w = K(this.f17895r, this.f17897s, f11, this.W);
            k0(f11);
            f12 = f11;
        } else if (f11 < this.f17869e) {
            this.f17903v = this.f17899t;
            this.f17905w = this.f17895r;
            k0(0.0f);
            f12 = 0.0f;
        } else {
            this.f17903v = this.f17901u;
            this.f17905w = this.f17897s - Math.max(0, this.f17871f);
            k0(1.0f);
            f12 = 1.0f;
        }
        TimeInterpolator timeInterpolator = yr.b.f91154b;
        V(1.0f - K(0.0f, 1.0f, 1.0f - f11, timeInterpolator));
        f0(K(1.0f, 0.0f, f11, timeInterpolator));
        if (this.f17891p != this.f17889o) {
            this.U.setColor(a(v(), t(), f12));
        } else {
            this.U.setColor(t());
        }
        float f13 = this.f17874g0;
        float f14 = this.f17876h0;
        if (f13 != f14) {
            this.U.setLetterSpacing(K(f14, f13, f11, timeInterpolator));
        } else {
            this.U.setLetterSpacing(f13);
        }
        this.N = K(this.f17866c0, this.Y, f11, null);
        this.O = K(this.f17868d0, this.Z, f11, null);
        this.P = K(this.f17870e0, this.f17862a0, f11, null);
        int iA = a(u(this.f17872f0), u(this.f17864b0), f11);
        this.Q = iA;
        this.U.setShadowLayer(this.N, this.O, this.P, iA);
        if (this.f17865c) {
            this.U.setAlpha((int) (d(f11) * this.U.getAlpha()));
            if (Build.VERSION.SDK_INT >= 31) {
                TextPaint textPaint = this.U;
                textPaint.setShadowLayer(this.N, this.O, this.P, gs.a.a(this.Q, textPaint.getAlpha()));
            }
        }
        this.f17861a.postInvalidateOnAnimation();
    }

    private void h(float f11) {
        i(f11, false);
    }

    private void i(float f11, boolean z11) {
        Typeface typeface;
        float f12;
        float f13;
        if (this.H == null) {
            return;
        }
        float fWidth = this.f17875h.width();
        float fWidth2 = this.f17873g.width();
        if (G(f11, 1.0f)) {
            f12 = r0() ? this.f17887n : this.f17885m;
            f13 = r0() ? this.f17874g0 : this.f17876h0;
            this.L = r0() ? 1.0f : K(this.f17885m, this.f17887n, f11, this.X) / this.f17885m;
            if (!r0()) {
                fWidth = fWidth2;
            }
            typeface = this.f17907x;
            fWidth2 = fWidth;
        } else {
            float f14 = this.f17885m;
            float f15 = this.f17876h0;
            typeface = this.A;
            if (G(f11, 0.0f)) {
                this.L = 1.0f;
            } else {
                this.L = K(this.f17885m, this.f17887n, f11, this.X) / this.f17885m;
            }
            float f16 = this.f17887n / this.f17885m;
            float f17 = fWidth2 * f16;
            if (!z11 && !this.f17865c && f17 > fWidth && r0()) {
                fWidth2 = Math.min(fWidth / f16, fWidth2);
            }
            f12 = f14;
            f13 = f15;
        }
        int i11 = f11 < 0.5f ? this.f17890o0 : this.f17892p0;
        if (fWidth2 > 0.0f) {
            boolean z12 = this.M != f12;
            boolean z13 = this.f17878i0 != f13;
            boolean z14 = this.D != typeface;
            StaticLayout staticLayout = this.f17880j0;
            boolean z15 = z12 || z13 || (staticLayout != null && (fWidth2 > ((float) staticLayout.getWidth()) ? 1 : (fWidth2 == ((float) staticLayout.getWidth()) ? 0 : -1)) != 0) || z14 || (this.R != i11) || this.T;
            this.M = f12;
            this.f17878i0 = f13;
            this.D = typeface;
            this.T = false;
            this.R = i11;
            this.U.setLinearText(this.L != 1.0f);
            z = z15;
        }
        if (this.I == null || z) {
            this.U.setTextSize(this.M);
            this.U.setTypeface(this.D);
            this.U.setLetterSpacing(this.f17878i0);
            this.J = f(this.H);
            StaticLayout staticLayoutJ = j(q0() ? i11 : 1, this.U, this.H, fWidth2 * (r0() ? 1.0f : this.L), this.J);
            this.f17880j0 = staticLayoutJ;
            this.I = staticLayoutJ.getText();
        }
    }

    private boolean i0(Typeface typeface) {
        ns.a aVar = this.E;
        if (aVar != null) {
            aVar.c();
        }
        if (this.C == typeface) {
            return false;
        }
        this.C = typeface;
        Typeface typefaceB = ns.g.b(this.f17861a.getContext().getResources().getConfiguration(), typeface);
        this.B = typefaceB;
        if (typefaceB == null) {
            typefaceB = this.C;
        }
        this.A = typefaceB;
        return true;
    }

    private StaticLayout j(int i11, TextPaint textPaint, CharSequence charSequence, float f11, boolean z11) {
        StaticLayout staticLayoutA;
        try {
            staticLayoutA = StaticLayoutBuilderCompat.b(charSequence, textPaint, (int) f11).d(this.G).g(z11).c(i11 == 1 ? Layout.Alignment.ALIGN_NORMAL : C()).f(false).i(i11).h(this.f17894q0, this.f17896r0).e(this.f17898s0).j(this.f17900t0).a();
        } catch (StaticLayoutBuilderCompat.StaticLayoutBuilderCompatException e11) {
            Log.e("CollapsingTextHelper", e11.getCause().getMessage(), e11);
            staticLayoutA = null;
        }
        return (StaticLayout) n7.g.g(staticLayoutA);
    }

    private void k0(float f11) {
        h(f11);
        this.f17861a.postInvalidateOnAnimation();
    }

    private void l(@NonNull Canvas canvas, float f11, float f12) {
        int alpha = this.U.getAlpha();
        canvas.translate(f11, f12);
        if (!this.f17865c) {
            this.U.setAlpha((int) (this.f17886m0 * alpha));
            if (Build.VERSION.SDK_INT >= 31) {
                TextPaint textPaint = this.U;
                textPaint.setShadowLayer(this.N, this.O, this.P, gs.a.a(this.Q, textPaint.getAlpha()));
            }
            this.f17880j0.draw(canvas);
        }
        if (!this.f17865c) {
            this.U.setAlpha((int) (this.f17884l0 * alpha));
        }
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 31) {
            TextPaint textPaint2 = this.U;
            textPaint2.setShadowLayer(this.N, this.O, this.P, gs.a.a(this.Q, textPaint2.getAlpha()));
        }
        int lineBaseline = this.f17880j0.getLineBaseline(0);
        CharSequence charSequence = this.f17888n0;
        float f13 = lineBaseline;
        canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f13, this.U);
        if (i11 >= 31) {
            this.U.setShadowLayer(this.N, this.O, this.P, this.Q);
        }
        if (this.f17865c) {
            return;
        }
        String strTrim = this.f17888n0.toString().trim();
        if (strTrim.endsWith("…")) {
            strTrim = strTrim.substring(0, strTrim.length() - 1);
        }
        String str = strTrim;
        this.U.setAlpha(alpha);
        canvas.drawText(str, 0, Math.min(this.f17880j0.getLineEnd(0), str.length()), 0.0f, f13, (Paint) this.U);
    }

    private boolean q0() {
        if (this.f17890o0 > 1 || this.f17892p0 > 1) {
            return !this.J || this.f17865c;
        }
        return false;
    }

    private float r(int i11, int i12) {
        return (i12 == 17 || (i12 & 7) == 1) ? (i11 / 2.0f) - (this.f17882k0 / 2.0f) : ((i12 & 8388613) == 8388613 || (i12 & 5) == 5) ? this.J ? this.f17875h.left : this.f17875h.right - this.f17882k0 : this.J ? this.f17875h.right - this.f17882k0 : this.f17875h.left;
    }

    private boolean r0() {
        return this.f17892p0 == 1;
    }

    private float s(@NonNull RectF rectF, int i11, int i12) {
        return (i12 == 17 || (i12 & 7) == 1) ? (i11 / 2.0f) + (this.f17882k0 / 2.0f) : ((i12 & 8388613) == 8388613 || (i12 & 5) == 5) ? this.J ? rectF.left + this.f17882k0 : this.f17875h.right : this.J ? this.f17875h.right : rectF.left + this.f17882k0;
    }

    private int u(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.S;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    private int v() {
        return u(this.f17889o);
    }

    public float A() {
        E(this.V);
        return -this.V.ascent();
    }

    public float B() {
        return this.f17863b;
    }

    public final boolean I() {
        ColorStateList colorStateList = this.f17891p;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f17889o;
        return colorStateList2 != null && colorStateList2.isStateful();
    }

    public void L(@NonNull Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            Typeface typeface = this.f17909z;
            if (typeface != null) {
                this.f17908y = ns.g.b(configuration, typeface);
            }
            Typeface typeface2 = this.C;
            if (typeface2 != null) {
                this.B = ns.g.b(configuration, typeface2);
            }
            Typeface typeface3 = this.f17908y;
            if (typeface3 == null) {
                typeface3 = this.f17909z;
            }
            this.f17907x = typeface3;
            Typeface typeface4 = this.B;
            if (typeface4 == null) {
                typeface4 = this.C;
            }
            this.A = typeface4;
            O(true);
        }
    }

    public void N() {
        O(false);
    }

    public void O(boolean z11) {
        if ((this.f17861a.getHeight() <= 0 || this.f17861a.getWidth() <= 0) && !z11) {
            return;
        }
        b(z11);
        c();
    }

    public void Q(ColorStateList colorStateList) {
        if (this.f17891p == colorStateList && this.f17889o == colorStateList) {
            return;
        }
        this.f17891p = colorStateList;
        this.f17889o = colorStateList;
        N();
    }

    public void R(int i11, int i12, int i13, int i14) {
        if (P(this.f17875h, i11, i12, i13, i14)) {
            return;
        }
        this.f17875h.set(i11, i12, i13, i14);
        this.T = true;
    }

    public void S(@NonNull Rect rect) {
        R(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void T(int i11) {
        if (i11 != this.f17892p0) {
            this.f17892p0 = i11;
            N();
        }
    }

    public void U(int i11) {
        ns.d dVar = new ns.d(this.f17861a.getContext(), i11);
        if (dVar.j() != null) {
            this.f17891p = dVar.j();
        }
        if (dVar.k() != 0.0f) {
            this.f17887n = dVar.k();
        }
        ColorStateList colorStateList = dVar.f55200c;
        if (colorStateList != null) {
            this.f17864b0 = colorStateList;
        }
        this.Z = dVar.f55206i;
        this.f17862a0 = dVar.f55207j;
        this.Y = dVar.f55208k;
        this.f17874g0 = dVar.f55210m;
        ns.a aVar = this.F;
        if (aVar != null) {
            aVar.c();
        }
        this.F = new ns.a(new a(), dVar.e());
        dVar.h(this.f17861a.getContext(), this.F);
        N();
    }

    public void W(ColorStateList colorStateList) {
        if (this.f17891p != colorStateList) {
            this.f17891p = colorStateList;
            N();
        }
    }

    public void X(int i11) {
        if (this.f17883l != i11) {
            this.f17883l = i11;
            N();
        }
    }

    public void Y(Typeface typeface) {
        if (Z(typeface)) {
            N();
        }
    }

    public void a0(int i11, int i12, int i13, int i14) {
        b0(i11, i12, i13, i14, true);
    }

    public void b0(int i11, int i12, int i13, int i14, boolean z11) {
        if (P(this.f17873g, i11, i12, i13, i14) && z11 == this.f17906w0) {
            return;
        }
        this.f17873g.set(i11, i12, i13, i14);
        this.T = true;
        this.f17906w0 = z11;
    }

    public void c0(@NonNull Rect rect) {
        a0(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void d0(float f11) {
        if (this.f17876h0 != f11) {
            this.f17876h0 = f11;
            N();
        }
    }

    public void e0(int i11) {
        if (i11 != this.f17890o0) {
            this.f17890o0 = i11;
            N();
        }
    }

    public void g0(int i11) {
        if (this.f17881k != i11) {
            this.f17881k = i11;
            N();
        }
    }

    public void h0(float f11) {
        if (this.f17885m != f11) {
            this.f17885m = f11;
            N();
        }
    }

    public void j0(float f11) {
        float fA = h7.a.a(f11, 0.0f, 1.0f);
        if (fA != this.f17863b) {
            this.f17863b = fA;
            c();
        }
    }

    public void k(@NonNull Canvas canvas) {
        int iSave = canvas.save();
        if (this.I == null || this.f17879j.width() <= 0.0f || this.f17879j.height() <= 0.0f) {
            return;
        }
        this.U.setTextSize(this.M);
        float f11 = this.f17903v;
        float f12 = this.f17905w;
        float f13 = this.L;
        if (f13 != 1.0f && !this.f17865c) {
            canvas.scale(f13, f13, f11, f12);
        }
        if (q0() && r0() && (!this.f17865c || this.f17863b > this.f17869e)) {
            l(canvas, this.f17903v - this.f17880j0.getLineStart(0), f12);
        } else {
            canvas.translate(f11, f12);
            this.f17880j0.draw(canvas);
        }
        canvas.restoreToCount(iSave);
    }

    public void l0(TimeInterpolator timeInterpolator) {
        this.W = timeInterpolator;
        N();
    }

    public float m() {
        D(this.V);
        return (-this.V.ascent()) + this.V.descent();
    }

    public final boolean m0(int[] iArr) {
        this.S = iArr;
        if (!I()) {
            return false;
        }
        N();
        return true;
    }

    public float n() {
        D(this.V);
        return -this.V.ascent();
    }

    public void n0(CharSequence charSequence) {
        if (charSequence == null || !TextUtils.equals(this.H, charSequence)) {
            this.H = charSequence;
            this.I = null;
            N();
        }
    }

    public void o(@NonNull RectF rectF, int i11, int i12) {
        this.J = f(this.H);
        rectF.left = Math.max(r(i11, i12), this.f17875h.left);
        rectF.top = this.f17875h.top;
        rectF.right = Math.min(s(rectF, i11, i12), this.f17875h.right);
        rectF.bottom = this.f17875h.top + q();
        if (this.f17880j0 == null || r0()) {
            return;
        }
        float lineWidth = this.f17880j0.getLineWidth(r4.getLineCount() - 1) * (this.f17887n / this.f17885m);
        if (this.J) {
            rectF.left = rectF.right - lineWidth;
        } else {
            rectF.right = rectF.left + lineWidth;
        }
    }

    public void o0(TimeInterpolator timeInterpolator) {
        this.X = timeInterpolator;
        N();
    }

    public ColorStateList p() {
        return this.f17891p;
    }

    public void p0(Typeface typeface) {
        boolean Z = Z(typeface);
        boolean zI0 = i0(typeface);
        if (Z || zI0) {
            N();
        }
    }

    public float q() {
        int i11 = this.f17902u0;
        return i11 != -1 ? i11 : n();
    }

    public void s0(int i11) {
        D(this.V);
        float f11 = i11;
        this.f17902u0 = j(this.f17892p0, this.V, this.H, f11 * (this.f17887n / this.f17885m), this.J).getHeight();
        E(this.V);
        this.f17904v0 = j(this.f17890o0, this.V, this.H, f11, this.J).getHeight();
    }

    public int t() {
        return u(this.f17891p);
    }

    public int w() {
        return this.f17893q;
    }

    public int x() {
        return this.f17890o0;
    }

    public float y() {
        E(this.V);
        return (-this.V.ascent()) + this.V.descent();
    }

    public float z() {
        int i11 = this.f17904v0;
        return i11 != -1 ? i11 : A();
    }
}
