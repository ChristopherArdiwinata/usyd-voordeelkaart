package qs;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import androidx.annotation.NonNull;
import java.util.BitSet;
import qs.l;
import qs.m;
import qs.n;

/* JADX INFO: compiled from: MaterialShapeDrawable.java */
/* JADX INFO: loaded from: classes4.dex */
public class h extends Drawable implements o {
    private static final String X = "h";
    static final l Y = l.a().q(0, 0.0f).m();
    private static final Paint Z;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private static final e[] f63609d1;
    private PorterDuffColorFilter A;
    private int B;

    @NonNull
    private final RectF C;
    private boolean D;
    private boolean E;

    @NonNull
    private l F;
    private x7.j H;

    @NonNull
    x7.i[] L;
    private float[] M;
    private float[] N;
    private d Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l.c f63610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f63611b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n.g[] f63612c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final n.g[] f63613d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final BitSet f63614e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f63615f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f63616g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Matrix f63617h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Path f63618i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Path f63619j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final RectF f63620k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final RectF f63621l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Region f63622m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Region f63623n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Paint f63624o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Paint f63625p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ps.a f63626q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final m.b f63627r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final m f63628x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private PorterDuffColorFilter f63629y;

    /* JADX INFO: compiled from: MaterialShapeDrawable.java */
    class a implements l.c {
        a() {
        }

        @Override // qs.l.c
        @NonNull
        public qs.d a(@NonNull qs.d dVar) {
            return dVar instanceof j ? dVar : new qs.b(-h.this.M(), dVar);
        }
    }

    /* JADX INFO: compiled from: MaterialShapeDrawable.java */
    class b implements m.b {
        b() {
        }

        @Override // qs.m.b
        public void a(@NonNull n nVar, Matrix matrix, int i11) {
            h.this.f63614e.set(i11, nVar.e());
            h.this.f63612c[i11] = nVar.f(matrix);
        }

        @Override // qs.m.b
        public void b(@NonNull n nVar, Matrix matrix, int i11) {
            h.this.f63614e.set(i11 + 4, nVar.e());
            h.this.f63613d[i11] = nVar.f(matrix);
        }
    }

    /* JADX INFO: compiled from: MaterialShapeDrawable.java */
    public interface d {
        void a(float f11);
    }

    /* JADX INFO: compiled from: MaterialShapeDrawable.java */
    private static class e extends x7.f<h> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f63655b;

        e(int i11) {
            super("cornerSizeAtIndex" + i11);
            this.f63655b = i11;
        }

        @Override // x7.f
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(@NonNull h hVar) {
            if (hVar.M != null) {
                return hVar.M[this.f63655b];
            }
            return 0.0f;
        }

