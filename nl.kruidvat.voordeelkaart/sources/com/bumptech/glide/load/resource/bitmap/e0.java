package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: compiled from: RoundedCorners.java */
/* JADX INFO: loaded from: classes3.dex */
public final class e0 extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final byte[] f14315c = "com.bumptech.glide.load.resource.bitmap.RoundedCorners".getBytes(jn.e.f42413a);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f14316b;

    public e0(int i11) {
        fo.k.b(i11 > 0, "roundingRadius must be greater than 0.");
        this.f14316b = i11;
    }

    @Override // jn.e
    public void b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(f14315c);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f14316b).array());
    }

    @Override // com.bumptech.glide.load.resource.bitmap.g
    protected Bitmap c(@NonNull mn.d dVar, @NonNull Bitmap bitmap, int i11, int i12) {
        return g0.n(dVar, bitmap, this.f14316b);
    }

    @Override // jn.e
    public boolean equals(Object obj) {
        return (obj instanceof e0) && this.f14316b == ((e0) obj).f14316b;
    }

    @Override // jn.e
    public int hashCode() {
        return fo.l.p(-569625254, fo.l.o(this.f14316b));
    }
}
