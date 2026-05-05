package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import androidx.annotation.NonNull;
import java.io.IOException;

/* JADX INFO: compiled from: BitmapImageDecoderResourceDecoder.java */
/* JADX INFO: loaded from: classes3.dex */
public final class e implements jn.i<ImageDecoder.Source, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final mn.d f14314a = new mn.e();

    @Override // jn.i
    public /* bridge */ /* synthetic */ boolean a(@NonNull ImageDecoder.Source source, @NonNull jn.g gVar) throws IOException {
        return d(d.a(source), gVar);
    }

    @Override // jn.i
    public /* bridge */ /* synthetic */ ln.c<Bitmap> b(@NonNull ImageDecoder.Source source, int i11, int i12, @NonNull jn.g gVar) throws IOException {
        return c(d.a(source), i11, i12, gVar);
    }

    public ln.c<Bitmap> c(@NonNull ImageDecoder.Source source, int i11, int i12, @NonNull jn.g gVar) throws IOException {
        Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(source, new rn.a(i11, i12, gVar));
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            Log.v("BitmapImageDecoder", "Decoded [" + bitmapDecodeBitmap.getWidth() + "x" + bitmapDecodeBitmap.getHeight() + "] for [" + i11 + "x" + i12 + "]");
        }
        return new f(bitmapDecodeBitmap, this.f14314a);
    }

    public boolean d(@NonNull ImageDecoder.Source source, @NonNull jn.g gVar) throws IOException {
        return true;
    }
}
