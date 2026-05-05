package com.google.android.material.chip;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import com.google.android.material.internal.u;
import com.google.android.material.internal.w;
import com.google.android.material.internal.z;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import ns.c;
import ns.d;
import qs.h;
import xr.l;
import yr.i;

/* JADX INFO: compiled from: ChipDrawable.java */
/* JADX INFO: loaded from: classes4.dex */
public class a extends h implements Drawable.Callback, u.b {

    /* JADX INFO: renamed from: d3, reason: collision with root package name */
    private static final int[] f17480d3 = {R.attr.state_enabled};

    /* JADX INFO: renamed from: e3, reason: collision with root package name */
    private static final ShapeDrawable f17481e3 = new ShapeDrawable(new OvalShape());

    @NonNull
    private final Context A2;
    private final Paint B2;
    private final Paint C2;
    private final Paint.FontMetrics D2;
    private final RectF E2;
    private final PointF F2;
    private final Path G2;

    @NonNull
    private final u H2;
    private int I2;
    private int J2;
    private int K2;
    private int L2;
    private int M2;
    private int N2;
    private boolean O2;
    private int P2;
    private int Q2;
    private ColorFilter R2;
    private PorterDuffColorFilter S2;
    private ColorStateList T2;
    private PorterDuff.Mode U2;
    private int[] V2;
    private float W1;
    private boolean W2;
    private ColorStateList X1;
    private ColorStateList X2;
    private float Y1;

    @NonNull
    private WeakReference<InterfaceC0252a> Y2;
    private ColorStateList Z1;
    private TextUtils.TruncateAt Z2;

    /* JADX INFO: renamed from: a2, reason: collision with root package name */
    private CharSequence f17482a2;

    /* JADX INFO: renamed from: a3, reason: collision with root package name */
    private boolean f17483a3;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private boolean f17484b2;

    /* JADX INFO: renamed from: b3, reason: collision with root package name */
    private int f17485b3;

    /* JADX INFO: renamed from: c2, reason: collision with root package name */
    private Drawable f17486c2;

    /* JADX INFO: renamed from: c3, reason: collision with root package name */
    private boolean f17487c3;

    /* JADX INFO: renamed from: d2, reason: collision with root package name */
    private ColorStateList f17488d2;

    /* JADX INFO: renamed from: e2, reason: collision with root package name */
    private float f17489e2;

    /* JADX INFO: renamed from: f2, reason: collision with root package name */
    private boolean f17490f2;

    /* JADX INFO: renamed from: g2, reason: collision with root package name */
    private boolean f17491g2;

    /* JADX INFO: renamed from: h2, reason: collision with root package name */
    private Drawable f17492h2;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private Drawable f17493i2;

    /* JADX INFO: renamed from: j2, reason: collision with root package name */
    private ColorStateList f17494j2;

    /* JADX INFO: renamed from: k2, reason: collision with root package name */
    private float f17495k2;

    /* JADX INFO: renamed from: l2, reason: collision with root package name */
    private CharSequence f17496l2;

    /* JADX INFO: renamed from: m2, reason: collision with root package name */
    private boolean f17497m2;

    /* JADX INFO: renamed from: n2, reason: collision with root package name */
    private boolean f17498n2;

    /* JADX INFO: renamed from: o2, reason: collision with root package name */
    private Drawable f17499o2;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private ColorStateList f17500p2;

    /* JADX INFO: renamed from: q2, reason: collision with root package name */
    private i f17501q2;

    /* JADX INFO: renamed from: r2, reason: collision with root package name */
    private i f17502r2;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    private ColorStateList f17503s1;

    /* JADX INFO: renamed from: s2, reason: collision with root package name */
    private float f17504s2;

    /* JADX INFO: renamed from: t2, reason: collision with root package name */
    private float f17505t2;

    /* JADX INFO: renamed from: u2, reason: collision with root package name */
    private float f17506u2;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private float f17507v2;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    private float f17508w2;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private ColorStateList f17509x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private float f17510x2;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private float f17511y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private float f17512y2;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    private float f17513z2;

    /* JADX INFO: renamed from: com.google.android.material.chip.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ChipDrawable.java */
    public interface InterfaceC0252a {
        void a();
    }

    private a(@NonNull Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.W1 = -1.0f;
        this.B2 = new Paint(1);
        this.D2 = new Paint.FontMetrics();
        this.E2 = new RectF();
        this.F2 = new PointF();
        this.G2 = new Path();
        this.Q2 = 255;
        this.U2 = PorterDuff.Mode.SRC_IN;
        this.Y2 = new WeakReference<>(null);
        W(context);
        this.A2 = context;
        u uVar = new u(this);
        this.H2 = uVar;
        this.f17482a2 = "";
        uVar.f().density = context.getResources().getDisplayMetrics().density;
        this.C2 = null;
        int[] iArr = f17480d3;
        setState(iArr);
        E2(iArr);
        this.f17483a3 = true;
        f17481e3.setTint(-1);
    }

