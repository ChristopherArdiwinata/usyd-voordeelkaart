package hm;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: LottieDrawable.java */
/* JADX INFO: loaded from: classes3.dex */
public class a0 extends Drawable implements Drawable.Callback, Animatable {

    /* JADX INFO: renamed from: d2, reason: collision with root package name */
    private static final boolean f35368d2;

    /* JADX INFO: renamed from: e2, reason: collision with root package name */
    private static final List<String> f35369e2;

    /* JADX INFO: renamed from: f2, reason: collision with root package name */
    private static final Executor f35370f2;
    private boolean A;
    private boolean B;
    private m0 C;
    private boolean D;
    private final Matrix E;
    private Bitmap F;
    private Canvas H;
    private Rect L;
    private RectF M;
    private Paint N;
    private Rect Q;
    private hm.a W1;
    private Rect X;
    private final ValueAnimator.AnimatorUpdateListener X1;
    private RectF Y;
    private final Semaphore Y1;
    private RectF Z;
    private Handler Z1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private f f35371a;

    /* JADX INFO: renamed from: a2, reason: collision with root package name */
    private Runnable f35372a2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final vm.h f35373b;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private final Runnable f35374b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f35375c;

    /* JADX INFO: renamed from: c2, reason: collision with root package name */
    private float f35376c2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f35377d;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private Matrix f35378d1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f35379e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f35380f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ArrayList<a> f35381g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private nm.b f35382h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f35383i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private nm.a f35384j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Map<String, Typeface> f35385k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    String f35386l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final c0 f35387m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f35388n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f35389o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private rm.c f35390p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f35391q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f35392r;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    private float[] f35393s1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f35394x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private Matrix f35395x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f35396y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private boolean f35397y1;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: LottieDrawable.java */
    interface a {
        void a(f fVar);
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    private enum b {
        NONE,
        PLAY,
        RESUME
    }

    static {
        f35368d2 = Build.VERSION.SDK_INT <= 25;
        f35369e2 = Arrays.asList("reduced motion", "reduced_motion", "reduced-motion", "reducedmotion");
        f35370f2 = new ThreadPoolExecutor(0, 2, 35L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new vm.f());
    }

