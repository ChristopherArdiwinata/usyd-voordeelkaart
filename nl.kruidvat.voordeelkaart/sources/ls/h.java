package ls;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Property;
import android.view.RoundedCorner;
import android.view.View;
import android.view.WindowInsets;
import androidx.annotation.NonNull;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.z;

/* JADX INFO: compiled from: MaterialMainContainerBackHelper.java */
/* JADX INFO: loaded from: classes4.dex */
public class h extends ls.a<View> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f48820g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float f48821h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f48822i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Rect f48823j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Rect f48824k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float[] f48825l;

    /* JADX INFO: compiled from: MaterialMainContainerBackHelper.java */
    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f48826a;

        a(View view) {
            this.f48826a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            View view = this.f48826a;
            if (view != null) {
                view.setVisibility(0);
            }
        }
    }

    public h(@NonNull View view) {
        super(view);
        Resources resources = view.getResources();
        this.f48820g = resources.getDimension(xr.e.f87898l);
        this.f48821h = resources.getDimension(xr.e.f87896k);
    }

    private float[] h() {
        WindowInsets rootWindowInsets;
        if (Build.VERSION.SDK_INT < 31 || (rootWindowInsets = this.f48804b.getRootWindowInsets()) == null) {
            return new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
        }
        DisplayMetrics displayMetrics = this.f48804b.getResources().getDisplayMetrics();
        int i11 = displayMetrics.widthPixels;
        int i12 = displayMetrics.heightPixels;
        int[] iArr = new int[2];
        this.f48804b.getLocationOnScreen(iArr);
        int i13 = iArr[0];
        int i14 = iArr[1];
        int width = this.f48804b.getWidth();
        int height = this.f48804b.getHeight();
        int iQ = (i13 == 0 && i14 == 0) ? q(rootWindowInsets, 0) : 0;
        int i15 = width + i13;
        int iQ2 = (i15 < i11 || i14 != 0) ? 0 : q(rootWindowInsets, 1);
        int iQ3 = (i15 < i11 || i14 + height < i12) ? 0 : q(rootWindowInsets, 2);
        int iQ4 = (i13 != 0 || i14 + height < i12) ? 0 : q(rootWindowInsets, 3);
        float f11 = iQ;
        float f12 = iQ2;
        float f13 = iQ3;
        float f14 = iQ4;
        return new float[]{f11, f11, f12, f12, f13, f13, f14, f14};
    }

    @NonNull
    private ValueAnimator k(final ClippableRoundedCornerLayout clippableRoundedCornerLayout) {
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new TypeEvaluator() { // from class: ls.f
            @Override // android.animation.TypeEvaluator
            public final Object evaluate(float f11, Object obj, Object obj2) {
                return h.s((float[]) obj, (float[]) obj2, f11);
            }
        }, clippableRoundedCornerLayout.getCornerRadii(), n());
        valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ls.g
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                clippableRoundedCornerLayout.e((float[]) valueAnimator.getAnimatedValue());
            }
        });
        return valueAnimatorOfObject;
    }

    @NonNull
    private AnimatorSet l(View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.f48804b, (Property<V, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.f48804b, (Property<V, Float>) View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(this.f48804b, (Property<V, Float>) View.TRANSLATION_X, 0.0f), ObjectAnimator.ofFloat(this.f48804b, (Property<V, Float>) View.TRANSLATION_Y, 0.0f));
        animatorSet.addListener(new a(view));
        return animatorSet;
    }

    private int q(WindowInsets windowInsets, int i11) {
        RoundedCorner roundedCorner = windowInsets.getRoundedCorner(i11);
        if (roundedCorner != null) {
            return roundedCorner.getRadius();
        }
        return 0;
    }

    private static float[] r(float[] fArr, float f11, float f12) {
        return new float[]{yr.b.a(fArr[0], f11, f12), yr.b.a(fArr[1], f11, f12), yr.b.a(fArr[2], f11, f12), yr.b.a(fArr[3], f11, f12), yr.b.a(fArr[4], f11, f12), yr.b.a(fArr[5], f11, f12), yr.b.a(fArr[6], f11, f12), yr.b.a(fArr[7], f11, f12)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static float[] s(float[] fArr, float[] fArr2, float f11) {
        return new float[]{yr.b.a(fArr[0], fArr2[0], f11), yr.b.a(fArr[1], fArr2[1], f11), yr.b.a(fArr[2], fArr2[2], f11), yr.b.a(fArr[3], fArr2[3], f11), yr.b.a(fArr[4], fArr2[4], f11), yr.b.a(fArr[5], fArr2[5], f11), yr.b.a(fArr[6], fArr2[6], f11), yr.b.a(fArr[7], fArr2[7], f11)};
    }

    private void t() {
        this.f48822i = 0.0f;
        this.f48823j = null;
        this.f48824k = null;
    }

    public void i(View view) {
        if (super.b() == null) {
            return;
        }
        AnimatorSet animatorSetL = l(view);
        V v11 = this.f48804b;
        if (v11 instanceof ClippableRoundedCornerLayout) {
            animatorSetL.playTogether(k((ClippableRoundedCornerLayout) v11));
        }
        animatorSetL.setDuration(this.f48807e);
        animatorSetL.start();
        t();
    }

    public void j() {
        this.f48825l = null;
    }

    public void m(long j11, View view) {
        AnimatorSet animatorSetL = l(view);
        animatorSetL.setDuration(j11);
        animatorSetL.start();
        t();
    }

    @NonNull
    public float[] n() {
        if (this.f48825l == null) {
            this.f48825l = h();
        }
        return this.f48825l;
    }

    public Rect o() {
        return this.f48824k;
    }

    public Rect p() {
        return this.f48823j;
    }

    public void u(float f11, View view) {
        this.f48823j = z.c(this.f48804b);
        if (view != null) {
            this.f48824k = z.b(this.f48804b, view);
        }
        this.f48822i = f11;
    }

    public void v(@NonNull androidx.view.b bVar, View view) {
        super.d(bVar);
        u(bVar.getTouchY(), view);
    }

    public void w(float f11, boolean z11, float f12, float f13) {
        float fA = a(f11);
        float width = this.f48804b.getWidth();
        float height = this.f48804b.getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        float fA2 = yr.b.a(1.0f, 0.9f, fA);
        float fA3 = yr.b.a(0.0f, Math.max(0.0f, ((width - (0.9f * width)) / 2.0f) - this.f48820g), fA) * (z11 ? 1 : -1);
        float fMin = Math.min(Math.max(0.0f, ((height - (fA2 * height)) / 2.0f) - this.f48820g), this.f48821h);
        float f14 = f12 - this.f48822i;
        float fA4 = yr.b.a(0.0f, fMin, Math.abs(f14) / height) * Math.signum(f14);
        if (Float.isNaN(fA2) || Float.isNaN(fA3) || Float.isNaN(fA4)) {
            return;
        }
        this.f48804b.setScaleX(fA2);
        this.f48804b.setScaleY(fA2);
        this.f48804b.setTranslationX(fA3);
        this.f48804b.setTranslationY(fA4);
        V v11 = this.f48804b;
        if (v11 instanceof ClippableRoundedCornerLayout) {
            ((ClippableRoundedCornerLayout) v11).e(r(n(), f13, fA));
        }
    }

    public void x(@NonNull androidx.view.b bVar, View view, float f11) {
        if (super.e(bVar) == null) {
            return;
        }
        if (view != null && view.getVisibility() != 4) {
            view.setVisibility(4);
        }
        w(bVar.getProgress(), bVar.getSwipeEdge() == 0, bVar.getTouchY(), f11);
    }
}
