package ls;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: MaterialBottomContainerBackHelper.java */
/* JADX INFO: loaded from: classes4.dex */
public class e extends ls.a<View> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f48816g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float f48817h;

    /* JADX INFO: compiled from: MaterialBottomContainerBackHelper.java */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            e.this.f48804b.setTranslationY(0.0f);
            e.this.k(0.0f);
        }
    }

    public e(@NonNull View view) {
        super(view);
        Resources resources = view.getResources();
        this.f48816g = resources.getDimension(xr.e.f87892i);
        this.f48817h = resources.getDimension(xr.e.f87894j);
    }

    private Animator g() {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.f48804b, (Property<V, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.f48804b, (Property<V, Float>) View.SCALE_Y, 1.0f));
        V v11 = this.f48804b;
        if (v11 instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) v11;
            for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
                animatorSet.playTogether(ObjectAnimator.ofFloat(viewGroup.getChildAt(i11), (Property<View, Float>) View.SCALE_Y, 1.0f));
            }
        }
        animatorSet.setInterpolator(new t8.b());
        return animatorSet;
    }

    public void f() {
        if (super.b() == null) {
            return;
        }
        Animator animatorG = g();
        animatorG.setDuration(this.f48807e);
        animatorG.start();
    }

    public void h(@NonNull androidx.view.b bVar, Animator.AnimatorListener animatorListener) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f48804b, (Property<V, Float>) View.TRANSLATION_Y, this.f48804b.getHeight() * this.f48804b.getScaleY());
        objectAnimatorOfFloat.setInterpolator(new t8.b());
        objectAnimatorOfFloat.setDuration(yr.b.c(this.f48805c, this.f48806d, bVar.getProgress()));
        objectAnimatorOfFloat.addListener(new a());
        if (animatorListener != null) {
            objectAnimatorOfFloat.addListener(animatorListener);
        }
        objectAnimatorOfFloat.start();
    }

    public void i(@NonNull androidx.view.b bVar, Animator.AnimatorListener animatorListener) {
        Animator animatorG = g();
        animatorG.setDuration(yr.b.c(this.f48805c, this.f48806d, bVar.getProgress()));
        if (animatorListener != null) {
            animatorG.addListener(animatorListener);
        }
        animatorG.start();
    }

    public void j(@NonNull androidx.view.b bVar) {
        super.d(bVar);
    }

    public void k(float f11) {
        float fA = a(f11);
        float width = this.f48804b.getWidth();
        float height = this.f48804b.getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        float f12 = this.f48816g / width;
        float f13 = this.f48817h / height;
        float fA2 = 1.0f - yr.b.a(0.0f, f12, fA);
        float fA3 = 1.0f - yr.b.a(0.0f, f13, fA);
        if (Float.isNaN(fA2) || Float.isNaN(fA3)) {
            return;
        }
        this.f48804b.setScaleX(fA2);
        this.f48804b.setPivotY(height);
        this.f48804b.setScaleY(fA3);
        V v11 = this.f48804b;
        if (v11 instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) v11;
            for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
                View childAt = viewGroup.getChildAt(i11);
                childAt.setPivotY(-childAt.getTop());
                childAt.setScaleY(fA3 != 0.0f ? fA2 / fA3 : 1.0f);
            }
        }
    }

    public void l(@NonNull androidx.view.b bVar) {
        if (super.e(bVar) == null) {
            return;
        }
        k(bVar.getProgress());
    }
}
