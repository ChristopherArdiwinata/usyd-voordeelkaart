package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.NonNull;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: BitmapEncoder.java */
/* JADX INFO: loaded from: classes3.dex */
public class c implements jn.j<Bitmap> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final jn.f<Integer> f14303b = jn.f.f("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality", 90);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final jn.f<Bitmap.CompressFormat> f14304c = jn.f.e("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final mn.b f14305a;

    public c(@NonNull mn.b bVar) {
        this.f14305a = bVar;
    }

    private Bitmap.CompressFormat d(Bitmap bitmap, jn.g gVar) {
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) gVar.c(f14304c);
        return compressFormat != null ? compressFormat : bitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
    }

    @Override // jn.j
    @NonNull
    public jn.c b(@NonNull jn.g gVar) {
        return jn.c.TRANSFORMED;
    }

    @Override // jn.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull ln.c<Bitmap> cVar, @NonNull File file, @NonNull jn.g gVar) {
        boolean z11;
        FileOutputStream fileOutputStream;
        Bitmap bitmap = cVar.get();
        Bitmap.CompressFormat compressFormatD = d(bitmap, gVar);
        go.b.d("encode: [%dx%d] %s", Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()), compressFormatD);
        try {
            long jB = fo.g.b();
            int iIntValue = ((Integer) gVar.c(f14303b)).intValue();
            OutputStream cVar2 = null;
            try {
                try {
                    fileOutputStream = new FileOutputStream(file);
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (IOException e11) {
                e = e11;
            }
            try {
                cVar2 = this.f14305a != null ? new com.bumptech.glide.load.data.c(fileOutputStream, this.f14305a) : fileOutputStream;
                bitmap.compress(compressFormatD, iIntValue, cVar2);
                cVar2.close();
                try {
                    cVar2.close();
                } catch (IOException unused) {
                }
                z11 = true;
            } catch (IOException e12) {
                e = e12;
                cVar2 = fileOutputStream;
                if (Log.isLoggable("BitmapEncoder", 3)) {
                    Log.d("BitmapEncoder", "Failed to encode Bitmap", e);
                }
                if (cVar2 != null) {
                    try {
                        cVar2.close();
                    } catch (IOException unused2) {
                    }
                }
                z11 = false;
            } catch (Throwable th3) {
                th = th3;
                cVar2 = fileOutputStream;
                if (cVar2 != null) {
                    try {
                        cVar2.close();
                    } catch (IOException unused3) {
                    }
                }
                throw th;
            }
            if (Log.isLoggable("BitmapEncoder", 2)) {
                Log.v("BitmapEncoder", "Compressed with type: " + compressFormatD + " of size " + fo.l.i(bitmap) + " in " + fo.g.a(jB) + ", options format: " + gVar.c(f14304c) + ", hasAlpha: " + bitmap.hasAlpha());
            }
            return z11;
        } finally {
            go.b.e();
        }
    }
}
