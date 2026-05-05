package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: UnitBitmapDecoder.java */
/* JADX INFO: loaded from: classes3.dex */
public final class h0 implements jn.i<Bitmap, Bitmap> {
    @Override // jn.i
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public ln.c<Bitmap> b(@NonNull Bitmap bitmap, int i11, int i12, @NonNull jn.g gVar) {
        return new a(bitmap);
    }

    @Override // jn.i
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull Bitmap bitmap, @NonNull jn.g gVar) {
        return true;
    }

    /* JADX INFO: compiled from: UnitBitmapDecoder.java */
    private static final class a implements ln.c<Bitmap> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Bitmap f14330a;

        a(@NonNull Bitmap bitmap) {
            this.f14330a = bitmap;
        }

        @Override // ln.c
        public int a() {
            return fo.l.i(this.f14330a);
        }

        @Override // ln.c
        @NonNull
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Bitmap get() {
            return this.f14330a;
        }

        @Override // ln.c
        @NonNull
        public Class<Bitmap> d() {
            return Bitmap.class;
        }

        @Override // ln.c
        public void b() {
        }
    }
}
