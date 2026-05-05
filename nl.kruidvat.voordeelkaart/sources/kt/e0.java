package kt;

import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: KmsEnvelopeAead.java */
/* JADX INFO: loaded from: classes4.dex */
public final class e0 implements jt.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final byte[] f45525c = new byte[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final wt.a0 f45526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final jt.a f45527b;

    public e0(wt.a0 a0Var, jt.a aVar) {
        this.f45526a = a0Var;
        this.f45527b = aVar;
    }

    private byte[] c(byte[] bArr, byte[] bArr2) {
        return ByteBuffer.allocate(bArr.length + 4 + bArr2.length).putInt(bArr.length).put(bArr).put(bArr2).array();
    }

    @Override // jt.a
    public byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] byteArray = jt.x.j(this.f45526a).toByteArray();
        return c(this.f45527b.a(byteArray, f45525c), ((jt.a) jt.x.f(this.f45526a.T(), byteArray, jt.a.class)).a(bArr, bArr2));
    }

    @Override // jt.a
    public byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            int i11 = byteBufferWrap.getInt();
            if (i11 <= 0 || i11 > bArr.length - 4) {
                throw new GeneralSecurityException("invalid ciphertext");
            }
            byte[] bArr3 = new byte[i11];
            byteBufferWrap.get(bArr3, 0, i11);
            byte[] bArr4 = new byte[byteBufferWrap.remaining()];
            byteBufferWrap.get(bArr4, 0, byteBufferWrap.remaining());
            return ((jt.a) jt.x.f(this.f45526a.T(), this.f45527b.b(bArr3, f45525c), jt.a.class)).b(bArr4, bArr2);
        } catch (IndexOutOfBoundsException e11) {
            e = e11;
            throw new GeneralSecurityException("invalid ciphertext", e);
        } catch (NegativeArraySizeException e12) {
            e = e12;
            throw new GeneralSecurityException("invalid ciphertext", e);
        } catch (BufferUnderflowException e13) {
            e = e13;
            throw new GeneralSecurityException("invalid ciphertext", e);
        }
    }
}
