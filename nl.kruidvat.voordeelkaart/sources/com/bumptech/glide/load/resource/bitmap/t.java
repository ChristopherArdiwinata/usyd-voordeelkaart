package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* JADX INFO: compiled from: FitCenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class t extends g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f14371b = "com.bumptech.glide.load.resource.bitmap.FitCenter".getBytes(jn.e.f42413a);

    @Override // jn.e
    public void b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(f14371b);
    }

    @Override // com.bumptech.glide.load.resource.bitmap.g
    protected Bitmap c(@NonNull mn.d dVar, @NonNull Bitmap bitmap, int i11, int i12) {
        return g0.e(dVar, bitmap, i11, i12);
    }

    @Override // jn.e
    public boolean equals(Object obj) {
        return obj instanceof t;
    }

    @Override // jn.e
    public int hashCode() {
        return 1572326941;
    }
}
