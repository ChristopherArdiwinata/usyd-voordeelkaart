package tn;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import fo.k;

/* JADX INFO: compiled from: DrawableResource.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class e<T extends Drawable> implements ln.c<T>, ln.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final T f73968a;

    public e(T t11) {
        this.f73968a = (T) k.e(t11);
    }

    @Override // ln.b
    public void c() {
        T t11 = this.f73968a;
        if (t11 instanceof BitmapDrawable) {
            ((BitmapDrawable) t11).getBitmap().prepareToDraw();
        } else if (t11 instanceof vn.c) {
            ((vn.c) t11).e().prepareToDraw();
        }
    }

    @Override // ln.c
    @NonNull
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final T get() {
        Drawable.ConstantState constantState = this.f73968a.getConstantState();
        return constantState == null ? this.f73968a : (T) constantState.newDrawable();
    }
}
