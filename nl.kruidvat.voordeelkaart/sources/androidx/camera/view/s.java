package androidx.camera.view;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import b1.p0;
import b1.y0;
import java.util.Objects;

/* JADX INFO: compiled from: ScreenFlashView.java */
/* JADX INFO: loaded from: classes.dex */
public final class s extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Window f4255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p0.j f4256b;

    /* JADX INFO: compiled from: ScreenFlashView.java */
    class a implements p0.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private float f4257a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ValueAnimator f4258b;

        a() {
        }

        @Override // b1.p0.j
        public void a(long j11, final p0.k kVar) {
            y0.a("ScreenFlashView", "ScreenFlash#apply");
            this.f4257a = s.this.getBrightness();
            s.this.setBrightness(1.0f);
            ValueAnimator valueAnimator = this.f4258b;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            s sVar = s.this;
            Objects.requireNonNull(kVar);
            this.f4258b = sVar.e(new Runnable() { // from class: androidx.camera.view.r
                @Override // java.lang.Runnable
                public final void run() {
                    kVar.a();
                }
            });
        }

        @Override // b1.p0.j
        public void clear() {
            y0.a("ScreenFlashView", "ScreenFlash#clear");
            ValueAnimator valueAnimator = this.f4258b;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.f4258b = null;
            }
            s.this.setAlpha(0.0f);
            s.this.setBrightness(this.f4257a);
        }
    }

    public s(Context context) {
        this(context, null);
    }

    public static /* synthetic */ void a(s sVar, ValueAnimator valueAnimator) {
        sVar.getClass();
        y0.a("ScreenFlashView", "animateToFullOpacity: value = " + ((Float) valueAnimator.getAnimatedValue()).floatValue());
        sVar.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ValueAnimator e(Runnable runnable) {
        y0.a("ScreenFlashView", "animateToFullOpacity");
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(getVisibilityRampUpAnimationDurationMillis());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.camera.view.q
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                s.a(this.f4253a, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new b(runnable));
        valueAnimatorOfFloat.start();
        return valueAnimatorOfFloat;
    }

    private void f(Window window) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("updateScreenFlash: is new window null = ");
        sb2.append(window == null);
        sb2.append(",  is new window same as previous = ");
        sb2.append(window == this.f4255a);
        y0.a("ScreenFlashView", sb2.toString());
        if (this.f4255a != window) {
            this.f4256b = window == null ? null : new a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getBrightness() {
        Window window = this.f4255a;
        if (window != null) {
            return window.getAttributes().screenBrightness;
        }
        y0.c("ScreenFlashView", "setBrightness: mScreenFlashWindow is null!");
        return Float.NaN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBrightness(float f11) {
        if (this.f4255a == null) {
            y0.c("ScreenFlashView", "setBrightness: mScreenFlashWindow is null!");
            return;
        }
        if (Float.isNaN(f11)) {
            y0.c("ScreenFlashView", "setBrightness: value is NaN!");
            return;
        }
        WindowManager.LayoutParams attributes = this.f4255a.getAttributes();
        attributes.screenBrightness = f11;
        this.f4255a.setAttributes(attributes);
        y0.a("ScreenFlashView", "Brightness set to " + attributes.screenBrightness);
    }

    private void setScreenFlashUiInfo(p0.j jVar) {
        y0.a("ScreenFlashView", "setScreenFlashUiInfo: mCameraController is null!");
    }

    public p0.j getScreenFlash() {
        return this.f4256b;
    }

    public long getVisibilityRampUpAnimationDurationMillis() {
        return 1000L;
    }

    public void setController(androidx.camera.view.a aVar) {
        j1.v.b();
    }

    public void setScreenFlashWindow(Window window) {
        j1.v.b();
        f(window);
        this.f4255a = window;
        setScreenFlashUiInfo(getScreenFlash());
    }

    public s(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public s(Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }

    public s(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        setBackgroundColor(-1);
        setAlpha(0.0f);
        setElevation(Float.MAX_VALUE);
    }

    /* JADX INFO: compiled from: ScreenFlashView.java */
    class b implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f4260a;

        b(Runnable runnable) {
            this.f4260a = runnable;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            y0.a("ScreenFlashView", "ScreenFlash#apply: onAnimationEnd");
            Runnable runnable = this.f4260a;
            if (runnable != null) {
                runnable.run();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }
}
