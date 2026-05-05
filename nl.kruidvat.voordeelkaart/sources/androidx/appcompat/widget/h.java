package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.i0;

/* JADX INFO: compiled from: AppCompatDrawableManager.java */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final PorterDuff.Mode f3580b = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static h f3581c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private i0 f3582a;

    /* JADX INFO: compiled from: AppCompatDrawableManager.java */
    class a implements i0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int[] f3583a = {h0.e.R, h0.e.P, h0.e.f33154a};

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int[] f3584b = {h0.e.f33168o, h0.e.B, h0.e.f33173t, h0.e.f33169p, h0.e.f33170q, h0.e.f33172s, h0.e.f33171r};

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int[] f3585c = {h0.e.O, h0.e.Q, h0.e.f33164k, h0.e.K, h0.e.L, h0.e.M, h0.e.N};

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int[] f3586d = {h0.e.f33176w, h0.e.f33162i, h0.e.f33175v};

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int[] f3587e = {h0.e.J, h0.e.S};

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int[] f3588f = {h0.e.f33156c, h0.e.f33160g, h0.e.f33157d, h0.e.f33161h};

        a() {
        }

        private boolean f(int[] iArr, int i11) {
            for (int i12 : iArr) {
                if (i12 == i11) {
                    return true;
                }
            }
            return false;
        }

        private ColorStateList g(@NonNull Context context) {
            return h(context, 0);
        }

        private ColorStateList h(@NonNull Context context, int i11) {
            int iC = n0.c(context, h0.a.f33127x);
            return new ColorStateList(new int[][]{n0.f3674b, n0.f3677e, n0.f3675c, n0.f3681i}, new int[]{n0.b(context, h0.a.f33125v), e7.c.g(iC, i11), e7.c.g(iC, i11), i11});
        }

        private ColorStateList i(@NonNull Context context) {
            return h(context, n0.c(context, h0.a.f33124u));
        }

        private ColorStateList j(@NonNull Context context) {
            return h(context, n0.c(context, h0.a.f33125v));
        }

        private ColorStateList k(Context context) {
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            int i11 = h0.a.B;
            ColorStateList colorStateListE = n0.e(context, i11);
            if (colorStateListE == null || !colorStateListE.isStateful()) {
                iArr[0] = n0.f3674b;
                iArr2[0] = n0.b(context, i11);
                iArr[1] = n0.f3678f;
                iArr2[1] = n0.c(context, h0.a.f33126w);
                iArr[2] = n0.f3681i;
                iArr2[2] = n0.c(context, i11);
            } else {
                int[] iArr3 = n0.f3674b;
                iArr[0] = iArr3;
                iArr2[0] = colorStateListE.getColorForState(iArr3, 0);
                iArr[1] = n0.f3678f;
                iArr2[1] = n0.c(context, h0.a.f33126w);
                iArr[2] = n0.f3681i;
                iArr2[2] = colorStateListE.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }

        private LayerDrawable l(@NonNull i0 i0Var, @NonNull Context context, int i11) {
            BitmapDrawable bitmapDrawable;
            BitmapDrawable bitmapDrawable2;
            BitmapDrawable bitmapDrawable3;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(i11);
            Drawable drawableI = i0Var.i(context, h0.e.F);
            Drawable drawableI2 = i0Var.i(context, h0.e.G);
            if ((drawableI instanceof BitmapDrawable) && drawableI.getIntrinsicWidth() == dimensionPixelSize && drawableI.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable = (BitmapDrawable) drawableI;
                bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
            } else {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                drawableI.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableI.draw(canvas);
                bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
                bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
            }
            bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
            if ((drawableI2 instanceof BitmapDrawable) && drawableI2.getIntrinsicWidth() == dimensionPixelSize && drawableI2.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable3 = (BitmapDrawable) drawableI2;
            } else {
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                drawableI2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableI2.draw(canvas2);
                bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
            layerDrawable.setId(0, R.id.background);
            layerDrawable.setId(1, R.id.secondaryProgress);
            layerDrawable.setId(2, R.id.progress);
            return layerDrawable;
        }

        private void m(Drawable drawable, int i11, PorterDuff.Mode mode) {
            Drawable drawableMutate = drawable.mutate();
            if (mode == null) {
                mode = h.f3580b;
            }
            drawableMutate.setColorFilter(h.e(i11, mode));
        }

        @Override // androidx.appcompat.widget.i0.c
        public Drawable a(@NonNull i0 i0Var, @NonNull Context context, int i11) {
            if (i11 == h0.e.f33163j) {
                return new LayerDrawable(new Drawable[]{i0Var.i(context, h0.e.f33162i), i0Var.i(context, h0.e.f33164k)});
            }
            if (i11 == h0.e.f33178y) {
                return l(i0Var, context, h0.d.f33147i);
            }
            if (i11 == h0.e.f33177x) {
                return l(i0Var, context, h0.d.f33148j);
            }
            if (i11 == h0.e.f33179z) {
                return l(i0Var, context, h0.d.f33149k);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.i0.c
        public ColorStateList b(@NonNull Context context, int i11) {
            if (i11 == h0.e.f33166m) {
                return i0.a.a(context, h0.c.f33135e);
            }
            if (i11 == h0.e.I) {
                return i0.a.a(context, h0.c.f33138h);
            }
            if (i11 == h0.e.H) {
                return k(context);
            }
            if (i11 == h0.e.f33159f) {
                return j(context);
            }
            if (i11 == h0.e.f33155b) {
                return g(context);
            }
            if (i11 == h0.e.f33158e) {
                return i(context);
            }
            if (i11 == h0.e.D || i11 == h0.e.E) {
                return i0.a.a(context, h0.c.f33137g);
            }
            if (f(this.f3584b, i11)) {
                return n0.e(context, h0.a.f33128y);
            }
            if (f(this.f3587e, i11)) {
                return i0.a.a(context, h0.c.f33134d);
            }
            if (f(this.f3588f, i11)) {
                return i0.a.a(context, h0.c.f33133c);
            }
            if (i11 == h0.e.A) {
                return i0.a.a(context, h0.c.f33136f);
            }
            return null;
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0050  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0065 A[RETURN] */
        @Override // androidx.appcompat.widget.i0.c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean c(@androidx.annotation.NonNull android.content.Context r7, int r8, @androidx.annotation.NonNull android.graphics.drawable.Drawable r9) {
            /*
                r6 = this;
                android.graphics.PorterDuff$Mode r0 = androidx.appcompat.widget.h.a()
                int[] r1 = r6.f3583a
                boolean r1 = r6.f(r1, r8)
                r2 = 1
                r3 = 0
                r4 = -1
                if (r1 == 0) goto L15
                int r8 = h0.a.f33128y
            L11:
                r1 = r0
                r5 = r2
            L13:
                r0 = r4
                goto L4e
            L15:
                int[] r1 = r6.f3585c
                boolean r1 = r6.f(r1, r8)
                if (r1 == 0) goto L20
                int r8 = h0.a.f33126w
                goto L11
            L20:
                int[] r1 = r6.f3586d
                boolean r1 = r6.f(r1, r8)
                r5 = 16842801(0x1010031, float:2.3693695E-38)
                if (r1 == 0) goto L32
                android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.MULTIPLY
            L2d:
                r1 = r0
                r0 = r4
                r8 = r5
            L30:
                r5 = r2
                goto L4e
            L32:
                int r1 = h0.e.f33174u
                if (r8 != r1) goto L45
                r8 = 1109603123(0x42233333, float:40.8)
                int r8 = java.lang.Math.round(r8)
                r1 = 16842800(0x1010030, float:2.3693693E-38)
                r5 = r0
                r0 = r8
                r8 = r1
                r1 = r5
                goto L30
            L45:
                int r1 = h0.e.f33165l
                if (r8 != r1) goto L4a
                goto L2d
            L4a:
                r1 = r0
                r8 = r3
                r5 = r8
                goto L13
            L4e:
                if (r5 == 0) goto L65
                android.graphics.drawable.Drawable r9 = r9.mutate()
                int r7 = androidx.appcompat.widget.n0.c(r7, r8)
                android.graphics.PorterDuffColorFilter r7 = androidx.appcompat.widget.h.e(r7, r1)
                r9.setColorFilter(r7)
                if (r0 == r4) goto L64
                r9.setAlpha(r0)
            L64:
                return r2
            L65:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.h.a.c(android.content.Context, int, android.graphics.drawable.Drawable):boolean");
        }

        @Override // androidx.appcompat.widget.i0.c
        public PorterDuff.Mode d(int i11) {
            if (i11 == h0.e.H) {
                return PorterDuff.Mode.MULTIPLY;
            }
            return null;
        }

        @Override // androidx.appcompat.widget.i0.c
        public boolean e(@NonNull Context context, int i11, @NonNull Drawable drawable) {
            if (i11 == h0.e.C) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id.background);
                int i12 = h0.a.f33128y;
                m(drawableFindDrawableByLayerId, n0.c(context, i12), h.f3580b);
                m(layerDrawable.findDrawableByLayerId(R.id.secondaryProgress), n0.c(context, i12), h.f3580b);
                m(layerDrawable.findDrawableByLayerId(R.id.progress), n0.c(context, h0.a.f33126w), h.f3580b);
                return true;
            }
            if (i11 != h0.e.f33178y && i11 != h0.e.f33177x && i11 != h0.e.f33179z) {
                return false;
            }
            LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
            m(layerDrawable2.findDrawableByLayerId(R.id.background), n0.b(context, h0.a.f33128y), h.f3580b);
            Drawable drawableFindDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(R.id.secondaryProgress);
            int i13 = h0.a.f33126w;
            m(drawableFindDrawableByLayerId2, n0.c(context, i13), h.f3580b);
            m(layerDrawable2.findDrawableByLayerId(R.id.progress), n0.c(context, i13), h.f3580b);
            return true;
        }
    }

    public static synchronized h b() {
        try {
            if (f3581c == null) {
                h();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f3581c;
    }

    public static synchronized PorterDuffColorFilter e(int i11, PorterDuff.Mode mode) {
        return i0.k(i11, mode);
    }

    public static synchronized void h() {
        if (f3581c == null) {
            h hVar = new h();
            f3581c = hVar;
            hVar.f3582a = i0.g();
            f3581c.f3582a.t(new a());
        }
    }

    static void i(Drawable drawable, q0 q0Var, int[] iArr) {
        i0.v(drawable, q0Var, iArr);
    }

    public synchronized Drawable c(@NonNull Context context, int i11) {
        return this.f3582a.i(context, i11);
    }

    synchronized Drawable d(@NonNull Context context, int i11, boolean z11) {
        return this.f3582a.j(context, i11, z11);
    }

    synchronized ColorStateList f(@NonNull Context context, int i11) {
        return this.f3582a.l(context, i11);
    }

    public synchronized void g(@NonNull Context context) {
        this.f3582a.r(context);
    }
}
