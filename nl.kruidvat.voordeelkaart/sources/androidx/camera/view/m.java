package androidx.camera.view;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Rational;
import android.util.Size;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.camera.view.internal.compat.quirk.SurfaceViewNotCroppedByParentQuirk;
import androidx.camera.view.internal.compat.quirk.SurfaceViewStretchedQuirk;
import androidx.camera.view.m;
import androidx.camera.view.n;
import androidx.core.view.ViewCompat;
import androidx.view.AbstractC1396f0;
import androidx.view.k0;
import b1.b1;
import b1.b2;
import b1.g1;
import b1.p0;
import b1.y0;
import b1.z1;
import b2.a;
import i1.e0;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: PreviewView.java */
/* JADX INFO: loaded from: classes.dex */
public final class m extends FrameLayout {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final c f4224p = c.PERFORMANCE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    c f4225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    n f4226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final s f4227c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final androidx.camera.view.f f4228d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f4229e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final k0<f> f4230f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final AtomicReference<androidx.camera.view.e> f4231g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    Executor f4232h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    o f4233i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final b2.a f4234j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    i1.d0 f4235k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private MotionEvent f4236l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final b f4237m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final View.OnLayoutChangeListener f4238n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final g1.c f4239o;

    /* JADX INFO: compiled from: PreviewView.java */
    class a implements g1.c {
        a() {
        }

        public static /* synthetic */ void c(a aVar, androidx.camera.view.e eVar, e0 e0Var) {
            if (i.a(m.this.f4231g, eVar, null)) {
                eVar.i(f.IDLE);
            }
            eVar.f();
            e0Var.c().c(eVar);
        }

        public static /* synthetic */ void d(a aVar, e0 e0Var, z1 z1Var, z1.h hVar) {
            m mVar;
            n nVar;
            aVar.getClass();
            y0.a("PreviewView", "Preview transformation info updated. " + hVar);
            m.this.f4228d.r(hVar, z1Var.p(), e0Var.m().h() == 0);
            if (hVar.d() == -1 || ((nVar = (mVar = m.this).f4226b) != null && (nVar instanceof w))) {
                m.this.f4229e = true;
            } else {
                mVar.f4229e = false;
            }
            m.this.d();
        }

