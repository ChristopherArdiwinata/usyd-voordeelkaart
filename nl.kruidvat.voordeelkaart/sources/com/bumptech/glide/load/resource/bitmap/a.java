package com.bumptech.glide.load.resource.bitmap;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import java.io.IOException;

/* JADX INFO: compiled from: BitmapDrawableDecoder.java */
/* JADX INFO: loaded from: classes3.dex */
public class a<DataType> implements jn.i<DataType, BitmapDrawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final jn.i<DataType, Bitmap> f14296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f14297b;

    public a(@NonNull Resources resources, @NonNull jn.i<DataType, Bitmap> iVar) {
        this.f14297b = (Resources) fo.k.e(resources);
        this.f14296a = (jn.i) fo.k.e(iVar);
    }

    @Override // jn.i
    public boolean a(@NonNull DataType datatype, @NonNull jn.g gVar) throws IOException {
        return this.f14296a.a(datatype, gVar);
    }

    @Override // jn.i
    public ln.c<BitmapDrawable> b(@NonNull DataType datatype, int i11, int i12, @NonNull jn.g gVar) throws IOException {
        return a0.f(this.f14297b, this.f14296a.b(datatype, i11, i12, gVar));
    }
}
