package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import java.io.IOException;

/* JADX INFO: compiled from: ParcelFileDescriptorBitmapDecoder.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b0 implements jn.i<ParcelFileDescriptor, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f14302a;

    public b0(p pVar) {
        this.f14302a = pVar;
    }

    private boolean e(@NonNull ParcelFileDescriptor parcelFileDescriptor) {
        String str = Build.MANUFACTURER;
        return !("HUAWEI".equalsIgnoreCase(str) || "HONOR".equalsIgnoreCase(str)) || parcelFileDescriptor.getStatSize() <= 536870912;
    }

    @Override // jn.i
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public ln.c<Bitmap> b(@NonNull ParcelFileDescriptor parcelFileDescriptor, int i11, int i12, @NonNull jn.g gVar) throws IOException {
        return this.f14302a.d(parcelFileDescriptor, i11, i12, gVar);
    }

    @Override // jn.i
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull ParcelFileDescriptor parcelFileDescriptor, @NonNull jn.g gVar) {
        return e(parcelFileDescriptor) && this.f14302a.o(parcelFileDescriptor);
    }
}