        @Override // x7.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(@NonNull h hVar, float f11) {
            if (hVar.M == null || hVar.M[this.f63655b] == f11) {
                return;
            }
            hVar.M[this.f63655b] = f11;
            if (hVar.Q != null) {
                hVar.Q.a(hVar.B());
            }
            hVar.invalidateSelf();
        }
    }

    static {
        int i11 = 0;
        Paint paint = new Paint(1);
        Z = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        f63609d1 = new e[4];
        while (true) {
            e[] eVarArr = f63609d1;
            if (i11 >= eVarArr.length) {
                return;
            }
            eVarArr[i11] = new e(i11);
            i11++;
        }
    }

    public h() {
        this(new l());
    }

    @NonNull
    private RectF A() {
        this.f63621l.set(z());
        float fM = M();
        this.f63621l.inset(fM, fM);
        return this.f63621l;
    }

    private boolean A0() {
        PorterDuffColorFilter porterDuffColorFilter = this.f63629y;
        PorterDuffColorFilter porterDuffColorFilter2 = this.A;
        c cVar = this.f63611b;
        this.f63629y = p(cVar.f63639h, cVar.f63640i, this.f63624o, true);
        c cVar2 = this.f63611b;
        this.A = p(cVar2.f63638g, cVar2.f63640i, this.f63625p, false);
        c cVar3 = this.f63611b;
        if (cVar3.f63653v) {
            this.f63626q.d(cVar3.f63639h.getColorForState(getState(), 0));
        }
        return (n7.b.a(porterDuffColorFilter, this.f63629y) && n7.b.a(porterDuffColorFilter2, this.A)) ? false : true;
    }

    private void B0() {
        float fS = S();
        this.f63611b.f63650s = (int) Math.ceil(0.75f * fS);
        this.f63611b.f63651t = (int) Math.ceil(fS * 0.25f);
        A0();
        X();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float M() {
        if (V()) {
            return this.f63625p.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    private boolean T() {
        c cVar = this.f63611b;
        int i11 = cVar.f63649r;
        if (i11 == 1 || cVar.f63650s <= 0) {
            return false;
        }
        return i11 == 2 || d0();
    }

    private boolean U() {
        Paint.Style style = this.f63611b.f63654w;
        return style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL;
    }

    private boolean V() {
        Paint.Style style = this.f63611b.f63654w;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f63625p.getStrokeWidth() > 0.0f;
    }

    private void X() {
        super.invalidateSelf();
    }

    private void a0(@NonNull Canvas canvas) {
        if (T()) {
            canvas.save();
            c0(canvas);
            if (!this.D) {
                s(canvas);
                canvas.restore();
                return;
            }
            int iWidth = (int) (this.C.width() - getBounds().width());
            int iHeight = (int) (this.C.height() - getBounds().height());
            if (iWidth < 0 || iHeight < 0) {
                throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((int) this.C.width()) + (this.f63611b.f63650s * 2) + iWidth, ((int) this.C.height()) + (this.f63611b.f63650s * 2) + iHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap);
            float f11 = (getBounds().left - this.f63611b.f63650s) - iWidth;
            float f12 = (getBounds().top - this.f63611b.f63650s) - iHeight;
            canvas2.translate(-f11, -f12);
            s(canvas2);
            canvas.drawBitmap(bitmapCreateBitmap, f11, f12, (Paint) null);
            bitmapCreateBitmap.recycle();
            canvas.restore();
        }
    }

    private static int b0(int i11, int i12) {
        return (i11 * (i12 + (i12 >>> 7))) >>> 8;
    }

    private void c0(@NonNull Canvas canvas) {
        canvas.translate(H(), I());
    }

    private PorterDuffColorFilter j(@NonNull Paint paint, boolean z11) {
        if (!z11) {
            return null;
        }
        int color = paint.getColor();
        int iQ = q(color);
        this.B = iQ;
        if (iQ != color) {
            return new PorterDuffColorFilter(iQ, PorterDuff.Mode.SRC_IN);
        }
        return null;
    }

    private void k(@NonNull RectF rectF, @NonNull Path path) {
        l(rectF, path);
        if (this.f63611b.f63642k != 1.0f) {
            this.f63617h.reset();
            Matrix matrix = this.f63617h;
            float f11 = this.f63611b.f63642k;
            matrix.setScale(f11, f11, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(this.f63617h);
        }
        path.computeBounds(this.C, true);
    }

    private float m(@NonNull RectF rectF, @NonNull l lVar, float[] fArr) {
        if (fArr == null) {
            if (lVar.v(rectF)) {
                return lVar.r().a(rectF);
            }
            return -1.0f;
        }
        if (ks.a.a(fArr) && lVar.u()) {
            return fArr[0];
        }
        return -1.0f;
    }

    private void n() {
        z0();
        this.f63628x.f(this.F, this.N, this.f63611b.f63643l, A(), null, this.f63619j);
    }

    @NonNull
    private PorterDuffColorFilter o(@NonNull ColorStateList colorStateList, @NonNull PorterDuff.Mode mode, boolean z11) {
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z11) {
            colorForState = q(colorForState);
        }
        this.B = colorForState;
        return new PorterDuffColorFilter(colorForState, mode);
    }

    @NonNull
    private PorterDuffColorFilter p(ColorStateList colorStateList, PorterDuff.Mode mode, @NonNull Paint paint, boolean z11) {
        return (colorStateList == null || mode == null) ? j(paint, z11) : o(colorStateList, mode, z11);
    }

    @NonNull
    public static h r(@NonNull Context context, float f11, ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(gs.a.c(context, xr.c.f87848k, h.class.getSimpleName()));
        }
        h hVar = new h();
        hVar.W(context);
        hVar.i0(colorStateList);
        hVar.h0(f11);
        return hVar;
    }

    private void s(@NonNull Canvas canvas) {
        if (this.f63614e.cardinality() > 0) {
            Log.w(X, "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        if (this.f63611b.f63651t != 0) {
            canvas.drawPath(this.f63618i, this.f63626q.c());
        }
        for (int i11 = 0; i11 < 4; i11++) {
            this.f63612c[i11].b(this.f63626q, this.f63611b.f63650s, canvas);
            this.f63613d[i11].b(this.f63626q, this.f63611b.f63650s, canvas);
        }
        if (this.D) {
            int iH = H();
            int I = I();
            canvas.translate(-iH, -I);
            canvas.drawPath(this.f63618i, Z);
            canvas.translate(iH, I);
        }
    }

    private void t(@NonNull Canvas canvas) {
        v(canvas, this.f63624o, this.f63618i, this.f63611b.f63632a, this.M, z());
    }

    private void v(@NonNull Canvas canvas, @NonNull Paint paint, @NonNull Path path, @NonNull l lVar, float[] fArr, @NonNull RectF rectF) {
        float fM = m(rectF, lVar, fArr);
        if (fM < 0.0f) {
            canvas.drawPath(path, paint);
        } else {
            float f11 = fM * this.f63611b.f63643l;
            canvas.drawRoundRect(rectF, f11, f11, paint);
        }
    }

    private boolean w0(int[] iArr) {
        boolean z11;
        int color;
        int colorForState;
        int color2;
        int colorForState2;
        if (this.f63611b.f63636e == null || color2 == (colorForState2 = this.f63611b.f63636e.getColorForState(iArr, (color2 = this.f63624o.getColor())))) {
            z11 = false;
        } else {
            this.f63624o.setColor(colorForState2);
            z11 = true;
        }
        if (this.f63611b.f63637f == null || color == (colorForState = this.f63611b.f63637f.getColorForState(iArr, (color = this.f63625p.getColor())))) {
            return z11;
        }
        this.f63625p.setColor(colorForState);
        return true;
    }

    private void x0(int[] iArr) {
        y0(iArr, false);
    }

    private void y0(int[] iArr, boolean z11) {
        RectF rectFZ = z();
        if (this.f63611b.f63633b == null || rectFZ.isEmpty()) {
            return;
        }
        boolean z12 = z11 | (this.H == null);
        if (this.M == null) {
            this.M = new float[4];
        }
        l lVarD = this.f63611b.f63633b.d(iArr);
        for (int i11 = 0; i11 < 4; i11++) {
            float fA = this.f63628x.h(i11, lVarD).a(rectFZ);
            if (z12) {
                this.M[i11] = fA;
            }
            x7.i iVar = this.L[i11];
            if (iVar != null) {
                iVar.t(fA);
                if (z12) {
                    this.L[i11].y();
                }
            }
        }
        if (z12) {
            invalidateSelf();
        }
    }

    private void z0() {
        this.F = K().z(this.f63610a);
        float[] fArr = this.M;
        if (fArr == null) {
            this.N = null;
            return;
        }
        if (this.N == null) {
            this.N = new float[fArr.length];
        }
        float fM = M();
        int i11 = 0;
        while (true) {
            float[] fArr2 = this.M;
            if (i11 >= fArr2.length) {
                return;
            }
            this.N[i11] = Math.max(0.0f, fArr2[i11] - fM);
            i11++;
        }
    }

    public float B() {
        float fA;
        float fA2;
        float[] fArr = this.M;
        if (fArr != null) {
            fA = (fArr[3] + fArr[2]) - fArr[1];
            fA2 = fArr[0];
        } else {
            RectF rectFZ = z();
            fA = (this.f63628x.h(3, K()).a(rectFZ) + this.f63628x.h(2, K()).a(rectFZ)) - this.f63628x.h(1, K()).a(rectFZ);
            fA2 = this.f63628x.h(0, K()).a(rectFZ);
        }
        return (fA - fA2) / 2.0f;
    }

    public float C() {
        return this.f63611b.f63647p;
    }

    public ColorStateList D() {
        return this.f63611b.f63636e;
    }

    public float E() {
        return this.f63611b.f63643l;
    }

    public float F() {
        return this.f63611b.f63646o;
    }

    public int G() {
        return this.B;
    }

    public int H() {
        return (int) (((double) this.f63611b.f63651t) * Math.sin(Math.toRadians(r0.f63652u)));
    }

    public int I() {
        return (int) (((double) this.f63611b.f63651t) * Math.cos(Math.toRadians(r0.f63652u)));
    }

    public int J() {
        return this.f63611b.f63650s;
    }

    @NonNull
    public l K() {
        return this.f63611b.f63632a;
    }

    public ColorStateList L() {
        return this.f63611b.f63637f;
    }

    public float N() {
        return this.f63611b.f63644m;
    }

    public ColorStateList O() {
        return this.f63611b.f63639h;
    }

    public float P() {
        float[] fArr = this.M;
        return fArr != null ? fArr[3] : this.f63611b.f63632a.r().a(z());
    }

    public float Q() {
        float[] fArr = this.M;
        return fArr != null ? fArr[0] : this.f63611b.f63632a.t().a(z());
    }

    public float R() {
        return this.f63611b.f63648q;
    }

    public float S() {
        return C() + R();
    }

    public void W(Context context) {
        this.f63611b.f63634c = new is.a(context);
        B0();
    }

    public boolean Y() {
        is.a aVar = this.f63611b.f63634c;
        return aVar != null && aVar.f();
    }

    public boolean Z() {
        if (this.f63611b.f63632a.v(z())) {
            return true;
        }
        float[] fArr = this.M;
        return fArr != null && ks.a.a(fArr) && this.f63611b.f63632a.u();
    }

    public boolean d0() {
        return (Z() || this.f63618i.isConvex() || Build.VERSION.SDK_INT >= 29) ? false : true;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        this.f63624o.setColorFilter(this.f63629y);
        int alpha = this.f63624o.getAlpha();
        this.f63624o.setAlpha(b0(alpha, this.f63611b.f63645n));
        this.f63625p.setColorFilter(this.A);
        this.f63625p.setStrokeWidth(this.f63611b.f63644m);
        int alpha2 = this.f63625p.getAlpha();
        this.f63625p.setAlpha(b0(alpha2, this.f63611b.f63645n));
        if (U()) {
            if (this.f63615f) {
                k(z(), this.f63618i);
                this.f63615f = false;
            }
            a0(canvas);
            t(canvas);
        }
        if (V()) {
            if (this.f63616g) {
                n();
                this.f63616g = false;
            }
            w(canvas);
        }
        this.f63624o.setAlpha(alpha);
        this.f63625p.setAlpha(alpha2);
    }

    public void e0(float f11) {
        setShapeAppearanceModel(this.f63611b.f63632a.x(f11));
    }

    public void f0(@NonNull qs.d dVar) {
        setShapeAppearanceModel(this.f63611b.f63632a.y(dVar));
    }

    public void g0(@NonNull x7.j jVar) {
        if (this.H == jVar) {
            return;
        }
        this.H = jVar;
        int i11 = 0;
        while (true) {
            x7.i[] iVarArr = this.L;
            if (i11 >= iVarArr.length) {
                y0(getState(), true);
                invalidateSelf();
                return;
            } else {
                if (iVarArr[i11] == null) {
                    iVarArr[i11] = new x7.i(this, f63609d1[i11]);
                }
                this.L[i11].x(new x7.j().f(jVar.a()).h(jVar.c()));
                i11++;
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f63611b.f63645n;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f63611b;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(@NonNull Outline outline) {
        if (this.f63611b.f63649r == 2) {
            return;
        }
        RectF rectFZ = z();
        if (rectFZ.isEmpty()) {
            return;
        }
        float fM = m(rectFZ, this.f63611b.f63632a, this.M);
        if (fM >= 0.0f) {
            outline.setRoundRect(getBounds(), fM * this.f63611b.f63643l);
            return;
        }
        if (this.f63615f) {
            k(rectFZ, this.f63618i);
            this.f63615f = false;
        }
        com.google.android.material.drawable.c.i(outline, this.f63618i);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(@NonNull Rect rect) {
        Rect rect2 = this.f63611b.f63641j;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        this.f63622m.set(getBounds());
        k(z(), this.f63618i);
        this.f63623n.setPath(this.f63618i, this.f63622m);
        this.f63622m.op(this.f63623n, Region.Op.DIFFERENCE);
        return this.f63622m;
    }

    public void h0(float f11) {
        c cVar = this.f63611b;
        if (cVar.f63647p != f11) {
            cVar.f63647p = f11;
            B0();
        }
    }

    public void i0(ColorStateList colorStateList) {
        c cVar = this.f63611b;
        if (cVar.f63636e != colorStateList) {
            cVar.f63636e = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.f63615f = true;
        this.f63616g = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.f63611b.f63639h;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f63611b.f63638g;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        ColorStateList colorStateList3 = this.f63611b.f63637f;
        if (colorStateList3 != null && colorStateList3.isStateful()) {
            return true;
        }
        ColorStateList colorStateList4 = this.f63611b.f63636e;
        if (colorStateList4 != null && colorStateList4.isStateful()) {
            return true;
        }
        q qVar = this.f63611b.f63633b;
        return qVar != null && qVar.f();
    }

    public void j0(float f11) {
        c cVar = this.f63611b;
        if (cVar.f63643l != f11) {
            cVar.f63643l = f11;
            this.f63615f = true;
            this.f63616g = true;
            invalidateSelf();
        }
    }

    public void k0(d dVar) {
        this.Q = dVar;
    }

    protected final void l(@NonNull RectF rectF, @NonNull Path path) {
        m mVar = this.f63628x;
        c cVar = this.f63611b;
        mVar.f(cVar.f63632a, this.M, cVar.f63643l, rectF, this.f63627r, path);
    }

    public void l0(int i11, int i12, int i13, int i14) {
        c cVar = this.f63611b;
        if (cVar.f63641j == null) {
            cVar.f63641j = new Rect();
        }
        this.f63611b.f63641j.set(i11, i12, i13, i14);
        invalidateSelf();
    }

    public void m0(Paint.Style style) {
        this.f63611b.f63654w = style;
        X();
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public Drawable mutate() {
        this.f63611b = new c(this.f63611b);
        return this;
    }

    public void n0(float f11) {
        c cVar = this.f63611b;
        if (cVar.f63646o != f11) {
            cVar.f63646o = f11;
            B0();
        }
    }

    public void o0(boolean z11) {
        this.D = z11;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.f63615f = true;
        this.f63616g = true;
        super.onBoundsChange(rect);
        if (this.f63611b.f63633b != null && !rect.isEmpty()) {
            y0(getState(), this.E);
        }
        this.E = rect.isEmpty();
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.u.b
    protected boolean onStateChange(int[] iArr) {
        if (this.f63611b.f63633b != null) {
            x0(iArr);
        }
        boolean z11 = w0(iArr) || A0();
        if (z11) {
            invalidateSelf();
        }
        return z11;
    }

    public void p0(int i11) {
        this.f63626q.d(i11);
        this.f63611b.f63653v = false;
        X();
    }

    protected int q(int i11) {
        float fS = S() + F();
        is.a aVar = this.f63611b.f63634c;
        return aVar != null ? aVar.c(i11, fS) : i11;
    }

    public void q0(int i11) {
        c cVar = this.f63611b;
        if (cVar.f63649r != i11) {
            cVar.f63649r = i11;
            X();
        }
    }

    public void r0(@NonNull q qVar) {
        c cVar = this.f63611b;
        if (cVar.f63633b != qVar) {
            cVar.f63633b = qVar;
            y0(getState(), true);
            invalidateSelf();
        }
    }

    public void s0(float f11, int i11) {
        v0(f11);
        u0(ColorStateList.valueOf(i11));
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i11) {
        c cVar = this.f63611b;
        if (cVar.f63645n != i11) {
            cVar.f63645n = i11;
            X();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f63611b.f63635d = colorFilter;
        X();
    }

    @Override // qs.o
    public void setShapeAppearanceModel(@NonNull l lVar) {
        c cVar = this.f63611b;
        cVar.f63632a = lVar;
        cVar.f63633b = null;
        this.M = null;
        this.N = null;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i11) {
        setTintList(ColorStateList.valueOf(i11));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f63611b.f63639h = colorStateList;
        A0();
        X();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        c cVar = this.f63611b;
        if (cVar.f63640i != mode) {
            cVar.f63640i = mode;
            A0();
            X();
        }
    }

    public void t0(float f11, ColorStateList colorStateList) {
        v0(f11);
        u0(colorStateList);
    }

    protected void u(@NonNull Canvas canvas, @NonNull Paint paint, @NonNull Path path, @NonNull RectF rectF) {
        v(canvas, paint, path, this.f63611b.f63632a, this.M, rectF);
    }

    public void u0(ColorStateList colorStateList) {
        c cVar = this.f63611b;
        if (cVar.f63637f != colorStateList) {
            cVar.f63637f = colorStateList;
            onStateChange(getState());
        }
    }

    public void v0(float f11) {
        this.f63611b.f63644m = f11;
        invalidateSelf();
    }

    protected void w(@NonNull Canvas canvas) {
        v(canvas, this.f63625p, this.f63619j, this.F, this.N, A());
    }

    public float x() {
        float[] fArr = this.M;
        return fArr != null ? fArr[2] : this.f63611b.f63632a.j().a(z());
    }

    public float y() {
        float[] fArr = this.M;
        return fArr != null ? fArr[1] : this.f63611b.f63632a.l().a(z());
    }

    @NonNull
    protected RectF z() {
        this.f63620k.set(getBounds());
        return this.f63620k;
    }

    public h(@NonNull Context context, AttributeSet attributeSet, int i11, int i12) {
        this(l.e(context, attributeSet, i11, i12).m());
    }

    public h(@NonNull l lVar) {
        this(new c(lVar, null));
    }

    protected h(@NonNull c cVar) {
        m mVar;
        this.f63610a = new a();
        this.f63612c = new n.g[4];
        this.f63613d = new n.g[4];
        this.f63614e = new BitSet(8);
        this.f63617h = new Matrix();
        this.f63618i = new Path();
        this.f63619j = new Path();
        this.f63620k = new RectF();
        this.f63621l = new RectF();
        this.f63622m = new Region();
        this.f63623n = new Region();
        Paint paint = new Paint(1);
        this.f63624o = paint;
        Paint paint2 = new Paint(1);
        this.f63625p = paint2;
        this.f63626q = new ps.a();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            mVar = m.l();
        } else {
            mVar = new m();
        }
        this.f63628x = mVar;
        this.C = new RectF();
        this.D = true;
        this.E = true;
        this.L = new x7.i[4];
        this.f63611b = cVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        A0();
        w0(getState());
        this.f63627r = new b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: compiled from: MaterialShapeDrawable.java */
    public static class c extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        l f63632a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        q f63633b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        is.a f63634c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        ColorFilter f63635d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        ColorStateList f63636e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        ColorStateList f63637f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        ColorStateList f63638g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        ColorStateList f63639h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        PorterDuff.Mode f63640i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Rect f63641j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        float f63642k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        float f63643l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        float f63644m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f63645n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        float f63646o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        float f63647p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        float f63648q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f63649r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f63650s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f63651t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f63652u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        boolean f63653v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        Paint.Style f63654w;

        public c(@NonNull l lVar, is.a aVar) {
            this.f63636e = null;
            this.f63637f = null;
            this.f63638g = null;
            this.f63639h = null;
            this.f63640i = PorterDuff.Mode.SRC_IN;
            this.f63641j = null;
            this.f63642k = 1.0f;
            this.f63643l = 1.0f;
            this.f63645n = 255;
            this.f63646o = 0.0f;
            this.f63647p = 0.0f;
            this.f63648q = 0.0f;
            this.f63649r = 0;
            this.f63650s = 0;
            this.f63651t = 0;
            this.f63652u = 0;
            this.f63653v = false;
            this.f63654w = Paint.Style.FILL_AND_STROKE;
            this.f63632a = lVar;
            this.f63634c = aVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            h hVar = new h(this);
            hVar.f63615f = true;
            hVar.f63616g = true;
            return hVar;
        }

        public c(@NonNull c cVar) {
            this.f63636e = null;
            this.f63637f = null;
            this.f63638g = null;
            this.f63639h = null;
            this.f63640i = PorterDuff.Mode.SRC_IN;
            this.f63641j = null;
            this.f63642k = 1.0f;
            this.f63643l = 1.0f;
            this.f63645n = 255;
            this.f63646o = 0.0f;
            this.f63647p = 0.0f;
            this.f63648q = 0.0f;
            this.f63649r = 0;
            this.f63650s = 0;
            this.f63651t = 0;
            this.f63652u = 0;
            this.f63653v = false;
            this.f63654w = Paint.Style.FILL_AND_STROKE;
            this.f63632a = cVar.f63632a;
            this.f63633b = cVar.f63633b;
            this.f63634c = cVar.f63634c;
            this.f63644m = cVar.f63644m;
            this.f63635d = cVar.f63635d;
            this.f63636e = cVar.f63636e;
            this.f63637f = cVar.f63637f;
            this.f63640i = cVar.f63640i;
            this.f63639h = cVar.f63639h;
            this.f63645n = cVar.f63645n;
            this.f63642k = cVar.f63642k;
            this.f63651t = cVar.f63651t;
            this.f63649r = cVar.f63649r;
            this.f63653v = cVar.f63653v;
            this.f63643l = cVar.f63643l;
            this.f63646o = cVar.f63646o;
            this.f63647p = cVar.f63647p;
            this.f63648q = cVar.f63648q;
            this.f63650s = cVar.f63650s;
            this.f63652u = cVar.f63652u;
            this.f63638g = cVar.f63638g;
            this.f63654w = cVar.f63654w;
            if (cVar.f63641j != null) {
                this.f63641j = new Rect(cVar.f63641j);
            }
        }
    }
}
