package xt;

import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import ot.b;

/* JADX INFO: compiled from: AesCtrJceCipher.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b.EnumC0911b f88317d = b.EnumC0911b.ALGORITHM_REQUIRES_BORINGCRYPTO;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ThreadLocal<Cipher> f88318e = new C1301a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SecretKeySpec f88319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f88320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f88321c;

    /* JADX INFO: renamed from: xt.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AesCtrJceCipher.java */
    class C1301a extends ThreadLocal<Cipher> {
        C1301a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cipher initialValue() {
            try {
                return i.f88358b.a("AES/CTR/NoPadding");
            } catch (GeneralSecurityException e11) {
                throw new IllegalStateException(e11);
            }
        }
    }

    public a(byte[] bArr, int i11) throws GeneralSecurityException {
        if (!f88317d.a()) {
            throw new GeneralSecurityException("Can not use AES-CTR in FIPS-mode, as BoringCrypto module is not available.");
        }
        r.a(bArr.length);
        this.f88319a = new SecretKeySpec(bArr, "AES");
        int blockSize = f88318e.get().getBlockSize();
        this.f88321c = blockSize;
        if (i11 < 12 || i11 > blockSize) {
            throw new GeneralSecurityException("invalid IV size");
        }
        this.f88320b = i11;
    }

    private void c(byte[] bArr, int i11, int i12, byte[] bArr2, int i13, byte[] bArr3, boolean z11) throws GeneralSecurityException {
        Cipher cipher = f88318e.get();
        byte[] bArr4 = new byte[this.f88321c];
        System.arraycopy(bArr3, 0, bArr4, 0, this.f88320b);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr4);
        if (z11) {
            cipher.init(1, this.f88319a, ivParameterSpec);
        } else {
            cipher.init(2, this.f88319a, ivParameterSpec);
        }
        if (cipher.doFinal(bArr, i11, i12, bArr2, i13) != i12) {
            throw new GeneralSecurityException("stored output's length does not match input's length");
        }
    }

    @Override // xt.l
    public byte[] a(byte[] bArr) throws GeneralSecurityException {
        int length = bArr.length;
        int i11 = this.f88320b;
        if (length > Integer.MAX_VALUE - i11) {
            throw new GeneralSecurityException("plaintext length can not exceed " + (Integer.MAX_VALUE - this.f88320b));
        }
        byte[] bArr2 = new byte[bArr.length + i11];
        byte[] bArrC = p.c(i11);
        System.arraycopy(bArrC, 0, bArr2, 0, this.f88320b);
        c(bArr, 0, bArr.length, bArr2, this.f88320b, bArrC, true);
        return bArr2;
    }

    @Override // xt.l
    public byte[] b(byte[] bArr) throws GeneralSecurityException {
        int length = bArr.length;
        int i11 = this.f88320b;
        if (length < i11) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, 0, bArr2, 0, i11);
        int length2 = bArr.length;
        int i12 = this.f88320b;
        byte[] bArr3 = new byte[length2 - i12];
        c(bArr, i12, bArr.length - i12, bArr3, 0, bArr2, false);
        return bArr3;
    }
}
