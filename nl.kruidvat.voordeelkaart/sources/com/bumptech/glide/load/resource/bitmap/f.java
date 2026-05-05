package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: BitmapResource.java */
/* JADX INFO: loaded from: classes3.dex */
public class f implements ln.c<Bitmap>, ln.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bitmap f14317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final mn.d f14318b;

    public f(@NonNull Bitmap bitmap, @NonNull mn.d dVar) {
        this.f14317a = (Bitmap) fo.k.f(bitmap, "Bitmap must not be null");
        this.f14318b = (mn.d) fo.k.f(dVar, "BitmapPool must not be null");
    }

    public static f f(Bitmap bitmap, @NonNull mn.d dVar) {
        if (bitmap == null) {
            return null;
        }
        return new f(bitmap, dVar);
    }

    @Override // ln.c
    public int a() {
        return fo.l.i(this.f14317a);
    }

    @Override // ln.c
    public void b() {
        this.f14318b.c(this.f14317a);
    }

    @Override // ln.b
    public void c() {
        this.f14317a.prepareToDraw();
    }

    @Override // ln.c
    @NonNull
    public Class<Bitmap> d() {
        return Bitmap.class;
    }

    @Override // ln.c
    @NonNull
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Bitmap get() {
        return this.f14317a;
    }
}
