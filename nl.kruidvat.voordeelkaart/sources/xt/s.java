package xt;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: compiled from: XChaCha20Poly1305.java */
/* JADX INFO: loaded from: classes4.dex */
public final class s implements jt.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final lt.h f88384a;

    public s(byte[] bArr) throws GeneralSecurityException {
        this.f88384a = new lt.h(bArr);
    }

    @Override // jt.a
    public byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr.length + 40);
        byte[] bArrC = p.c(24);
        byteBufferAllocate.put(bArrC);
        this.f88384a.b(byteBufferAllocate, bArrC, bArr, bArr2);
        return byteBufferAllocate.array();
    }

    @Override // jt.a
    public byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length < 40) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, 24);
        return this.f88384a.a(ByteBuffer.wrap(bArr, 24, bArr.length - 24), bArrCopyOf, bArr2);
    }
}
