package com.bumptech.glide.load.resource.bitmap;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: LazyBitmapDrawableResource.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a0 implements ln.c<BitmapDrawable>, ln.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f14298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ln.c<Bitmap> f14299b;

    private a0(@NonNull Resources resources, @NonNull ln.c<Bitmap> cVar) {
        this.f14298a = (Resources) fo.k.e(resources);
        this.f14299b = (ln.c) fo.k.e(cVar);
    }

    public static ln.c<BitmapDrawable> f(@NonNull Resources resources, ln.c<Bitmap> cVar) {
        if (cVar == null) {
            return null;
        }
        return new a0(resources, cVar);
    }

    @Override // ln.c
    public int a() {
        return this.f14299b.a();
    }

    @Override // ln.c
    public void b() {
        this.f14299b.b();
    }

    @Override // ln.b
    public void c() {
        ln.c<Bitmap> cVar = this.f14299b;
        if (cVar instanceof ln.b) {
            ((ln.b) cVar).c();
        }
    }

    @Override // ln.c
    @NonNull
    public Class<BitmapDrawable> d() {
        return BitmapDrawable.class;
    }

    @Override // ln.c
    @NonNull
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public BitmapDrawable get() {
        return new BitmapDrawable(this.f14298a, this.f14299b.get());
    }
}
