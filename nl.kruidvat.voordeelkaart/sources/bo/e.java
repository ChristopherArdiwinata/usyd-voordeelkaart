package bo;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import co.b;

/* JADX INFO: compiled from: ImageViewTarget.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class e<Z> extends i<ImageView, Z> implements b.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Animatable f10613h;

    public e(ImageView imageView) {
        super(imageView);
    }

    private void o(Z z11) {
        if (!(z11 instanceof Animatable)) {
            this.f10613h = null;
            return;
        }
        Animatable animatable = (Animatable) z11;
        this.f10613h = animatable;
        animatable.start();
    }

    private void r(Z z11) {
        q(z11);
        o(z11);
    }

    @Override // bo.h
    public void d(@NonNull Z z11, co.b<? super Z> bVar) {
        if (bVar == null || !bVar.a(z11, this)) {
            r(z11);
        } else {
            o(z11);
        }
    }

    @Override // bo.i, bo.a, bo.h
    public void e(Drawable drawable) {
        super.e(drawable);
        r(null);
        p(drawable);
    }

    @Override // bo.i, bo.a, bo.h
    public void f(Drawable drawable) {
        super.f(drawable);
        Animatable animatable = this.f10613h;
        if (animatable != null) {
            animatable.stop();
        }
        r(null);
        p(drawable);
    }

    @Override // bo.a, bo.h
    public void i(Drawable drawable) {
        super.i(drawable);
        r(null);
        p(drawable);
    }

    @Override // bo.a, xn.l
    public void k() {
        Animatable animatable = this.f10613h;
        if (animatable != null) {
            animatable.stop();
        }
    }

    @Override // bo.a, xn.l
    public void l() {
        Animatable animatable = this.f10613h;
        if (animatable != null) {
            animatable.start();
        }
    }

    public void p(Drawable drawable) {
        ((ImageView) this.f10616a).setImageDrawable(drawable);
    }

    protected abstract void q(Z z11);
}
