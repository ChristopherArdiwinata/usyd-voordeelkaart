package ls;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.util.Property;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: MaterialSideContainerBackHelper.java */
/* JADX INFO: loaded from: classes4.dex */
public class i extends ls.a<View> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f48828g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float f48829h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f48830i;

    /* JADX INFO: compiled from: MaterialSideContainerBackHelper.java */
    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f48831a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f48832b;

        a(boolean z11, int i11) {
            this.f48831a = z11;
            this.f48832b = i11;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            i.this.f48804b.setTranslationX(0.0f);
            i.this.k(0.0f, this.f48831a, this.f48832b);
        }
    }

    public i(@NonNull View view) {
        super(view);
        Resources resources = view.getResources();
        this.f48828g = resources.getDimension(xr.e.f87902n);
        this.f48829h = resources.getDimension(xr.e.f87900m);
        this.f48830i = resources.getDimension(xr.e.f87904o);
    }

    private boolean g(int i11, int i12) {
        return (Gravity.getAbsoluteGravity(i11, this.f48804b.getLayoutDirection()) & i12) == i12;
    }

    private int i(boolean z11) {
        ViewGroup.LayoutParams layoutParams = this.f48804b.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return 0;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return z11 ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
    }

    public void f() {
        if (super.b() == null) {
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.f48804b, (Property<V, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.f48804b, (Property<V, Float>) View.SCALE_Y, 1.0f));
        V v11 = this.f48804b;
        if (v11 instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) v11;
            for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
                animatorSet.playTogether(ObjectAnimator.ofFloat(viewGroup.getChildAt(i11), (Property<View, Float>) View.SCALE_Y, 1.0f));
            }
        }
        animatorSet.setDuration(this.f48807e);
        animatorSet.start();
    }

    public void h(@NonNull androidx.view.b bVar, int i11, Animator.AnimatorListener animatorListener, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        boolean z11 = bVar.getSwipeEdge() == 0;
        boolean zG = g(i11, 3);
        float width = (this.f48804b.getWidth() * this.f48804b.getScaleX()) + i(zG);
        V v11 = this.f48804b;
        Property property = View.TRANSLATION_X;
        if (zG) {
            width = -width;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(v11, (Property<V, Float>) property, width);
        if (animatorUpdateListener != null) {
            objectAnimatorOfFloat.addUpdateListener(animatorUpdateListener);
        }
        objectAnimatorOfFloat.setInterpolator(new t8.b());
        objectAnimatorOfFloat.setDuration(yr.b.c(this.f48805c, this.f48806d, bVar.getProgress()));
        objectAnimatorOfFloat.addListener(new a(z11, i11));
        if (animatorListener != null) {
            objectAnimatorOfFloat.addListener(animatorListener);
        }
        objectAnimatorOfFloat.start();
    }

    public void j(@NonNull androidx.view.b bVar) {
        super.d(bVar);
    }

    public void k(float f11, boolean z11, int i11) {
        float fA = a(f11);
        boolean zG = g(i11, 3);
        boolean z12 = z11 == zG;
        int width = this.f48804b.getWidth();
        int height = this.f48804b.getHeight();
        float f12 = width;
        if (f12 > 0.0f) {
            float f13 = height;
            if (f13 <= 0.0f) {
                return;
            }
            float f14 = this.f48828g / f12;
            float f15 = this.f48829h / f12;
            float f16 = this.f48830i / f13;
            V v11 = this.f48804b;
            if (zG) {
                f12 = 0.0f;
            }
            v11.setPivotX(f12);
            if (!z12) {
                f15 = -f14;
            }
            float fA2 = yr.b.a(0.0f, f15, fA);
            float f17 = fA2 + 1.0f;
            float fA3 = 1.0f - yr.b.a(0.0f, f16, fA);
            if (Float.isNaN(f17) || Float.isNaN(fA3)) {
                return;
            }
            this.f48804b.setScaleX(f17);
            this.f48804b.setScaleY(fA3);
            V v12 = this.f48804b;
            if (v12 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) v12;
                for (int i12 = 0; i12 < viewGroup.getChildCount(); i12++) {
                    View childAt = viewGroup.getChildAt(i12);
                    childAt.setPivotX(zG ? (width - childAt.getRight()) + childAt.getWidth() : -childAt.getLeft());
                    childAt.setPivotY(-childAt.getTop());
                    float f18 = z12 ? 1.0f - fA2 : 1.0f;
                    float f19 = fA3 != 0.0f ? (f17 / fA3) * f18 : 1.0f;
                    if (!Float.isNaN(f18) && !Float.isNaN(f19)) {
                        childAt.setScaleX(f18);
                        childAt.setScaleY(f19);
                    }
                }
            }
        }
    }

    public void l(@NonNull androidx.view.b bVar, int i11) {
        if (super.e(bVar) == null) {
            return;
        }
        k(bVar.getProgress(), bVar.getSwipeEdge() == 0, i11);
    }
}
