package tn;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: NonOwnedDrawableResource.java */
/* JADX INFO: loaded from: classes3.dex */
final class f extends e<Drawable> {
    private f(Drawable drawable) {
        super(drawable);
    }

    static ln.c<Drawable> f(Drawable drawable) {
        if (drawable != null) {
            return new f(drawable);
        }
        return null;
    }

    @Override // ln.c
    public int a() {
        return Math.max(1, this.f73968a.getIntrinsicWidth() * this.f73968a.getIntrinsicHeight() * 4);
    }

    @Override // ln.c
    @NonNull
    public Class<Drawable> d() {
        return this.f73968a.getClass();
    }

    @Override // ln.c
    public void b() {
    }
}
