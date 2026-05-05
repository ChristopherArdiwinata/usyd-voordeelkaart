package wn;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: DrawableBytesTranscoder.java */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements e<Drawable, byte[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final mn.d f84349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e<Bitmap, byte[]> f84350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e<vn.c, byte[]> f84351c;

    public c(@NonNull mn.d dVar, @NonNull e<Bitmap, byte[]> eVar, @NonNull e<vn.c, byte[]> eVar2) {
        this.f84349a = dVar;
        this.f84350b = eVar;
        this.f84351c = eVar2;
    }

    @Override // wn.e
    public ln.c<byte[]> a(@NonNull ln.c<Drawable> cVar, @NonNull jn.g gVar) {
        Drawable drawable = cVar.get();
        if (drawable instanceof BitmapDrawable) {
            return this.f84350b.a(com.bumptech.glide.load.resource.bitmap.f.f(((BitmapDrawable) drawable).getBitmap(), this.f84349a), gVar);
        }
        if (drawable instanceof vn.c) {
            return this.f84351c.a(b(cVar), gVar);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    private static ln.c<vn.c> b(@NonNull ln.c<Drawable> cVar) {
        return cVar;
    }
}