    private void C0(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        f7.a.m(drawable, f7.a.f(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.f17492h2) {
            if (drawable.isStateful()) {
                drawable.setState(o1());
            }
            drawable.setTintList(this.f17494j2);
            return;
        }
        Drawable drawable2 = this.f17486c2;
        if (drawable == drawable2 && this.f17490f2) {
            drawable2.setTintList(this.f17488d2);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    private void D0(@NonNull Rect rect, @NonNull RectF rectF) {
        rectF.setEmpty();
        if (h3() || g3()) {
            float f11 = this.f17504s2 + this.f17505t2;
            float fS1 = s1();
            if (f7.a.f(this) == 0) {
                float f12 = rect.left + f11;
                rectF.left = f12;
                rectF.right = f12 + fS1;
            } else {
                float f13 = rect.right - f11;
                rectF.right = f13;
                rectF.left = f13 - fS1;
            }
            float fR1 = r1();
            float fExactCenterY = rect.exactCenterY() - (fR1 / 2.0f);
            rectF.top = fExactCenterY;
            rectF.bottom = fExactCenterY + fR1;
        }
    }

    private ColorFilter D1() {
        ColorFilter colorFilter = this.R2;
        return colorFilter != null ? colorFilter : this.S2;
    }

    private void F0(@NonNull Rect rect, @NonNull RectF rectF) {
        rectF.set(rect);
        if (i3()) {
            float f11 = this.f17513z2 + this.f17512y2 + this.f17495k2 + this.f17510x2 + this.f17508w2;
            if (f7.a.f(this) == 0) {
                rectF.right = rect.right - f11;
            } else {
                rectF.left = rect.left + f11;
            }
        }
    }

    private static boolean F1(int[] iArr, int i11) {
        if (iArr == null) {
            return false;
        }
        for (int i12 : iArr) {
            if (i12 == i11) {
                return true;
            }
        }
        return false;
    }

    private void G0(@NonNull Rect rect, @NonNull RectF rectF) {
        rectF.setEmpty();
        if (i3()) {
            float f11 = this.f17513z2 + this.f17512y2;
            if (f7.a.f(this) == 0) {
                float f12 = rect.right - f11;
                rectF.right = f12;
                rectF.left = f12 - this.f17495k2;
            } else {
                float f13 = rect.left + f11;
                rectF.left = f13;
                rectF.right = f13 + this.f17495k2;
            }
            float fExactCenterY = rect.exactCenterY();
            float f14 = this.f17495k2;
            float f15 = fExactCenterY - (f14 / 2.0f);
            rectF.top = f15;
            rectF.bottom = f15 + f14;
        }
    }

    private void H0(@NonNull Rect rect, @NonNull RectF rectF) {
        rectF.setEmpty();
        if (i3()) {
            float f11 = this.f17513z2 + this.f17512y2 + this.f17495k2 + this.f17510x2 + this.f17508w2;
            if (f7.a.f(this) == 0) {
                float f12 = rect.right;
                rectF.right = f12;
                rectF.left = f12 - f11;
            } else {
                int i11 = rect.left;
                rectF.left = i11;
                rectF.right = i11 + f11;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    private void J0(@NonNull Rect rect, @NonNull RectF rectF) {
        rectF.setEmpty();
        if (this.f17482a2 != null) {
            float fE0 = this.f17504s2 + E0() + this.f17507v2;
            float fI0 = this.f17513z2 + I0() + this.f17508w2;
            if (f7.a.f(this) == 0) {
                rectF.left = rect.left + fE0;
                rectF.right = rect.right - fI0;
            } else {
                rectF.left = rect.left + fI0;
                rectF.right = rect.right - fE0;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    private static boolean J1(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    private float K0() {
        this.H2.f().getFontMetrics(this.D2);
        Paint.FontMetrics fontMetrics = this.D2;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    private static boolean K1(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    private static boolean L1(d dVar) {
        return (dVar == null || dVar.j() == null || !dVar.j().isStateful()) ? false : true;
    }

    private boolean M0() {
        return this.f17498n2 && this.f17499o2 != null && this.f17497m2;
    }

    private void M1(AttributeSet attributeSet, int i11, int i12) {
        TypedArray typedArrayI = w.i(this.A2, attributeSet, l.A0, i11, i12, new int[0]);
        this.f17487c3 = typedArrayI.hasValue(l.f88165l1);
        u2(c.a(this.A2, typedArrayI, l.Y0));
        Y1(c.a(this.A2, typedArrayI, l.L0));
        m2(typedArrayI.getDimension(l.T0, 0.0f));
        int i13 = l.M0;
        if (typedArrayI.hasValue(i13)) {
            a2(typedArrayI.getDimension(i13, 0.0f));
        }
        q2(c.a(this.A2, typedArrayI, l.W0));
        s2(typedArrayI.getDimension(l.X0, 0.0f));
        R2(c.a(this.A2, typedArrayI, l.f88155k1));
        W2(typedArrayI.getText(l.F0));
        d dVarF = c.f(this.A2, typedArrayI, l.B0);
        dVarF.o(typedArrayI.getDimension(l.C0, dVarF.k()));
        X2(dVarF);
        int i14 = typedArrayI.getInt(l.D0, 0);
        if (i14 == 1) {
            J2(TextUtils.TruncateAt.START);
        } else if (i14 == 2) {
            J2(TextUtils.TruncateAt.MIDDLE);
        } else if (i14 == 3) {
            J2(TextUtils.TruncateAt.END);
        }
        l2(typedArrayI.getBoolean(l.S0, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            l2(typedArrayI.getBoolean(l.P0, false));
        }
        e2(c.d(this.A2, typedArrayI, l.O0));
        int i15 = l.R0;
        if (typedArrayI.hasValue(i15)) {
            i2(c.a(this.A2, typedArrayI, i15));
        }
        g2(typedArrayI.getDimension(l.Q0, -1.0f));
        H2(typedArrayI.getBoolean(l.f88105f1, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            H2(typedArrayI.getBoolean(l.f88055a1, false));
        }
        v2(c.d(this.A2, typedArrayI, l.Z0));
        F2(c.a(this.A2, typedArrayI, l.f88095e1));
        A2(typedArrayI.getDimension(l.f88075c1, 0.0f));
        Q1(typedArrayI.getBoolean(l.G0, false));
        X1(typedArrayI.getBoolean(l.K0, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            X1(typedArrayI.getBoolean(l.I0, false));
        }
        S1(c.d(this.A2, typedArrayI, l.H0));
        int i16 = l.J0;
        if (typedArrayI.hasValue(i16)) {
            U1(c.a(this.A2, typedArrayI, i16));
        }
        U2(i.c(this.A2, typedArrayI, l.f88175m1));
        K2(i.c(this.A2, typedArrayI, l.f88125h1));
        o2(typedArrayI.getDimension(l.V0, 0.0f));
        O2(typedArrayI.getDimension(l.f88145j1, 0.0f));
        M2(typedArrayI.getDimension(l.f88135i1, 0.0f));
        c3(typedArrayI.getDimension(l.f88195o1, 0.0f));
        Z2(typedArrayI.getDimension(l.f88185n1, 0.0f));
        C2(typedArrayI.getDimension(l.f88085d1, 0.0f));
        x2(typedArrayI.getDimension(l.f88065b1, 0.0f));
        c2(typedArrayI.getDimension(l.N0, 0.0f));
        Q2(typedArrayI.getDimensionPixelSize(l.E0, Integer.MAX_VALUE));
        typedArrayI.recycle();
    }

    @NonNull
    public static a N0(@NonNull Context context, AttributeSet attributeSet, int i11, int i12) {
        a aVar = new a(context, attributeSet, i11, i12);
        aVar.M1(attributeSet, i11, i12);
        return aVar;
    }

    private void O0(@NonNull Canvas canvas, @NonNull Rect rect) {
        if (g3()) {
            D0(rect, this.E2);
            RectF rectF = this.E2;
            float f11 = rectF.left;
            float f12 = rectF.top;
            canvas.translate(f11, f12);
            this.f17499o2.setBounds(0, 0, (int) this.E2.width(), (int) this.E2.height());
            this.f17499o2.draw(canvas);
            canvas.translate(-f11, -f12);
        }
    }

    private boolean O1(@NonNull int[] iArr, @NonNull int[] iArr2) {
        boolean z11;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList = this.f17503s1;
        int iQ = q(colorStateList != null ? colorStateList.getColorForState(iArr, this.I2) : 0);
        boolean state = true;
        if (this.I2 != iQ) {
            this.I2 = iQ;
            zOnStateChange = true;
        }
        ColorStateList colorStateList2 = this.f17509x1;
        int iQ2 = q(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.J2) : 0);
        if (this.J2 != iQ2) {
            this.J2 = iQ2;
            zOnStateChange = true;
        }
        int i11 = gs.a.i(iQ, iQ2);
        if ((this.K2 != i11) | (D() == null)) {
            this.K2 = i11;
            i0(ColorStateList.valueOf(i11));
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.X1;
        int colorForState = colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.L2) : 0;
        if (this.L2 != colorForState) {
            this.L2 = colorForState;
            zOnStateChange = true;
        }
        int colorForState2 = (this.X2 == null || !os.a.b(iArr)) ? 0 : this.X2.getColorForState(iArr, this.M2);
        if (this.M2 != colorForState2) {
            this.M2 = colorForState2;
            if (this.W2) {
                zOnStateChange = true;
            }
        }
        int colorForState3 = (this.H2.e() == null || this.H2.e().j() == null) ? 0 : this.H2.e().j().getColorForState(iArr, this.N2);
        if (this.N2 != colorForState3) {
            this.N2 = colorForState3;
            zOnStateChange = true;
        }
        boolean z12 = F1(getState(), R.attr.state_checked) && this.f17497m2;
        if (this.O2 == z12 || this.f17499o2 == null) {
            z11 = false;
        } else {
            float fE0 = E0();
            this.O2 = z12;
            if (fE0 != E0()) {
                zOnStateChange = true;
                z11 = true;
            } else {
                z11 = false;
                zOnStateChange = true;
            }
        }
        ColorStateList colorStateList4 = this.T2;
        int colorForState4 = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.P2) : 0;
        if (this.P2 != colorForState4) {
            this.P2 = colorForState4;
            this.S2 = com.google.android.material.drawable.c.j(this, this.T2, this.U2);
        } else {
            state = zOnStateChange;
        }
        if (K1(this.f17486c2)) {
            state |= this.f17486c2.setState(iArr);
        }
        if (K1(this.f17499o2)) {
            state |= this.f17499o2.setState(iArr);
        }
        if (K1(this.f17492h2)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            state |= this.f17492h2.setState(iArr3);
        }
        if (K1(this.f17493i2)) {
            state |= this.f17493i2.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z11) {
            N1();
        }
        return state;
    }

    private void P0(@NonNull Canvas canvas, @NonNull Rect rect) {
        if (this.f17487c3) {
            return;
        }
        this.B2.setColor(this.J2);
        this.B2.setStyle(Paint.Style.FILL);
        this.B2.setColorFilter(D1());
        this.E2.set(rect);
        canvas.drawRoundRect(this.E2, a1(), a1(), this.B2);
    }

    private void Q0(@NonNull Canvas canvas, @NonNull Rect rect) {
        if (h3()) {
            D0(rect, this.E2);
            RectF rectF = this.E2;
            float f11 = rectF.left;
            float f12 = rectF.top;
            canvas.translate(f11, f12);
            this.f17486c2.setBounds(0, 0, (int) this.E2.width(), (int) this.E2.height());
            this.f17486c2.draw(canvas);
            canvas.translate(-f11, -f12);
        }
    }

    private void R0(@NonNull Canvas canvas, @NonNull Rect rect) {
        if (this.Y1 <= 0.0f || this.f17487c3) {
            return;
        }
        this.B2.setColor(this.L2);
        this.B2.setStyle(Paint.Style.STROKE);
        if (!this.f17487c3) {
            this.B2.setColorFilter(D1());
        }
        RectF rectF = this.E2;
        float f11 = rect.left;
        float f12 = this.Y1;
        rectF.set(f11 + (f12 / 2.0f), rect.top + (f12 / 2.0f), rect.right - (f12 / 2.0f), rect.bottom - (f12 / 2.0f));
        float f13 = this.W1 - (this.Y1 / 2.0f);
        canvas.drawRoundRect(this.E2, f13, f13, this.B2);
    }

    private void S0(@NonNull Canvas canvas, @NonNull Rect rect) {
        if (this.f17487c3) {
            return;
        }
        this.B2.setColor(this.I2);
        this.B2.setStyle(Paint.Style.FILL);
        this.E2.set(rect);
        canvas.drawRoundRect(this.E2, a1(), a1(), this.B2);
    }

    private void T0(@NonNull Canvas canvas, @NonNull Rect rect) {
        if (i3()) {
            G0(rect, this.E2);
            RectF rectF = this.E2;
            float f11 = rectF.left;
            float f12 = rectF.top;
            canvas.translate(f11, f12);
            this.f17492h2.setBounds(0, 0, (int) this.E2.width(), (int) this.E2.height());
            this.f17493i2.setBounds(this.f17492h2.getBounds());
            this.f17493i2.jumpToCurrentState();
            this.f17493i2.draw(canvas);
            canvas.translate(-f11, -f12);
        }
    }

    private void U0(@NonNull Canvas canvas, @NonNull Rect rect) {
        this.B2.setColor(this.M2);
        this.B2.setStyle(Paint.Style.FILL);
        this.E2.set(rect);
        if (!this.f17487c3) {
            canvas.drawRoundRect(this.E2, a1(), a1(), this.B2);
        } else {
            l(new RectF(rect), this.G2);
            super.u(canvas, this.B2, this.G2, z());
        }
    }

    private void V0(@NonNull Canvas canvas, @NonNull Rect rect) {
        Canvas canvas2;
        Paint paint = this.C2;
        if (paint != null) {
            paint.setColor(e7.c.k(-16777216, 127));
            canvas.drawRect(rect, this.C2);
            if (h3() || g3()) {
                D0(rect, this.E2);
                canvas.drawRect(this.E2, this.C2);
            }
            if (this.f17482a2 != null) {
                canvas2 = canvas;
                canvas2.drawLine(rect.left, rect.exactCenterY(), rect.right, rect.exactCenterY(), this.C2);
            } else {
                canvas2 = canvas;
            }
            if (i3()) {
                G0(rect, this.E2);
                canvas2.drawRect(this.E2, this.C2);
            }
            this.C2.setColor(e7.c.k(-65536, 127));
            F0(rect, this.E2);
            canvas2.drawRect(this.E2, this.C2);
            this.C2.setColor(e7.c.k(-16711936, 127));
            H0(rect, this.E2);
            canvas2.drawRect(this.E2, this.C2);
        }
    }

    private void W0(@NonNull Canvas canvas, @NonNull Rect rect) {
        if (this.f17482a2 != null) {
            Paint.Align alignL0 = L0(rect, this.F2);
            J0(rect, this.E2);
            if (this.H2.e() != null) {
                this.H2.f().drawableState = getState();
                this.H2.l(this.A2);
            }
            this.H2.f().setTextAlign(alignL0);
            int iSave = 0;
            boolean z11 = Math.round(this.H2.g(z1().toString())) > Math.round(this.E2.width());
            if (z11) {
                iSave = canvas.save();
                canvas.clipRect(this.E2);
            }
            CharSequence charSequenceEllipsize = this.f17482a2;
            if (z11 && this.Z2 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.H2.f(), this.E2.width(), this.Z2);
            }
            CharSequence charSequence = charSequenceEllipsize;
            int length = charSequence.length();
            PointF pointF = this.F2;
            canvas.drawText(charSequence, 0, length, pointF.x, pointF.y, this.H2.f());
            if (z11) {
                canvas.restoreToCount(iSave);
            }
        }
    }

    private boolean g3() {
        return this.f17498n2 && this.f17499o2 != null && this.O2;
    }

    private boolean h3() {
        return this.f17484b2 && this.f17486c2 != null;
    }

    private boolean i3() {
        return this.f17491g2 && this.f17492h2 != null;
    }

    private void j3(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    private void k3() {
        this.X2 = this.W2 ? os.a.a(this.Z1) : null;
    }

    private void l3() {
        this.f17493i2 = new RippleDrawable(os.a.a(x1()), this.f17492h2, f17481e3);
    }

    private float r1() {
        Drawable drawable = this.O2 ? this.f17499o2 : this.f17486c2;
        float fCeil = this.f17489e2;
        if (fCeil <= 0.0f && drawable != null) {
            fCeil = (float) Math.ceil(z.g(this.A2, 24));
            if (drawable.getIntrinsicHeight() <= fCeil) {
                return drawable.getIntrinsicHeight();
            }
        }
        return fCeil;
    }

    private float s1() {
        Drawable drawable = this.O2 ? this.f17499o2 : this.f17486c2;
        float f11 = this.f17489e2;
        return (f11 > 0.0f || drawable == null) ? f11 : drawable.getIntrinsicWidth();
    }

    private void u2(ColorStateList colorStateList) {
        if (this.f17503s1 != colorStateList) {
            this.f17503s1 = colorStateList;
            onStateChange(getState());
        }
    }

    public d A1() {
        return this.H2.e();
    }

    public void A2(float f11) {
        if (this.f17495k2 != f11) {
            this.f17495k2 = f11;
            invalidateSelf();
            if (i3()) {
                N1();
            }
        }
    }

    public float B1() {
        return this.f17508w2;
    }

    public void B2(int i11) {
        A2(this.A2.getResources().getDimension(i11));
    }

    public float C1() {
        return this.f17507v2;
    }

    public void C2(float f11) {
        if (this.f17510x2 != f11) {
            this.f17510x2 = f11;
            invalidateSelf();
            if (i3()) {
                N1();
            }
        }
    }

    public void D2(int i11) {
        C2(this.A2.getResources().getDimension(i11));
    }

    float E0() {
        if (h3() || g3()) {
            return this.f17505t2 + s1() + this.f17506u2;
        }
        return 0.0f;
    }

    public boolean E1() {
        return this.W2;
    }

    public boolean E2(@NonNull int[] iArr) {
        if (Arrays.equals(this.V2, iArr)) {
            return false;
        }
        this.V2 = iArr;
        if (i3()) {
            return O1(getState(), iArr);
        }
        return false;
    }

    public void F2(ColorStateList colorStateList) {
        if (this.f17494j2 != colorStateList) {
            this.f17494j2 = colorStateList;
            if (i3()) {
                this.f17492h2.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public boolean G1() {
        return this.f17497m2;
    }

    public void G2(int i11) {
        F2(i0.a.a(this.A2, i11));
    }

    public boolean H1() {
        return K1(this.f17492h2);
    }

    public void H2(boolean z11) {
        if (this.f17491g2 != z11) {
            boolean zI3 = i3();
            this.f17491g2 = z11;
            boolean zI32 = i3();
            if (zI3 != zI32) {
                if (zI32) {
                    C0(this.f17492h2);
                } else {
                    j3(this.f17492h2);
                }
                invalidateSelf();
                N1();
            }
        }
    }

    float I0() {
        if (i3()) {
            return this.f17510x2 + this.f17495k2 + this.f17512y2;
        }
        return 0.0f;
    }

    public boolean I1() {
        return this.f17491g2;
    }

    public void I2(InterfaceC0252a interfaceC0252a) {
        this.Y2 = new WeakReference<>(interfaceC0252a);
    }

    public void J2(TextUtils.TruncateAt truncateAt) {
        this.Z2 = truncateAt;
    }

    public void K2(i iVar) {
        this.f17502r2 = iVar;
    }

    @NonNull
    Paint.Align L0(@NonNull Rect rect, @NonNull PointF pointF) {
        pointF.set(0.0f, 0.0f);
        Paint.Align align = Paint.Align.LEFT;
        if (this.f17482a2 != null) {
            float fE0 = this.f17504s2 + E0() + this.f17507v2;
            if (f7.a.f(this) == 0) {
                pointF.x = rect.left + fE0;
            } else {
                pointF.x = rect.right - fE0;
                align = Paint.Align.RIGHT;
            }
            pointF.y = rect.centerY() - K0();
        }
        return align;
    }

    public void L2(int i11) {
        K2(i.d(this.A2, i11));
    }

    public void M2(float f11) {
        if (this.f17506u2 != f11) {
            float fE0 = E0();
            this.f17506u2 = f11;
            float fE02 = E0();
            invalidateSelf();
            if (fE0 != fE02) {
                N1();
            }
        }
    }

    protected void N1() {
        InterfaceC0252a interfaceC0252a = this.Y2.get();
        if (interfaceC0252a != null) {
            interfaceC0252a.a();
        }
    }

    public void N2(int i11) {
        M2(this.A2.getResources().getDimension(i11));
    }

    public void O2(float f11) {
        if (this.f17505t2 != f11) {
            float fE0 = E0();
            this.f17505t2 = f11;
            float fE02 = E0();
            invalidateSelf();
            if (fE0 != fE02) {
                N1();
            }
        }
    }

    boolean P1(boolean z11) {
        if (this.f17492h2 != null) {
            return E2(z11 ? new int[]{R.attr.state_pressed, R.attr.state_enabled} : f17480d3);
        }
        return false;
    }

    public void P2(int i11) {
        O2(this.A2.getResources().getDimension(i11));
    }

    public void Q1(boolean z11) {
        if (this.f17497m2 != z11) {
            this.f17497m2 = z11;
            float fE0 = E0();
            if (!z11 && this.O2) {
                this.O2 = false;
            }
            float fE02 = E0();
            invalidateSelf();
            if (fE0 != fE02) {
                N1();
            }
        }
    }

    public void Q2(int i11) {
        this.f17485b3 = i11;
    }

    public void R1(int i11) {
        Q1(this.A2.getResources().getBoolean(i11));
    }

    public void R2(ColorStateList colorStateList) {
        if (this.Z1 != colorStateList) {
            this.Z1 = colorStateList;
            k3();
            onStateChange(getState());
        }
    }

    public void S1(Drawable drawable) {
        if (this.f17499o2 != drawable) {
            float fE0 = E0();
            this.f17499o2 = drawable;
            float fE02 = E0();
            j3(this.f17499o2);
            C0(this.f17499o2);
            invalidateSelf();
            if (fE0 != fE02) {
                N1();
            }
        }
    }

    public void S2(int i11) {
        R2(i0.a.a(this.A2, i11));
    }

    public void T1(int i11) {
        S1(i0.a.b(this.A2, i11));
    }

    void T2(boolean z11) {
        this.f17483a3 = z11;
    }

    public void U1(ColorStateList colorStateList) {
        if (this.f17500p2 != colorStateList) {
            this.f17500p2 = colorStateList;
            if (M0()) {
                this.f17499o2.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void U2(i iVar) {
        this.f17501q2 = iVar;
    }

    public void V1(int i11) {
        U1(i0.a.a(this.A2, i11));
    }

    public void V2(int i11) {
        U2(i.d(this.A2, i11));
    }

    public void W1(int i11) {
        X1(this.A2.getResources().getBoolean(i11));
    }

    public void W2(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (TextUtils.equals(this.f17482a2, charSequence)) {
            return;
        }
        this.f17482a2 = charSequence;
        this.H2.k(true);
        invalidateSelf();
        N1();
    }

    public Drawable X0() {
        return this.f17499o2;
    }

    public void X1(boolean z11) {
        if (this.f17498n2 != z11) {
            boolean zG3 = g3();
            this.f17498n2 = z11;
            boolean zG32 = g3();
            if (zG3 != zG32) {
                if (zG32) {
                    C0(this.f17499o2);
                } else {
                    j3(this.f17499o2);
                }
                invalidateSelf();
                N1();
            }
        }
    }

    public void X2(d dVar) {
        this.H2.j(dVar, this.A2);
    }

    public ColorStateList Y0() {
        return this.f17500p2;
    }

    public void Y1(ColorStateList colorStateList) {
        if (this.f17509x1 != colorStateList) {
            this.f17509x1 = colorStateList;
            onStateChange(getState());
        }
    }

    public void Y2(int i11) {
        X2(new d(this.A2, i11));
    }

    public ColorStateList Z0() {
        return this.f17509x1;
    }

    public void Z1(int i11) {
        Y1(i0.a.a(this.A2, i11));
    }

    public void Z2(float f11) {
        if (this.f17508w2 != f11) {
            this.f17508w2 = f11;
            invalidateSelf();
            N1();
        }
    }

    @Override // com.google.android.material.internal.u.b
    public void a() {
        N1();
        invalidateSelf();
    }

    public float a1() {
        return this.f17487c3 ? P() : this.W1;
    }

    @Deprecated
    public void a2(float f11) {
        if (this.W1 != f11) {
            this.W1 = f11;
            setShapeAppearanceModel(K().x(f11));
        }
    }

    public void a3(int i11) {
        Z2(this.A2.getResources().getDimension(i11));
    }

    public float b1() {
        return this.f17513z2;
    }

    @Deprecated
    public void b2(int i11) {
        a2(this.A2.getResources().getDimension(i11));
    }

    public void b3(float f11) {
        d dVarA1 = A1();
        if (dVarA1 != null) {
            dVarA1.o(f11);
            this.H2.f().setTextSize(f11);
            a();
        }
    }

    public Drawable c1() {
        Drawable drawable = this.f17486c2;
        if (drawable != null) {
            return f7.a.q(drawable);
        }
        return null;
    }

    public void c2(float f11) {
        if (this.f17513z2 != f11) {
            this.f17513z2 = f11;
            invalidateSelf();
            N1();
        }
    }

    public void c3(float f11) {
        if (this.f17507v2 != f11) {
            this.f17507v2 = f11;
            invalidateSelf();
            N1();
        }
    }

    public float d1() {
        return this.f17489e2;
    }

    public void d2(int i11) {
        c2(this.A2.getResources().getDimension(i11));
    }

    public void d3(int i11) {
        c3(this.A2.getResources().getDimension(i11));
    }

    @Override // qs.h, android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Canvas canvas2;
        int iA;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || getAlpha() == 0) {
            return;
        }
        int i11 = this.Q2;
        if (i11 < 255) {
            canvas2 = canvas;
            iA = as.a.a(canvas2, bounds.left, bounds.top, bounds.right, bounds.bottom, i11);
        } else {
            canvas2 = canvas;
            iA = 0;
        }
        S0(canvas2, bounds);
        P0(canvas2, bounds);
        if (this.f17487c3) {
            super.draw(canvas2);
        }
        R0(canvas2, bounds);
        U0(canvas2, bounds);
        Q0(canvas2, bounds);
        O0(canvas2, bounds);
        if (this.f17483a3) {
            W0(canvas2, bounds);
        }
        T0(canvas2, bounds);
        V0(canvas2, bounds);
        if (this.Q2 < 255) {
            canvas2.restoreToCount(iA);
        }
    }

    public ColorStateList e1() {
        return this.f17488d2;
    }

    public void e2(Drawable drawable) {
        Drawable drawableC1 = c1();
        if (drawableC1 != drawable) {
            float fE0 = E0();
            this.f17486c2 = drawable != null ? f7.a.r(drawable).mutate() : null;
            float fE02 = E0();
            j3(drawableC1);
            if (h3()) {
                C0(this.f17486c2);
            }
            invalidateSelf();
            if (fE0 != fE02) {
                N1();
            }
        }
    }

    public void e3(boolean z11) {
        if (this.W2 != z11) {
            this.W2 = z11;
            k3();
            onStateChange(getState());
        }
    }

    public float f1() {
        return this.f17511y1;
    }

    public void f2(int i11) {
        e2(i0.a.b(this.A2, i11));
    }

    boolean f3() {
        return this.f17483a3;
    }

    public float g1() {
        return this.f17504s2;
    }

    public void g2(float f11) {
        if (this.f17489e2 != f11) {
            float fE0 = E0();
            this.f17489e2 = f11;
            float fE02 = E0();
            invalidateSelf();
            if (fE0 != fE02) {
                N1();
            }
        }
    }

    @Override // qs.h, android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.Q2;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.R2;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.f17511y1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.min(Math.round(this.f17504s2 + E0() + this.f17507v2 + this.H2.g(z1().toString()) + this.f17508w2 + I0() + this.f17513z2), this.f17485b3);
    }

    @Override // qs.h, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // qs.h, android.graphics.drawable.Drawable
    public void getOutline(@NonNull Outline outline) {
        Outline outline2;
        if (this.f17487c3) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline2 = outline;
            outline2.setRoundRect(0, 0, getIntrinsicWidth(), getIntrinsicHeight(), this.W1);
        } else {
            outline.setRoundRect(bounds, this.W1);
            outline2 = outline;
        }
        outline2.setAlpha(getAlpha() / 255.0f);
    }

    public ColorStateList h1() {
        return this.X1;
    }

    public void h2(int i11) {
        g2(this.A2.getResources().getDimension(i11));
    }

    public float i1() {
        return this.Y1;
    }

    public void i2(ColorStateList colorStateList) {
        this.f17490f2 = true;
        if (this.f17488d2 != colorStateList) {
            this.f17488d2 = colorStateList;
            if (h3()) {
                this.f17486c2.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@NonNull Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // qs.h, android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (J1(this.f17503s1) || J1(this.f17509x1) || J1(this.X1)) {
            return true;
        }
        return (this.W2 && J1(this.X2)) || L1(this.H2.e()) || M0() || K1(this.f17486c2) || K1(this.f17499o2) || J1(this.T2);
    }

    public Drawable j1() {
        Drawable drawable = this.f17492h2;
        if (drawable != null) {
            return f7.a.q(drawable);
        }
        return null;
    }

    public void j2(int i11) {
        i2(i0.a.a(this.A2, i11));
    }

    public CharSequence k1() {
        return this.f17496l2;
    }

    public void k2(int i11) {
        l2(this.A2.getResources().getBoolean(i11));
    }

    public float l1() {
        return this.f17512y2;
    }

    public void l2(boolean z11) {
        if (this.f17484b2 != z11) {
            boolean zH3 = h3();
            this.f17484b2 = z11;
            boolean zH32 = h3();
            if (zH3 != zH32) {
                if (zH32) {
                    C0(this.f17486c2);
                } else {
                    j3(this.f17486c2);
                }
                invalidateSelf();
                N1();
            }
        }
    }

    public float m1() {
        return this.f17495k2;
    }

    public void m2(float f11) {
        if (this.f17511y1 != f11) {
            this.f17511y1 = f11;
            invalidateSelf();
            N1();
        }
    }

    public float n1() {
        return this.f17510x2;
    }

    public void n2(int i11) {
        m2(this.A2.getResources().getDimension(i11));
    }

    @NonNull
    public int[] o1() {
        return this.V2;
    }

    public void o2(float f11) {
        if (this.f17504s2 != f11) {
            this.f17504s2 = f11;
            invalidateSelf();
            N1();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i11) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i11);
        if (h3()) {
            zOnLayoutDirectionChanged |= f7.a.m(this.f17486c2, i11);
        }
        if (g3()) {
            zOnLayoutDirectionChanged |= f7.a.m(this.f17499o2, i11);
        }
        if (i3()) {
            zOnLayoutDirectionChanged |= f7.a.m(this.f17492h2, i11);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i11) {
        boolean zOnLevelChange = super.onLevelChange(i11);
        if (h3()) {
            zOnLevelChange |= this.f17486c2.setLevel(i11);
        }
        if (g3()) {
            zOnLevelChange |= this.f17499o2.setLevel(i11);
        }
        if (i3()) {
            zOnLevelChange |= this.f17492h2.setLevel(i11);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // qs.h, android.graphics.drawable.Drawable, com.google.android.material.internal.u.b
    public boolean onStateChange(@NonNull int[] iArr) {
        if (this.f17487c3) {
            super.onStateChange(iArr);
        }
        return O1(iArr, o1());
    }

    public ColorStateList p1() {
        return this.f17494j2;
    }

    public void p2(int i11) {
        o2(this.A2.getResources().getDimension(i11));
    }

    public void q1(@NonNull RectF rectF) {
        H0(getBounds(), rectF);
    }

    public void q2(ColorStateList colorStateList) {
        if (this.X1 != colorStateList) {
            this.X1 = colorStateList;
            if (this.f17487c3) {
                u0(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void r2(int i11) {
        q2(i0.a.a(this.A2, i11));
    }

    public void s2(float f11) {
        if (this.Y1 != f11) {
            this.Y1 = f11;
            this.B2.setStrokeWidth(f11);
            if (this.f17487c3) {
                super.v0(f11);
            }
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j11) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j11);
        }
    }

    @Override // qs.h, android.graphics.drawable.Drawable
    public void setAlpha(int i11) {
        if (this.Q2 != i11) {
            this.Q2 = i11;
            invalidateSelf();
        }
    }

    @Override // qs.h, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.R2 != colorFilter) {
            this.R2 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // qs.h, android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        if (this.T2 != colorStateList) {
            this.T2 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // qs.h, android.graphics.drawable.Drawable
    public void setTintMode(@NonNull PorterDuff.Mode mode) {
        if (this.U2 != mode) {
            this.U2 = mode;
            this.S2 = com.google.android.material.drawable.c.j(this, this.T2, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z11, boolean z12) {
        boolean visible = super.setVisible(z11, z12);
        if (h3()) {
            visible |= this.f17486c2.setVisible(z11, z12);
        }
        if (g3()) {
            visible |= this.f17499o2.setVisible(z11, z12);
        }
        if (i3()) {
            visible |= this.f17492h2.setVisible(z11, z12);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    public TextUtils.TruncateAt t1() {
        return this.Z2;
    }

    public void t2(int i11) {
        s2(this.A2.getResources().getDimension(i11));
    }

    public i u1() {
        return this.f17502r2;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public float v1() {
        return this.f17506u2;
    }

    public void v2(Drawable drawable) {
        Drawable drawableJ1 = j1();
        if (drawableJ1 != drawable) {
            float fI0 = I0();
            this.f17492h2 = drawable != null ? f7.a.r(drawable).mutate() : null;
            l3();
            float fI02 = I0();
            j3(drawableJ1);
            if (i3()) {
                C0(this.f17492h2);
            }
            invalidateSelf();
            if (fI0 != fI02) {
                N1();
            }
        }
    }

    public float w1() {
        return this.f17505t2;
    }

    public void w2(CharSequence charSequence) {
        if (this.f17496l2 != charSequence) {
            this.f17496l2 = m7.a.c().h(charSequence);
            invalidateSelf();
        }
    }

    public ColorStateList x1() {
        return this.Z1;
    }

    public void x2(float f11) {
        if (this.f17512y2 != f11) {
            this.f17512y2 = f11;
            invalidateSelf();
            if (i3()) {
                N1();
            }
        }
    }

    public i y1() {
        return this.f17501q2;
    }

    public void y2(int i11) {
        x2(this.A2.getResources().getDimension(i11));
    }

    public CharSequence z1() {
        return this.f17482a2;
    }

    public void z2(int i11) {
        v2(i0.a.b(this.A2, i11));
    }
}
