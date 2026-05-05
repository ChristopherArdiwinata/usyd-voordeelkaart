package lt;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;

/* JADX INFO: compiled from: InsecureNonceXChaCha20Poly1305.java */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends f {
    public h(byte[] bArr) throws GeneralSecurityException {
        super(bArr);
    }

    @Override // lt.f
    public /* bridge */ /* synthetic */ byte[] a(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        return super.a(byteBuffer, bArr, bArr2);
    }

    @Override // lt.f
    public /* bridge */ /* synthetic */ void b(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2, byte[] bArr3) throws GeneralSecurityException {
        super.b(byteBuffer, bArr, bArr2, bArr3);
    }

    @Override // lt.f
    d e(byte[] bArr, int i11) throws InvalidKeyException {
        return new g(bArr, i11);
    }
}
