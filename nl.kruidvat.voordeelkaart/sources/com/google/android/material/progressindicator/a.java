package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import com.google.android.material.internal.w;
import com.google.android.material.progressindicator.b;
import java.util.Arrays;

/* JADX INFO: compiled from: BaseProgressIndicator.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a<S extends com.google.android.material.progressindicator.b> extends ProgressBar {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final int f17957p = xr.k.f88052z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    S f17958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f17959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f17960c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f17961d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f17962e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f17963f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f17964g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    ms.a f17965h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f17966i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f17967j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    boolean f17968k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Runnable f17969l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Runnable f17970m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final androidx.vectordrawable.graphics.drawable.b f17971n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final androidx.vectordrawable.graphics.drawable.b f17972o;

    /* JADX INFO: renamed from: com.google.android.material.progressindicator.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BaseProgressIndicator.java */
    class RunnableC0258a implements Runnable {
        RunnableC0258a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.k();
        }
    }

    /* JADX INFO: compiled from: BaseProgressIndicator.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.j();
            a.this.f17964g = -1L;
        }
    }

    /* JADX INFO: compiled from: BaseProgressIndicator.java */
    class c extends androidx.vectordrawable.graphics.drawable.b {
        c() {
        }

        @Override // androidx.vectordrawable.graphics.drawable.b
        public void b(Drawable drawable) {
            a.this.setIndeterminate(false);
            a aVar = a.this;
            aVar.setProgressCompat(aVar.f17959b, a.this.f17960c);
        }
    }

    /* JADX INFO: compiled from: BaseProgressIndicator.java */
    class d extends androidx.vectordrawable.graphics.drawable.b {
        d() {
        }

        @Override // androidx.vectordrawable.graphics.drawable.b
        public void b(Drawable drawable) {
            super.b(drawable);
            if (a.this.f17966i) {
                return;
            }
            a aVar = a.this;
            aVar.setVisibility(aVar.f17967j);
        }
    }

    protected a(@NonNull Context context, AttributeSet attributeSet, int i11, int i12) {
        super(ts.a.d(context, attributeSet, i11, f17957p), attributeSet, i11);
        this.f17964g = -1L;
        this.f17966i = false;
        this.f17967j = 4;
        this.f17969l = new RunnableC0258a();
        this.f17970m = new b();
        this.f17971n = new c();
        this.f17972o = new d();
        Context context2 = getContext();
        this.f17958a = (S) i(context2, attributeSet);
        TypedArray typedArrayI = w.i(context2, attributeSet, xr.l.f88213q, i11, i12, new int[0]);
        this.f17962e = typedArrayI.getInt(xr.l.f88276x, -1);
        this.f17963f = Math.min(typedArrayI.getInt(xr.l.f88258v, -1), 1000);
        typedArrayI.recycle();
        this.f17965h = new ms.a();
        this.f17961d = true;
    }

    private j<S> getCurrentDrawingDelegate() {
        if (isIndeterminate()) {
            if (getIndeterminateDrawable() == null) {
                return null;
            }
            return getIndeterminateDrawable().y();
        }
        if (getProgressDrawable() == null) {
            return null;
        }
        return getProgressDrawable().D();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        ((i) getCurrentDrawable()).s(false, false, true);
        if (m()) {
            setVisibility(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        if (this.f17963f > 0) {
            this.f17964g = SystemClock.uptimeMillis();
        }
        setVisibility(0);
    }

    private boolean m() {
        if (getProgressDrawable() == null || !getProgressDrawable().isVisible()) {
            return getIndeterminateDrawable() == null || !getIndeterminateDrawable().isVisible();
        }
        return false;
    }

    private void n() {
        o();
        if (getProgressDrawable() != null) {
            getProgressDrawable().o(this.f17972o);
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().o(this.f17972o);
        }
    }

    private void p() {
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().u(this.f17972o);
            getIndeterminateDrawable().x().h();
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().u(this.f17972o);
        }
    }

    @Override // android.widget.ProgressBar
    public Drawable getCurrentDrawable() {
        return isIndeterminate() ? getIndeterminateDrawable() : getProgressDrawable();
    }

    public int getHideAnimationBehavior() {
        return this.f17958a.f17984h;
    }

    @NonNull
    public int[] getIndicatorColor() {
        return this.f17958a.f17981e;
    }

    public int getIndicatorTrackGapSize() {
        return this.f17958a.f17985i;
    }

    public int getShowAnimationBehavior() {
        return this.f17958a.f17983g;
    }

    public int getTrackColor() {
        return this.f17958a.f17982f;
    }

    public int getTrackCornerRadius() {
        return this.f17958a.f17978b;
    }

    public float getTrackCornerRadiusFraction() {
        return this.f17958a.f17979c;
    }

    public int getTrackThickness() {
        return this.f17958a.f17977a;
    }

    public int getWaveAmplitude() {
        return this.f17958a.f17988l;
    }

    public int getWaveSpeed() {
        return this.f17958a.f17989m;
    }

    public int getWavelengthDeterminate() {
        return this.f17958a.f17986j;
    }

    public int getWavelengthIndeterminate() {
        return this.f17958a.f17987k;
    }

    protected void h(boolean z11) {
        if (this.f17961d) {
            ((i) getCurrentDrawable()).s(q(), false, z11);
        }
    }

    abstract S i(@NonNull Context context, @NonNull AttributeSet attributeSet);

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        if (getCurrentDrawable() != null) {
            getCurrentDrawable().invalidateSelf();
        }
    }

    boolean l() {
        View view = this;
        while (view.getVisibility() == 0) {
            Object parent = view.getParent();
            if (parent == null) {
                return getWindowVisibility() == 0;
            }
            if (!(parent instanceof View)) {
                return true;
            }
            view = (View) parent;
        }
        return false;
    }

    void o() {
        if (getProgressDrawable() == null || getIndeterminateDrawable() == null) {
            return;
        }
        getIndeterminateDrawable().x().d(this.f17971n);
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        n();
        if (q()) {
            k();
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.f17970m);
        removeCallbacks(this.f17969l);
        ((i) getCurrentDrawable()).j();
        p();
        super.onDetachedFromWindow();
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected synchronized void onDraw(@NonNull Canvas canvas) {
        try {
            int iSave = canvas.save();
            if (getPaddingLeft() != 0 || getPaddingTop() != 0) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            if (getPaddingRight() != 0 || getPaddingBottom() != 0) {
                canvas.clipRect(0, 0, getWidth() - (getPaddingLeft() + getPaddingRight()), getHeight() - (getPaddingTop() + getPaddingBottom()));
            }
            getCurrentDrawable().draw(canvas);
            canvas.restoreToCount(iSave);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        getCurrentDrawingDelegate().g();
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected synchronized void onMeasure(int i11, int i12) {
        try {
            j<S> currentDrawingDelegate = getCurrentDrawingDelegate();
            if (currentDrawingDelegate == null) {
                return;
            }
            setMeasuredDimension(currentDrawingDelegate.f() < 0 ? View.getDefaultSize(getSuggestedMinimumWidth(), i11) : currentDrawingDelegate.f() + getPaddingLeft() + getPaddingRight(), currentDrawingDelegate.e() < 0 ? View.getDefaultSize(getSuggestedMinimumHeight(), i12) : currentDrawingDelegate.e() + getPaddingTop() + getPaddingBottom());
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.view.View
    protected void onVisibilityChanged(@NonNull View view, int i11) {
        super.onVisibilityChanged(view, i11);
        h(i11 == 0);
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i11) {
        super.onWindowVisibilityChanged(i11);
        h(false);
    }

    boolean q() {
        return isAttachedToWindow() && getWindowVisibility() == 0 && l();
    }

    public void setAnimatorDurationScaleProvider(@NonNull ms.a aVar) {
        this.f17965h = aVar;
        if (getProgressDrawable() != null) {
            getProgressDrawable().f18045c = aVar;
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().f18045c = aVar;
        }
    }

    public void setHideAnimationBehavior(int i11) {
        this.f17958a.f17984h = i11;
        invalidate();
    }

    @Override // android.widget.ProgressBar
    public synchronized void setIndeterminate(boolean z11) {
        try {
            if (z11 == isIndeterminate()) {
                return;
            }
            i iVar = (i) getCurrentDrawable();
            if (iVar != null) {
                iVar.j();
            }
            super.setIndeterminate(z11);
            i iVar2 = (i) getCurrentDrawable();
            if (iVar2 != null) {
                iVar2.s(q(), false, false);
            }
            if ((iVar2 instanceof l) && q()) {
                ((l) iVar2).x().g();
            }
            this.f17966i = false;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void setIndeterminateAnimatorDurationScale(float f11) {
        S s11 = this.f17958a;
        if (s11.f17990n != f11) {
            s11.f17990n = f11;
            getIndeterminateDrawable().x().c();
        }
    }

    @Override // android.widget.ProgressBar
    public void setIndeterminateDrawable(Drawable drawable) {
        if (drawable instanceof l) {
            ((i) drawable).j();
            super.setIndeterminateDrawable(drawable);
        } else {
            if (this.f17968k) {
                throw new IllegalArgumentException("Cannot set framework drawable as indeterminate drawable.");
            }
            super.setIndeterminateDrawable(drawable);
        }
    }

    public void setIndicatorColor(int... iArr) {
        if (iArr.length == 0) {
            iArr = new int[]{gs.a.b(getContext(), h0.a.A, -1)};
        }
        if (Arrays.equals(getIndicatorColor(), iArr)) {
            return;
        }
        this.f17958a.f17981e = iArr;
        getIndeterminateDrawable().x().c();
        invalidate();
    }

    public void setIndicatorTrackGapSize(int i11) {
        S s11 = this.f17958a;
        if (s11.f17985i != i11) {
            s11.f17985i = i11;
            s11.h();
            invalidate();
        }
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int i11) {
        if (isIndeterminate()) {
            return;
        }
        setProgressCompat(i11, false);
    }

    public void setProgressCompat(int i11, boolean z11) {
        if (!isIndeterminate()) {
            super.setProgress(i11);
            if (getProgressDrawable() == null || z11) {
                return;
            }
            getProgressDrawable().jumpToCurrentState();
            return;
        }
        if (getProgressDrawable() != null) {
            this.f17959b = i11;
            this.f17960c = z11;
            this.f17966i = true;
            if (!getIndeterminateDrawable().isVisible() || this.f17965h.a(getContext().getContentResolver()) == 0.0f) {
                this.f17971n.b(getIndeterminateDrawable());
            } else {
                getIndeterminateDrawable().x().f();
            }
        }
    }

    @Override // android.widget.ProgressBar
    public void setProgressDrawable(Drawable drawable) {
        if (!(drawable instanceof h)) {
            if (this.f17968k) {
                throw new IllegalArgumentException("Cannot set framework drawable as progress drawable.");
            }
            super.setProgressDrawable(drawable);
        } else {
            h hVar = (h) drawable;
            hVar.j();
            super.setProgressDrawable(hVar);
            hVar.L(getProgress() / getMax());
        }
    }

    public void setShowAnimationBehavior(int i11) {
        this.f17958a.f17983g = i11;
        invalidate();
    }

    public void setTrackColor(int i11) {
        S s11 = this.f17958a;
        if (s11.f17982f != i11) {
            s11.f17982f = i11;
            invalidate();
        }
    }

    public void setTrackCornerRadius(int i11) {
        S s11 = this.f17958a;
        if (s11.f17978b != i11) {
            s11.f17978b = Math.min(i11, s11.f17977a / 2);
            this.f17958a.f17980d = false;
            invalidate();
        }
    }

    public void setTrackCornerRadiusFraction(float f11) {
        S s11 = this.f17958a;
        if (s11.f17979c != f11) {
            s11.f17979c = Math.min(f11, 0.5f);
            this.f17958a.f17980d = true;
            invalidate();
        }
    }

    public void setTrackThickness(int i11) {
        S s11 = this.f17958a;
        if (s11.f17977a != i11) {
            s11.f17977a = i11;
            requestLayout();
        }
    }

    public void setVisibilityAfterHide(int i11) {
        if (i11 != 0 && i11 != 4 && i11 != 8) {
            throw new IllegalArgumentException("The component's visibility must be one of VISIBLE, INVISIBLE, and GONE defined in View.");
        }
        this.f17967j = i11;
    }

    public void setWaveAmplitude(int i11) {
        S s11 = this.f17958a;
        if (s11.f17988l != i11) {
            s11.f17988l = Math.abs(i11);
            requestLayout();
        }
    }

    public void setWaveSpeed(int i11) {
        this.f17958a.f17989m = i11;
        getProgressDrawable().J(this.f17958a.f17989m != 0);
    }

    public void setWavelength(int i11) {
        setWavelengthDeterminate(i11);
        setWavelengthIndeterminate(i11);
    }

    public void setWavelengthDeterminate(int i11) {
        S s11 = this.f17958a;
        if (s11.f17986j != i11) {
            s11.f17986j = Math.abs(i11);
            if (isIndeterminate()) {
                return;
            }
            requestLayout();
        }
    }

    public void setWavelengthIndeterminate(int i11) {
        S s11 = this.f17958a;
        if (s11.f17987k != i11) {
            s11.f17987k = Math.abs(i11);
            if (isIndeterminate()) {
                requestLayout();
            }
        }
    }

    @Override // android.widget.ProgressBar
    public l<S> getIndeterminateDrawable() {
        return (l) super.getIndeterminateDrawable();
    }

    @Override // android.widget.ProgressBar
    public h<S> getProgressDrawable() {
        return (h) super.getProgressDrawable();
    }
}
