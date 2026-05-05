package vn;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import java.security.MessageDigest;
import jn.k;

/* JADX INFO: compiled from: GifDrawableTransformation.java */
/* JADX INFO: loaded from: classes3.dex */
public class f implements k<c> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k<Bitmap> f81361b;

    public f(k<Bitmap> kVar) {
        this.f81361b = (k) fo.k.e(kVar);
    }

    @Override // jn.k
    @NonNull
    public ln.c<c> a(@NonNull Context context, @NonNull ln.c<c> cVar, int i11, int i12) {
        c cVar2 = cVar.get();
        ln.c<Bitmap> fVar = new com.bumptech.glide.load.resource.bitmap.f(cVar2.e(), com.bumptech.glide.b.c(context).f());
        ln.c<Bitmap> cVarA = this.f81361b.a(context, fVar, i11, i12);
        if (!fVar.equals(cVarA)) {
            fVar.b();
        }
        cVar2.m(this.f81361b, cVarA.get());
        return cVar;
    }

    @Override // jn.e
    public void b(@NonNull MessageDigest messageDigest) {
        this.f81361b.b(messageDigest);
    }

    @Override // jn.e
    public boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f81361b.equals(((f) obj).f81361b);
        }
        return false;
    }

    @Override // jn.e
    public int hashCode() {
        return this.f81361b.hashCode();
    }
}
