package lt;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import ot.b;
import xt.q;
import xt.r;

/* JADX INFO: compiled from: InsecureNonceAesGcmJce.java */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b.EnumC0911b f48835c = b.EnumC0911b.ALGORITHM_REQUIRES_BORINGCRYPTO;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ThreadLocal<Cipher> f48836d = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SecretKey f48837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f48838b;

    /* JADX INFO: compiled from: InsecureNonceAesGcmJce.java */
    class a extends ThreadLocal<Cipher> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cipher initialValue() {
            try {
                return xt.i.f88358b.a("AES/GCM/NoPadding");
            } catch (GeneralSecurityException e11) {
                throw new IllegalStateException(e11);
            }
        }
    }

    public b(byte[] bArr, boolean z11) throws GeneralSecurityException {
        if (!f48835c.a()) {
            throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
        }
        r.a(bArr.length);
        this.f48837a = new SecretKeySpec(bArr, "AES");
        this.f48838b = z11;
    }

    private static AlgorithmParameterSpec c(byte[] bArr) throws GeneralSecurityException {
        return d(bArr, 0, bArr.length);
    }

    private static AlgorithmParameterSpec d(byte[] bArr, int i11, int i12) throws GeneralSecurityException {
        return (!q.b() || q.a() > 19) ? new GCMParameterSpec(128, bArr, i11, i12) : new IvParameterSpec(bArr, i11, i12);
    }

    public byte[] a(byte[] bArr, byte[] bArr2, byte[] bArr3) throws GeneralSecurityException {
        if (bArr.length != 12) {
            throw new GeneralSecurityException("iv is wrong size");
        }
        boolean z11 = this.f48838b;
        if (bArr2.length < (z11 ? 28 : 16)) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        if (z11 && !ByteBuffer.wrap(bArr).equals(ByteBuffer.wrap(bArr2, 0, 12))) {
            throw new GeneralSecurityException("iv does not match prepended iv");
        }
        AlgorithmParameterSpec algorithmParameterSpecC = c(bArr);
        ThreadLocal<Cipher> threadLocal = f48836d;
        threadLocal.get().init(2, this.f48837a, algorithmParameterSpecC);
        if (bArr3 != null && bArr3.length != 0) {
            threadLocal.get().updateAAD(bArr3);
        }
        boolean z12 = this.f48838b;
        return threadLocal.get().doFinal(bArr2, z12 ? 12 : 0, z12 ? bArr2.length - 12 : bArr2.length);
    }

    public byte[] b(byte[] bArr, byte[] bArr2, byte[] bArr3) throws GeneralSecurityException {
        if (bArr.length != 12) {
            throw new GeneralSecurityException("iv is wrong size");
        }
        if (bArr2.length > 2147483619) {
            throw new GeneralSecurityException("plaintext too long");
        }
        boolean z11 = this.f48838b;
        byte[] bArr4 = new byte[z11 ? bArr2.length + 28 : bArr2.length + 16];
        if (z11) {
            System.arraycopy(bArr, 0, bArr4, 0, 12);
        }
        AlgorithmParameterSpec algorithmParameterSpecC = c(bArr);
        ThreadLocal<Cipher> threadLocal = f48836d;
        threadLocal.get().init(1, this.f48837a, algorithmParameterSpecC);
        if (bArr3 != null && bArr3.length != 0) {
            threadLocal.get().updateAAD(bArr3);
        }
        int iDoFinal = threadLocal.get().doFinal(bArr2, 0, bArr2.length, bArr4, this.f48838b ? 12 : 0);
        if (iDoFinal == bArr2.length + 16) {
            return bArr4;
        }
        throw new GeneralSecurityException(String.format("encryption failed; GCM tag must be %s bytes, but got only %s bytes", 16, Integer.valueOf(iDoFinal - bArr2.length)));
    }
}