    public a0() {
        vm.h hVar = new vm.h();
        this.f35373b = hVar;
        this.f35375c = true;
        this.f35377d = false;
        this.f35379e = false;
        this.f35380f = b.NONE;
        this.f35381g = new ArrayList<>();
        this.f35387m = new c0();
        this.f35388n = false;
        this.f35389o = true;
        this.f35391q = 255;
        this.B = false;
        this.C = m0.AUTOMATIC;
        this.D = false;
        this.E = new Matrix();
        this.f35393s1 = new float[9];
        this.f35397y1 = false;
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: hm.t
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                a0.e(this.f35507a, valueAnimator);
            }
        };
        this.X1 = animatorUpdateListener;
        this.Y1 = new Semaphore(1);
        this.f35374b2 = new Runnable() { // from class: hm.u
            @Override // java.lang.Runnable
            public final void run() {
                a0.f(this.f35508a);
            }
        };
        this.f35376c2 = -3.4028235E38f;
        hVar.addUpdateListener(animatorUpdateListener);
    }

    private Context B() {
        Drawable.Callback callback = getCallback();
        if (callback != null && (callback instanceof View)) {
            return ((View) callback).getContext();
        }
        return null;
    }

    private nm.a C() {
        if (getCallback() == null) {
            return null;
        }
        if (this.f35384j == null) {
            nm.a aVar = new nm.a(getCallback(), null);
            this.f35384j = aVar;
            String str = this.f35386l;
            if (str != null) {
                aVar.c(str);
            }
        }
        return this.f35384j;
    }

    private nm.b D() {
        nm.b bVar = this.f35382h;
        if (bVar != null && !bVar.b(B())) {
            this.f35382h = null;
        }
        if (this.f35382h == null) {
            this.f35382h = new nm.b(getCallback(), this.f35383i, null, this.f35371a.j());
        }
        return this.f35382h;
    }

    private boolean O() {
        Drawable.Callback callback = getCallback();
        if (!(callback instanceof View)) {
            return false;
        }
        if (((View) callback).getParent() instanceof ViewGroup) {
            return !((ViewGroup) r0).getClipChildren();
        }
        return false;
    }

    private static boolean T(float f11) {
        return (Float.isNaN(f11) || Float.isInfinite(f11)) ? false : true;
    }

    private static boolean U(RectF rectF) {
        return T(rectF.left) && T(rectF.top) && T(rectF.right) && T(rectF.bottom);
    }

    private void X(Canvas canvas, rm.c cVar) {
        if (this.f35371a == null || cVar == null) {
            return;
        }
        v();
        canvas.getMatrix(this.f35378d1);
        canvas.getClipBounds(this.L);
        n(this.L, this.M);
        this.f35378d1.mapRect(this.M);
        o(this.M, this.L);
        if (this.f35389o) {
            this.Z.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
        } else {
            cVar.g(this.Z, null, false);
        }
        this.f35378d1.mapRect(this.Z);
        Rect bounds = getBounds();
        float fWidth = bounds.width() / getIntrinsicWidth();
        float fHeight = bounds.height() / getIntrinsicHeight();
        a0(this.Z, fWidth, fHeight);
        if (!O()) {
            RectF rectF = this.Z;
            Rect rect = this.L;
            rectF.intersect(rect.left, rect.top, rect.right, rect.bottom);
        }
        if (!U(this.Z)) {
            vm.e.c("Skipping software rendering: transformed bounds contain non-finite values.");
            return;
        }
        int iCeil = (int) Math.ceil(this.Z.width());
        int iCeil2 = (int) Math.ceil(this.Z.height());
        if (iCeil <= 0 || iCeil2 <= 0) {
            vm.e.c("Skipping software rendering: transformed bounds have negative values.");
            return;
        }
        long j11 = ((long) iCeil) * ((long) iCeil2);
        if (j11 > 50000000) {
            vm.e.c("Skipping software rendering: bitmap request exceeds safe pixel count (" + j11 + ")");
            return;
        }
        u(iCeil, iCeil2);
        if (this.f35397y1) {
            this.f35378d1.getValues(this.f35393s1);
            float[] fArr = this.f35393s1;
            float f11 = fArr[0];
            float f12 = fArr[4];
            this.E.set(this.f35378d1);
            this.E.preScale(fWidth, fHeight);
            Matrix matrix = this.E;
            RectF rectF2 = this.Z;
            matrix.postTranslate(-rectF2.left, -rectF2.top);
            this.E.postScale(1.0f / f11, 1.0f / f12);
            this.F.eraseColor(0);
            this.H.setMatrix(vm.m.f81333a);
            this.H.scale(f11, f12);
            cVar.c(this.H, this.E, this.f35391q, null);
            this.f35378d1.invert(this.f35395x1);
            this.f35395x1.mapRect(this.Y, this.Z);
            o(this.Y, this.X);
        }
        this.Q.set(0, 0, iCeil, iCeil2);
        canvas.drawBitmap(this.F, this.Q, this.X, this.N);
    }

    private void a0(RectF rectF, float f11, float f12) {
        rectF.set(rectF.left * f11, rectF.top * f12, rectF.right * f11, rectF.bottom * f12);
    }

    public static /* synthetic */ void e(a0 a0Var, ValueAnimator valueAnimator) {
        if (a0Var.x()) {
            a0Var.invalidateSelf();
            return;
        }
        rm.c cVar = a0Var.f35390p;
        if (cVar != null) {
            cVar.M(a0Var.f35373b.n());
        }
    }

    public static /* synthetic */ void f(final a0 a0Var) {
        rm.c cVar = a0Var.f35390p;
        if (cVar == null) {
            return;
        }
        try {
            a0Var.Y1.acquire();
            cVar.M(a0Var.f35373b.n());
            if (f35368d2 && a0Var.f35397y1) {
                if (a0Var.Z1 == null) {
                    a0Var.Z1 = new Handler(Looper.getMainLooper());
                    a0Var.f35372a2 = new Runnable() { // from class: hm.z
                        @Override // java.lang.Runnable
                        public final void run() {
                            a0.h(this.f35518a);
                        }
                    };
                }
                a0Var.Z1.post(a0Var.f35372a2);
            }
        } catch (InterruptedException unused) {
        } catch (Throwable th2) {
            a0Var.Y1.release();
            throw th2;
        }
        a0Var.Y1.release();
    }

    public static /* synthetic */ void h(a0 a0Var) {
        Drawable.Callback callback = a0Var.getCallback();
        if (callback != null) {
            callback.invalidateDrawable(a0Var);
        }
    }

    private void k() {
        f fVar = this.f35371a;
        if (fVar == null) {
            return;
        }
        rm.c cVar = new rm.c(this, tm.v.a(fVar), fVar.k(), fVar);
        this.f35390p = cVar;
        if (this.f35394x) {
            cVar.K(true);
        }
        this.f35390p.Q(this.f35389o);
    }

    private void m() {
        f fVar = this.f35371a;
        if (fVar == null) {
            return;
        }
        this.D = this.C.b(Build.VERSION.SDK_INT, fVar.q(), fVar.m());
    }

    private void n(Rect rect, RectF rectF) {
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
    }

    private void o(RectF rectF, Rect rect) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    private boolean o0() {
        f fVar = this.f35371a;
        if (fVar == null) {
            return false;
        }
        float f11 = this.f35376c2;
        float fN = this.f35373b.n();
        this.f35376c2 = fN;
        return Math.abs(fN - f11) * fVar.d() >= 50.0f;
    }

    private void q(Canvas canvas, Matrix matrix, rm.c cVar, int i11) {
        if (!this.D) {
            cVar.c(canvas, matrix, i11, null);
            return;
        }
        canvas.save();
        canvas.concat(matrix);
        X(canvas, cVar);
        canvas.restore();
    }

    private void r(Canvas canvas) {
        rm.c cVar = this.f35390p;
        f fVar = this.f35371a;
        if (cVar == null || fVar == null) {
            return;
        }
        this.E.reset();
        if (!getBounds().isEmpty()) {
            this.E.preTranslate(r2.left, r2.top);
            this.E.preScale(r2.width() / fVar.b().width(), r2.height() / fVar.b().height());
        }
        cVar.c(canvas, this.E, this.f35391q, null);
    }

    private void u(int i11, int i12) {
        Bitmap bitmap = this.F;
        if (bitmap == null || bitmap.getWidth() < i11 || this.F.getHeight() < i12) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i11, i12, Bitmap.Config.ARGB_8888);
            this.F = bitmapCreateBitmap;
            this.H.setBitmap(bitmapCreateBitmap);
            this.f35397y1 = true;
            return;
        }
        if (this.F.getWidth() > i11 || this.F.getHeight() > i12) {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(this.F, 0, 0, i11, i12);
            this.F = bitmapCreateBitmap2;
            this.H.setBitmap(bitmapCreateBitmap2);
            this.f35397y1 = true;
        }
    }

    private void v() {
        if (this.H != null) {
            return;
        }
        this.H = new Canvas();
        this.Z = new RectF();
        this.f35378d1 = new Matrix();
        this.f35395x1 = new Matrix();
        this.L = new Rect();
        this.M = new RectF();
        this.N = new im.a();
        this.Q = new Rect();
        this.X = new Rect();
        this.Y = new RectF();
    }

    public f A() {
        return this.f35371a;
    }

    public d0 E(String str) {
        f fVar = this.f35371a;
        if (fVar == null) {
            return null;
        }
        return fVar.j().get(str);
    }

    public boolean F() {
        return this.f35388n;
    }

    public om.h G() {
        Iterator<String> it = f35369e2.iterator();
        om.h hVarL = null;
        while (it.hasNext()) {
            hVarL = this.f35371a.l(it.next());
            if (hVarL != null) {
                break;
            }
        }
        return hVarL;
    }

    public float H() {
        return this.f35373b.q();
    }

    public float I() {
        return this.f35373b.r();
    }

    public float J() {
        return this.f35373b.n();
    }

    public int K() {
        return this.f35373b.getRepeatCount();
    }

    public float L() {
        return this.f35373b.s();
    }

    public n0 M() {
        return null;
    }

    public Typeface N(om.c cVar) {
        Map<String, Typeface> map = this.f35385k;
        if (map != null) {
            String strA = cVar.a();
            if (map.containsKey(strA)) {
                return map.get(strA);
            }
            String strB = cVar.b();
            if (map.containsKey(strB)) {
                return map.get(strB);
            }
            String str = cVar.a() + "-" + cVar.c();
            if (map.containsKey(str)) {
                return map.get(str);
            }
        }
        nm.a aVarC = C();
        if (aVarC != null) {
            return aVarC.b(cVar);
        }
        return null;
    }

    public boolean P() {
        vm.h hVar = this.f35373b;
        if (hVar == null) {
            return false;
        }
        return hVar.isRunning();
    }

    public boolean Q() {
        return this.f35396y;
    }

    public boolean R() {
        return this.A;
    }

    public boolean S(b0 b0Var) {
        return this.f35387m.b(b0Var);
    }

    public void V() {
        this.f35381g.clear();
        this.f35373b.u();
        if (isVisible()) {
            return;
        }
        this.f35380f = b.NONE;
    }

    public void W() {
        if (this.f35390p == null) {
            this.f35381g.add(new a() { // from class: hm.v
                @Override // hm.a0.a
                public final void a(f fVar) {
                    this.f35509a.W();
                }
            });
            return;
        }
        m();
        if (j(B()) || K() == 0) {
            if (isVisible()) {
                this.f35373b.v();
                this.f35380f = b.NONE;
            } else {
                this.f35380f = b.PLAY;
            }
        }
        if (j(B())) {
            return;
        }
        om.h hVarG = G();
        if (hVarG != null) {
            i0((int) hVarG.f58286b);
        } else {
            i0((int) (L() < 0.0f ? I() : H()));
        }
        this.f35373b.m();
        if (isVisible()) {
            return;
        }
        this.f35380f = b.NONE;
    }

    public List<om.e> Y(om.e eVar) {
        if (this.f35390p == null) {
            vm.e.c("Cannot resolve KeyPath. Composition is not set yet.");
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        this.f35390p.e(eVar, 0, arrayList, new om.e(new String[0]));
        return arrayList;
    }

    public void Z() {
        if (this.f35390p == null) {
            this.f35381g.add(new a() { // from class: hm.s
                @Override // hm.a0.a
                public final void a(f fVar) {
                    this.f35506a.Z();
                }
            });
            return;
        }
        m();
        if (j(B()) || K() == 0) {
            if (isVisible()) {
                this.f35373b.z();
                this.f35380f = b.NONE;
            } else {
                this.f35380f = b.RESUME;
            }
        }
        if (j(B())) {
            return;
        }
        i0((int) (L() < 0.0f ? I() : H()));
        this.f35373b.m();
        if (isVisible()) {
            return;
        }
        this.f35380f = b.NONE;
    }

    public void b0(boolean z11) {
        this.f35396y = z11;
    }

    public void c0(boolean z11) {
        this.A = z11;
    }

    public void d0(hm.a aVar) {
        this.W1 = aVar;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        rm.c cVar = this.f35390p;
        if (cVar == null) {
            return;
        }
        boolean zX = x();
        if (zX) {
            try {
                this.Y1.acquire();
            } catch (InterruptedException unused) {
                if (e.h()) {
                    e.c("Drawable#draw");
                }
                if (!zX) {
                    return;
                }
                this.Y1.release();
                if (cVar.P() == this.f35373b.n()) {
                    return;
                }
            } catch (Throwable th2) {
                if (e.h()) {
                    e.c("Drawable#draw");
                }
                if (zX) {
                    this.Y1.release();
                    if (cVar.P() != this.f35373b.n()) {
                        f35370f2.execute(this.f35374b2);
                    }
                }
                throw th2;
            }
        }
        if (e.h()) {
            e.b("Drawable#draw");
        }
        if (zX && o0()) {
            l0(this.f35373b.n());
        }
        if (this.f35379e) {
            try {
                if (this.D) {
                    X(canvas, cVar);
                } else {
                    r(canvas);
                }
            } catch (Throwable th3) {
                vm.e.b("Lottie crashed in draw!", th3);
            }
        } else if (this.D) {
            X(canvas, cVar);
        } else {
            r(canvas);
        }
        this.f35397y1 = false;
        if (e.h()) {
            e.c("Drawable#draw");
        }
        if (zX) {
            this.Y1.release();
            if (cVar.P() == this.f35373b.n()) {
                return;
            }
            f35370f2.execute(this.f35374b2);
        }
    }

    public void e0(boolean z11) {
        if (z11 != this.B) {
            this.B = z11;
            invalidateSelf();
        }
    }

    public void f0(boolean z11) {
        if (z11 != this.f35389o) {
            this.f35389o = z11;
            rm.c cVar = this.f35390p;
            if (cVar != null) {
                cVar.Q(z11);
            }
            invalidateSelf();
        }
    }

    public boolean g0(f fVar) {
        if (this.f35371a == fVar) {
            return false;
        }
        this.f35397y1 = true;
        l();
        this.f35371a = fVar;
        k();
        this.f35373b.C(fVar);
        l0(this.f35373b.getAnimatedFraction());
        Iterator it = new ArrayList(this.f35381g).iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar != null) {
                aVar.a(fVar);
            }
            it.remove();
        }
        this.f35381g.clear();
        fVar.w(this.f35392r);
        m();
        Drawable.Callback callback = getCallback();
        if (callback instanceof ImageView) {
            ImageView imageView = (ImageView) callback;
            imageView.setImageDrawable(null);
            imageView.setImageDrawable(this);
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f35391q;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        f fVar = this.f35371a;
        if (fVar == null) {
            return -1;
        }
        return fVar.b().height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        f fVar = this.f35371a;
        if (fVar == null) {
            return -1;
        }
        return fVar.b().width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public void h0(Map<String, Typeface> map) {
        if (map == this.f35385k) {
            return;
        }
        this.f35385k = map;
        invalidateSelf();
    }

    public <T> void i(final om.e eVar, final T t11, final wm.c<T> cVar) {
        rm.c cVar2 = this.f35390p;
        if (cVar2 == null) {
            this.f35381g.add(new a() { // from class: hm.x
                @Override // hm.a0.a
                public final void a(f fVar) {
                    this.f35512a.i(eVar, t11, cVar);
                }
            });
            return;
        }
        boolean zIsEmpty = true;
        if (eVar == om.e.f58280c) {
            cVar2.f(t11, cVar);
        } else if (eVar.d() != null) {
            eVar.d().f(t11, cVar);
        } else {
            List<om.e> listY = Y(eVar);
            for (int i11 = 0; i11 < listY.size(); i11++) {
                listY.get(i11).d().f(t11, cVar);
            }
            zIsEmpty = true ^ listY.isEmpty();
        }
        if (zIsEmpty) {
            invalidateSelf();
            if (t11 == g0.H) {
                l0(J());
            }
        }
    }

    public void i0(final int i11) {
        if (this.f35371a == null) {
            this.f35381g.add(new a() { // from class: hm.y
                @Override // hm.a0.a
                public final void a(f fVar) {
                    this.f35516a.i0(i11);
                }
            });
        } else {
            this.f35373b.D(i11);
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@NonNull Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable.Callback callback;
        if (this.f35397y1) {
            return;
        }
        this.f35397y1 = true;
        if ((!f35368d2 || Looper.getMainLooper() == Looper.myLooper()) && (callback = getCallback()) != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return P();
    }

    public boolean j(Context context) {
        if (this.f35377d) {
            return true;
        }
        return this.f35375c && e.f().a(context) == mm.a.STANDARD_MOTION;
    }

    public void j0(boolean z11) {
        this.f35388n = z11;
    }

    public void k0(boolean z11) {
        if (this.f35394x == z11) {
            return;
        }
        this.f35394x = z11;
        rm.c cVar = this.f35390p;
        if (cVar != null) {
            cVar.K(z11);
        }
    }

    public void l() {
        if (this.f35373b.isRunning()) {
            this.f35373b.cancel();
            if (!isVisible()) {
                this.f35380f = b.NONE;
            }
        }
        this.f35371a = null;
        this.f35390p = null;
        this.f35382h = null;
        this.f35376c2 = -3.4028235E38f;
        this.f35373b.l();
        invalidateSelf();
    }

    public void l0(final float f11) {
        if (this.f35371a == null) {
            this.f35381g.add(new a() { // from class: hm.w
                @Override // hm.a0.a
                public final void a(f fVar) {
                    this.f35510a.l0(f11);
                }
            });
            return;
        }
        if (e.h()) {
            e.b("Drawable#setProgress");
        }
        this.f35373b.D(this.f35371a.h(f11));
        if (e.h()) {
            e.c("Drawable#setProgress");
        }
    }

    public void m0(m0 m0Var) {
        this.C = m0Var;
        m();
    }

    public void n0(boolean z11) {
        this.f35379e = z11;
    }

    public void p(Canvas canvas, Matrix matrix) {
        rm.c cVar = this.f35390p;
        f fVar = this.f35371a;
        if (cVar == null || fVar == null) {
            return;
        }
        boolean zX = x();
        if (zX) {
            try {
                this.Y1.acquire();
                if (o0()) {
                    l0(this.f35373b.n());
                }
            } catch (InterruptedException unused) {
                if (!zX) {
                    return;
                }
                this.Y1.release();
                if (cVar.P() == this.f35373b.n()) {
                    return;
                }
            } catch (Throwable th2) {
                if (zX) {
                    this.Y1.release();
                    if (cVar.P() != this.f35373b.n()) {
                        f35370f2.execute(this.f35374b2);
                    }
                }
                throw th2;
            }
        }
        if (this.f35379e) {
            try {
                q(canvas, matrix, cVar, this.f35391q);
            } catch (Throwable th3) {
                vm.e.b("Lottie crashed in draw!", th3);
            }
        } else {
            q(canvas, matrix, cVar, this.f35391q);
        }
        this.f35397y1 = false;
        if (zX) {
            this.Y1.release();
            if (cVar.P() == this.f35373b.n()) {
                return;
            }
            f35370f2.execute(this.f35374b2);
        }
    }

    public boolean p0() {
        return this.f35385k == null && this.f35371a.c().q() > 0;
    }

    public void s(b0 b0Var, boolean z11) {
        boolean zA = this.f35387m.a(b0Var, z11);
        if (this.f35371a == null || !zA) {
            return;
        }
        k();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j11) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j11);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i11) {
        this.f35391q = i11;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        vm.e.c("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z11, boolean z12) {
        boolean zIsVisible = isVisible();
        boolean visible = super.setVisible(z11, z12);
        if (z11) {
            b bVar = this.f35380f;
            if (bVar == b.PLAY) {
                W();
                return visible;
            }
            if (bVar == b.RESUME) {
                Z();
                return visible;
            }
        } else {
            if (this.f35373b.isRunning()) {
                V();
                this.f35380f = b.RESUME;
                return visible;
            }
            if (zIsVisible) {
                this.f35380f = b.NONE;
            }
        }
        return visible;
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Drawable.Callback callback = getCallback();
        if ((callback instanceof View) && ((View) callback).isInEditMode()) {
            return;
        }
        W();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        t();
    }

    public void t() {
        this.f35381g.clear();
        this.f35373b.m();
        if (isVisible()) {
            return;
        }
        this.f35380f = b.NONE;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    public hm.a w() {
        hm.a aVar = this.W1;
        return aVar != null ? aVar : e.d();
    }

    public boolean x() {
        return w() == hm.a.ENABLED;
    }

    public Bitmap y(String str) {
        nm.b bVarD = D();
        if (bVarD != null) {
            return bVarD.a(str);
        }
        return null;
    }

    public boolean z() {
        return this.B;
    }
}
