package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: ByteBufferBitmapDecoder.java */
/* JADX INFO: loaded from: classes3.dex */
public class h implements jn.i<ByteBuffer, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f14329a;

    public h(p pVar) {
        this.f14329a = pVar;
    }

    @Override // jn.i
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public ln.c<Bitmap> b(@NonNull ByteBuffer byteBuffer, int i11, int i12, @NonNull jn.g gVar) throws IOException {
        return this.f14329a.g(byteBuffer, i11, i12, gVar);
    }

    @Override // jn.i
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull ByteBuffer byteBuffer, @NonNull jn.g gVar) {
        return this.f14329a.q(byteBuffer);
    }
}
