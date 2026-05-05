package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: TintResources.java */
/* JADX INFO: loaded from: classes.dex */
class r0 extends j0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WeakReference<Context> f3701b;

    public r0(@NonNull Context context, @NonNull Resources resources) {
        super(resources);
        this.f3701b = new WeakReference<>(context);
    }

    @Override // android.content.res.Resources
    public Drawable getDrawable(int i11) throws Resources.NotFoundException {
        Drawable drawableA = a(i11);
        Context context = this.f3701b.get();
        if (drawableA != null && context != null) {
            i0.g().w(context, i11, drawableA);
        }
        return drawableA;
    }
}
