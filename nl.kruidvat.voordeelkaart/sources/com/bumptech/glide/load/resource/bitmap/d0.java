package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: ResourceBitmapDecoder.java */
/* JADX INFO: loaded from: classes3.dex */
public class d0 implements jn.i<Uri, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final tn.g f14312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final mn.d f14313b;

    public d0(tn.g gVar, mn.d dVar) {
        this.f14312a = gVar;
        this.f14313b = dVar;
    }

    @Override // jn.i
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public ln.c<Bitmap> b(@NonNull Uri uri, int i11, int i12, @NonNull jn.g gVar) {
        ln.c<Drawable> cVarB = this.f14312a.b(uri, i11, i12, gVar);
        if (cVarB == null) {
            return null;
        }
        return q.a(this.f14313b, cVarB.get(), i11, i12);
    }

    @Override // jn.i
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull Uri uri, @NonNull jn.g gVar) {
        return "android.resource".equals(uri.getScheme());
    }
}
