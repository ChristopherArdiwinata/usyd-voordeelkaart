package androidx.core.view;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: OneShotPreDrawListener.java */
/* JADX INFO: loaded from: classes.dex */
public final class e0 implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f6623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ViewTreeObserver f6624b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Runnable f6625c;

    private e0(View view, Runnable runnable) {
        this.f6623a = view;
        this.f6624b = view.getViewTreeObserver();
        this.f6625c = runnable;
    }

    public static e0 a(View view, Runnable runnable) {
        if (view == null) {
            throw new NullPointerException("view == null");
        }
        if (runnable == null) {
            throw new NullPointerException("runnable == null");
        }
        e0 e0Var = new e0(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(e0Var);
        view.addOnAttachStateChangeListener(e0Var);
        return e0Var;
    }

    public void b() {
        if (this.f6624b.isAlive()) {
            this.f6624b.removeOnPreDrawListener(this);
        } else {
            this.f6623a.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.f6623a.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        b();
        this.f6625c.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.f6624b = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        b();
    }
}