        @Override // b1.g1.c
        public void a(final z1 z1Var) {
            n wVar;
            if (!j1.v.d()) {
                b7.a.i(m.this.getContext()).execute(new Runnable() { // from class: androidx.camera.view.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        m.this.f4239o.a(z1Var);
                    }
                });
                return;
            }
            y0.a("PreviewView", "Surface requested by Preview.");
            final e0 e0VarM = z1Var.m();
            m.this.f4235k = e0VarM.m();
            m.this.f4233i.c(e0VarM.m().g());
            z1Var.u(b7.a.i(m.this.getContext()), new z1.i() { // from class: androidx.camera.view.k
                @Override // b1.z1.i
                public final void a(z1.h hVar) {
                    m.a.d(this.f4218a, e0VarM, z1Var, hVar);
                }
            });
            m mVar = m.this;
            if (!m.e(mVar.f4226b, z1Var, mVar.f4225a)) {
                m mVar2 = m.this;
                if (m.f(z1Var, mVar2.f4225a)) {
                    m mVar3 = m.this;
                    wVar = new d0(mVar3, mVar3.f4228d);
                } else {
                    m mVar4 = m.this;
                    wVar = new w(mVar4, mVar4.f4228d);
                }
                mVar2.f4226b = wVar;
            }
            i1.d0 d0VarM = e0VarM.m();
            m mVar5 = m.this;
            final androidx.camera.view.e eVar = new androidx.camera.view.e(d0VarM, mVar5.f4230f, mVar5.f4226b);
            m.this.f4231g.set(eVar);
            e0VarM.c().a(b7.a.i(m.this.getContext()), eVar);
            m.this.f4226b.g(z1Var, new n.a() { // from class: androidx.camera.view.l
                @Override // androidx.camera.view.n.a
                public final void a() {
                    m.a.c(this.f4221a, eVar, e0VarM);
                }
            });
            m mVar6 = m.this;
            if (mVar6.indexOfChild(mVar6.f4227c) == -1) {
                m mVar7 = m.this;
                mVar7.addView(mVar7.f4227c);
            }
            m.this.getClass();
        }
    }

    /* JADX INFO: compiled from: PreviewView.java */
    public enum c {
        PERFORMANCE(0),
        COMPATIBLE(1);

        private final int mId;

        c(int i11) {
            this.mId = i11;
        }

        static c b(int i11) {
            for (c cVar : values()) {
                if (cVar.mId == i11) {
                    return cVar;
                }
            }
            throw new IllegalArgumentException("Unknown implementation mode id " + i11);
        }

        int c() {
            return this.mId;
        }
    }

    /* JADX INFO: compiled from: PreviewView.java */
    public interface d {
    }

    /* JADX INFO: compiled from: PreviewView.java */
    public enum e {
        FILL_START(0),
        FILL_CENTER(1),
        FILL_END(2),
        FIT_START(3),
        FIT_CENTER(4),
        FIT_END(5);

        private final int mId;

        e(int i11) {
            this.mId = i11;
        }

        static e b(int i11) {
            for (e eVar : values()) {
                if (eVar.mId == i11) {
                    return eVar;
                }
            }
            throw new IllegalArgumentException("Unknown scale type id " + i11);
        }

        int c() {
            return this.mId;
        }
    }

    /* JADX INFO: compiled from: PreviewView.java */
    public enum f {
        IDLE,
        STREAMING
    }

    public m(Context context) {
        this(context, null);
    }

    public static /* synthetic */ void a(m mVar, View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        mVar.getClass();
        if (i13 - i11 == i17 - i15 && i14 - i12 == i18 - i16) {
            return;
        }
        mVar.d();
        mVar.b(true);
    }

    private void b(boolean z11) {
        j1.v.b();
        getViewPort();
    }

    static boolean e(n nVar, z1 z1Var, c cVar) {
        return (nVar instanceof w) && !f(z1Var, cVar);
    }

    static boolean f(z1 z1Var, c cVar) {
        boolean zEquals = z1Var.m().m().q().equals("androidx.camera.camera2.legacy");
        boolean z11 = (androidx.camera.view.internal.compat.quirk.a.b(SurfaceViewStretchedQuirk.class) == null && androidx.camera.view.internal.compat.quirk.a.b(SurfaceViewNotCroppedByParentQuirk.class) == null) ? false : true;
        if (Build.VERSION.SDK_INT <= 24 || zEquals || z11) {
            return true;
        }
        int iOrdinal = cVar.ordinal();
        if (iOrdinal == 0) {
            return false;
        }
        if (iOrdinal == 1) {
            return true;
        }
        throw new IllegalArgumentException("Invalid implementation mode: " + cVar);
    }

    private DisplayManager getDisplayManager() {
        Context context = getContext();
        if (context == null) {
            return null;
        }
        return (DisplayManager) context.getSystemService("display");
    }

    private p0.j getScreenFlashInternal() {
        return this.f4227c.getScreenFlash();
    }

    private int getViewPortScaleType() {
        int iOrdinal = getScaleType().ordinal();
        if (iOrdinal == 0) {
            return 0;
        }
        int i11 = 1;
        if (iOrdinal != 1) {
            i11 = 2;
            if (iOrdinal != 2) {
                i11 = 3;
                if (iOrdinal != 3 && iOrdinal != 4 && iOrdinal != 5) {
                    throw new IllegalStateException("Unexpected scale type: " + getScaleType());
                }
            }
        }
        return i11;
    }

    private void setScreenFlashUiInfo(p0.j jVar) {
        y0.a("PreviewView", "setScreenFlashUiInfo: mCameraController is null!");
    }

    public b2 c(int i11) {
        j1.v.b();
        if (getWidth() == 0 || getHeight() == 0) {
            return null;
        }
        return new b2.a(new Rational(getWidth(), getHeight()), i11).c(getViewPortScaleType()).b(getLayoutDirection()).a();
    }

    void d() {
        j1.v.b();
        if (this.f4226b != null) {
            i();
            this.f4226b.h();
        }
        this.f4233i.b(new Size(getWidth(), getHeight()), getLayoutDirection());
    }

    void g() {
        DisplayManager displayManager = getDisplayManager();
        if (displayManager == null) {
            return;
        }
        displayManager.registerDisplayListener(this.f4237m, new Handler(Looper.getMainLooper()));
    }

    public Bitmap getBitmap() {
        j1.v.b();
        n nVar = this.f4226b;
        if (nVar == null) {
            return null;
        }
        return nVar.a();
    }

    public androidx.camera.view.a getController() {
        j1.v.b();
        return null;
    }

    Display getDefaultDisplay() {
        if (getDisplay() == null) {
            return null;
        }
        Display display = getDisplayManager().getDisplay(0);
        return display != null ? display : getDisplay();
    }

    public c getImplementationMode() {
        j1.v.b();
        return this.f4225a;
    }

    public b1 getMeteringPointFactory() {
        j1.v.b();
        return this.f4233i;
    }

    public d2.a getOutputTransform() {
        Matrix matrixJ;
        j1.v.b();
        try {
            matrixJ = this.f4228d.j(new Size(getWidth(), getHeight()), getLayoutDirection());
        } catch (IllegalStateException unused) {
            matrixJ = null;
        }
        Rect rectI = this.f4228d.i();
        if (matrixJ == null || rectI == null) {
            y0.a("PreviewView", "Transform info is not ready");
            return null;
        }
        matrixJ.preConcat(j1.w.b(rectI));
        if (this.f4226b instanceof d0) {
            matrixJ.postConcat(getMatrix());
        } else if (!getMatrix().isIdentity()) {
            y0.l("PreviewView", "PreviewView needs to be in COMPATIBLE mode for the transform to work correctly.");
        }
        return new d2.a(matrixJ, new Size(rectI.width(), rectI.height()));
    }

    public AbstractC1396f0<f> getPreviewStreamState() {
        return this.f4230f;
    }

    public e getScaleType() {
        j1.v.b();
        return this.f4228d.g();
    }

    public p0.j getScreenFlash() {
        return getScreenFlashInternal();
    }

    public Matrix getSensorToViewTransform() {
        j1.v.b();
        if (getWidth() == 0 || getHeight() == 0) {
            return null;
        }
        return this.f4228d.h(new Size(getWidth(), getHeight()), getLayoutDirection());
    }

    public g1.c getSurfaceProvider() {
        j1.v.b();
        return this.f4239o;
    }

    public b2 getViewPort() {
        j1.v.b();
        Display defaultDisplay = getDefaultDisplay();
        if (defaultDisplay == null) {
            return null;
        }
        return c(defaultDisplay.getRotation());
    }

    void h() {
        DisplayManager displayManager = getDisplayManager();
        if (displayManager == null) {
            return;
        }
        displayManager.unregisterDisplayListener(this.f4237m);
    }

    void i() {
        Display defaultDisplay;
        i1.d0 d0Var;
        if (!this.f4229e || (defaultDisplay = getDefaultDisplay()) == null || (d0Var = this.f4235k) == null) {
            return;
        }
        this.f4228d.o(d0Var.r(defaultDisplay.getRotation()), defaultDisplay.getRotation());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!isInEditMode()) {
            g();
        }
        addOnLayoutChangeListener(this.f4238n);
        n nVar = this.f4226b;
        if (nVar != null) {
            nVar.d();
        }
        b(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeOnLayoutChangeListener(this.f4238n);
        n nVar = this.f4226b;
        if (nVar != null) {
            nVar.e();
        }
        if (isInEditMode()) {
            return;
        }
        h();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean performClick() {
        this.f4236l = null;
        return super.performClick();
    }

    public void setController(androidx.camera.view.a aVar) {
        j1.v.b();
        b(false);
        setScreenFlashUiInfo(getScreenFlashInternal());
    }

    public void setFrameUpdateListener(Executor executor, d dVar) {
        if (this.f4225a == c.PERFORMANCE) {
            throw new IllegalArgumentException("PERFORMANCE mode doesn't support frame update listener");
        }
        this.f4232h = executor;
        n nVar = this.f4226b;
        if (nVar != null) {
            nVar.i(executor, dVar);
        }
    }

    public void setImplementationMode(c cVar) {
        j1.v.b();
        this.f4225a = cVar;
        c cVar2 = c.PERFORMANCE;
    }

    public void setScaleType(e eVar) {
        j1.v.b();
        this.f4228d.q(eVar);
        d();
        b(false);
    }

    public void setScreenFlashOverlayColor(int i11) {
        this.f4227c.setBackgroundColor(i11);
    }

    public void setScreenFlashWindow(Window window) {
        j1.v.b();
        this.f4227c.setScreenFlashWindow(window);
        setScreenFlashUiInfo(getScreenFlashInternal());
    }

    public m(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public m(Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }

    public m(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        c cVar = f4224p;
        this.f4225a = cVar;
        androidx.camera.view.f fVar = new androidx.camera.view.f();
        this.f4228d = fVar;
        this.f4229e = true;
        this.f4230f = new k0<>(f.IDLE);
        this.f4231g = new AtomicReference<>();
        this.f4233i = new o(fVar);
        this.f4237m = new b();
        this.f4238n = new View.OnLayoutChangeListener() { // from class: androidx.camera.view.g
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i21) {
                m.a(this.f4213a, view, i13, i14, i15, i16, i17, i18, i19, i21);
            }
        };
        this.f4239o = new a();
        j1.v.b();
        Resources.Theme theme = context.getTheme();
        int[] iArr = p.f4250a;
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, iArr, i11, i12);
        ViewCompat.h0(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, i11, i12);
        try {
            setScaleType(e.b(typedArrayObtainStyledAttributes.getInteger(p.f4252c, fVar.g().c())));
            setImplementationMode(c.b(typedArrayObtainStyledAttributes.getInteger(p.f4251b, cVar.c())));
            typedArrayObtainStyledAttributes.recycle();
            this.f4234j = new b2.a(context, new a.b() { // from class: androidx.camera.view.h
            });
            if (getBackground() == null) {
                setBackgroundColor(b7.a.d(getContext(), R.color.black));
            }
            s sVar = new s(context);
            this.f4227c = sVar;
            sVar.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    /* JADX INFO: compiled from: PreviewView.java */
    class b implements DisplayManager.DisplayListener {
        b() {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i11) {
            Display defaultDisplay = m.this.getDefaultDisplay();
            if (defaultDisplay == null || defaultDisplay.getDisplayId() != i11) {
                return;
            }
            m.this.d();
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i11) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i11) {
        }
    }
}
