package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: BitmapTransformation.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class g implements jn.k<Bitmap> {
    @Override // jn.k
    @NonNull
    public final ln.c<Bitmap> a(@NonNull Context context, @NonNull ln.c<Bitmap> cVar, int i11, int i12) {
        if (!fo.l.v(i11, i12)) {
            throw new IllegalArgumentException("Cannot apply transformation on width: " + i11 + " or height: " + i12 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
        }
        mn.d dVarF = com.bumptech.glide.b.c(context).f();
        Bitmap bitmap = cVar.get();
        if (i11 == Integer.MIN_VALUE) {
            i11 = bitmap.getWidth();
        }
        if (i12 == Integer.MIN_VALUE) {
            i12 = bitmap.getHeight();
        }
        Bitmap bitmapC = c(dVarF, bitmap, i11, i12);
        return bitmap.equals(bitmapC) ? cVar : f.f(bitmapC, dVarF);
    }

    protected abstract Bitmap c(@NonNull mn.d dVar, @NonNull Bitmap bitmap, int i11, int i12);
}
