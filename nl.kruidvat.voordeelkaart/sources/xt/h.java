package xt;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import jt.t;

/* JADX INFO: compiled from: EncryptThenAuthenticate.java */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements jt.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f88355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t f88356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f88357c;

    public h(l lVar, t tVar, int i11) {
        this.f88355a = lVar;
        this.f88356b = tVar;
        this.f88357c = i11;
    }

    @Override // jt.a
    public byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArrA = this.f88355a.a(bArr);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        return f.a(bArrA, this.f88356b.b(f.a(bArr2, bArrA, Arrays.copyOf(ByteBuffer.allocate(8).putLong(((long) bArr2.length) * 8).array(), 8))));
    }

    @Override // jt.a
    public byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        int i11 = this.f88357c;
        if (length < i11) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, bArr.length - i11);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, bArr.length - this.f88357c, bArr.length);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        this.f88356b.a(bArrCopyOfRange2, f.a(bArr2, bArrCopyOfRange, Arrays.copyOf(ByteBuffer.allocate(8).putLong(((long) bArr2.length) * 8).array(), 8)));
        return this.f88355a.b(bArrCopyOfRange);
    }
}
