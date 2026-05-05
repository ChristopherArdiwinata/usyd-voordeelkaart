package vn;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: GifFrameResourceDecoder.java */
/* JADX INFO: loaded from: classes3.dex */
public final class h implements jn.i<hn.a, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final mn.d f81385a;

    public h(mn.d dVar) {
        this.f81385a = dVar;
    }

    @Override // jn.i
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public ln.c<Bitmap> b(@NonNull hn.a aVar, int i11, int i12, @NonNull jn.g gVar) {
        return com.bumptech.glide.load.resource.bitmap.f.f(aVar.b(), this.f81385a);
    }

    @Override // jn.i
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull hn.a aVar, @NonNull jn.g gVar) {
        return true;
    }
}
