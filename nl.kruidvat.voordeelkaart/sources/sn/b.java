package sn;

import androidx.annotation.NonNull;
import fo.k;
import ln.c;

/* JADX INFO: compiled from: BytesResource.java */
/* JADX INFO: loaded from: classes3.dex */
public class b implements c<byte[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f69265a;

    public b(byte[] bArr) {
        this.f69265a = (byte[]) k.e(bArr);
    }

    @Override // ln.c
    public int a() {
        return this.f69265a.length;
    }

    @Override // ln.c
    @NonNull
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public byte[] get() {
        return this.f69265a;
    }

    @Override // ln.c
    @NonNull
    public Class<byte[]> d() {
        return byte[].class;
    }

    @Override // ln.c
    public void b() {
    }
}
