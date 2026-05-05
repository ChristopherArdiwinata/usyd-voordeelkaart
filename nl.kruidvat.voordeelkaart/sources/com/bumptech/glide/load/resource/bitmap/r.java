package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* JADX INFO: compiled from: DrawableTransformation.java */
/* JADX INFO: loaded from: classes3.dex */
public class r implements jn.k<Drawable> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final jn.k<Bitmap> f14369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f14370c;

    public r(jn.k<Bitmap> kVar, boolean z11) {
        this.f14369b = kVar;
        this.f14370c = z11;
    }

    private ln.c<Drawable> d(Context context, ln.c<Bitmap> cVar) {
        return a0.f(context.getResources(), cVar);
    }

    @Override // jn.k
    @NonNull
    public ln.c<Drawable> a(@NonNull Context context, @NonNull ln.c<Drawable> cVar, int i11, int i12) {
        mn.d dVarF = com.bumptech.glide.b.c(context).f();
        Drawable drawable = cVar.get();
        ln.c<Bitmap> cVarA = q.a(dVarF, drawable, i11, i12);
        if (cVarA != null) {
            ln.c<Bitmap> cVarA2 = this.f14369b.a(context, cVarA, i11, i12);
            if (!cVarA2.equals(cVarA)) {
                return d(context, cVarA2);
            }
            cVarA2.b();
            return cVar;
        }
        if (!this.f14370c) {
            return cVar;
        }
        throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
    }

    @Override // jn.e
    public void b(@NonNull MessageDigest messageDigest) {
        this.f14369b.b(messageDigest);
    }

    @Override // jn.e
    public boolean equals(Object obj) {
        if (obj instanceof r) {
            return this.f14369b.equals(((r) obj).f14369b);
        }
        return false;
    }

    @Override // jn.e
    public int hashCode() {
        return this.f14369b.hashCode();
    }

    public jn.k<BitmapDrawable> c() {
        return this;
    }
}
