package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import java.io.File;

/* JADX INFO: compiled from: BitmapDrawableEncoder.java */
/* JADX INFO: loaded from: classes3.dex */
public class b implements jn.j<BitmapDrawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final mn.d f14300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final jn.j<Bitmap> f14301b;

    public b(mn.d dVar, jn.j<Bitmap> jVar) {
        this.f14300a = dVar;
        this.f14301b = jVar;
    }

    @Override // jn.j
    @NonNull
    public jn.c b(@NonNull jn.g gVar) {
        return this.f14301b.b(gVar);
    }

    @Override // jn.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull ln.c<BitmapDrawable> cVar, @NonNull File file, @NonNull jn.g gVar) {
        return this.f14301b.a((Bitmap) new f(cVar.get().getBitmap(), this.f14300a), file, gVar);
    }
}
