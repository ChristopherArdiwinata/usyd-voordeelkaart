package vn;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import hn.a;

/* JADX INFO: compiled from: GifBitmapProvider.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements a.InterfaceC0500a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final mn.d f81347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final mn.b f81348b;

    public b(mn.d dVar, mn.b bVar) {
        this.f81347a = dVar;
        this.f81348b = bVar;
    }

    @Override // hn.a.InterfaceC0500a
    public void a(@NonNull Bitmap bitmap) {
        this.f81347a.c(bitmap);
    }

    @Override // hn.a.InterfaceC0500a
    @NonNull
    public byte[] b(int i11) {
        mn.b bVar = this.f81348b;
        return bVar == null ? new byte[i11] : (byte[]) bVar.c(i11, byte[].class);
    }

    @Override // hn.a.InterfaceC0500a
    @NonNull
    public Bitmap c(int i11, int i12, @NonNull Bitmap.Config config) {
        return this.f81347a.e(i11, i12, config);
    }

    @Override // hn.a.InterfaceC0500a
    @NonNull
    public int[] d(int i11) {
        mn.b bVar = this.f81348b;
        return bVar == null ? new int[i11] : (int[]) bVar.c(i11, int[].class);
    }

    @Override // hn.a.InterfaceC0500a
    public void e(@NonNull byte[] bArr) {
        mn.b bVar = this.f81348b;
        if (bVar == null) {
            return;
        }
        bVar.put(bArr);
    }

    @Override // hn.a.InterfaceC0500a
    public void f(@NonNull int[] iArr) {
        mn.b bVar = this.f81348b;
        if (bVar == null) {
            return;
        }
        bVar.put(iArr);
    }
}
