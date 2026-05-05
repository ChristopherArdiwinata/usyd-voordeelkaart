package wn;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.resource.bitmap.a0;
import fo.k;

/* JADX INFO: compiled from: BitmapDrawableTranscoder.java */
/* JADX INFO: loaded from: classes3.dex */
public class b implements e<Bitmap, BitmapDrawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f84348a;

    public b(@NonNull Resources resources) {
        this.f84348a = (Resources) k.e(resources);
    }

    @Override // wn.e
    public ln.c<BitmapDrawable> a(@NonNull ln.c<Bitmap> cVar, @NonNull jn.g gVar) {
        return a0.f(this.f84348a, cVar);
    }
}
