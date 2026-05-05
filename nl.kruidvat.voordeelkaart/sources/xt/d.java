package xt;

import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.util.Arrays;
import java.util.Collection;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import ot.b;

/* JADX INFO: compiled from: AesSiv.java */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements jt.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b.EnumC0911b f88331c = b.EnumC0911b.ALGORITHM_NOT_FIPS;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Collection<Integer> f88332d = Arrays.asList(64);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final byte[] f88333e = new byte[16];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final byte[] f88334f = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f88335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f88336b;

    public d(byte[] bArr) throws GeneralSecurityException {
        if (!f88331c.a()) {
            throw new GeneralSecurityException("Can not use AES-SIV in FIPS-mode.");
        }
        if (f88332d.contains(Integer.valueOf(bArr.length))) {
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, bArr.length / 2);
            this.f88336b = Arrays.copyOfRange(bArr, bArr.length / 2, bArr.length);
            this.f88335a = new m(bArrCopyOfRange);
        } else {
            throw new InvalidKeyException("invalid key size: " + bArr.length + " bytes; key must have 64 bytes");
        }
    }

    private byte[] c(byte[]... bArr) throws GeneralSecurityException {
        if (bArr.length == 0) {
            return this.f88335a.a(f88334f, 16);
        }
        byte[] bArrA = this.f88335a.a(f88333e, 16);
        for (int i11 = 0; i11 < bArr.length - 1; i11++) {
            byte[] bArr2 = bArr[i11];
            if (bArr2 == null) {
                bArr2 = new byte[0];
            }
            bArrA = f.e(tt.a.b(bArrA), this.f88335a.a(bArr2, 16));
        }
        byte[] bArr3 = bArr[bArr.length - 1];
        return this.f88335a.a(bArr3.length >= 16 ? f.f(bArr3, bArrA) : f.e(tt.a.a(bArr3), tt.a.b(bArrA)), 16);
    }

    @Override // jt.e
    public byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length > 2147483631) {
            throw new GeneralSecurityException("plaintext too long");
        }
        Cipher cipherA = i.f88358b.a("AES/CTR/NoPadding");
        byte[] bArrC = c(bArr2, bArr);
        byte[] bArr3 = (byte[]) bArrC.clone();
        bArr3[8] = (byte) (bArr3[8] & 127);
        bArr3[12] = (byte) (bArr3[12] & 127);
        cipherA.init(1, new SecretKeySpec(this.f88336b, "AES"), new IvParameterSpec(bArr3));
        return f.a(bArrC, cipherA.doFinal(bArr));
    }

    @Override // jt.e
    public byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length < 16) {
            throw new GeneralSecurityException("Ciphertext too short.");
        }
        Cipher cipherA = i.f88358b.a("AES/CTR/NoPadding");
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, 16);
        byte[] bArr3 = (byte[]) bArrCopyOfRange.clone();
        bArr3[8] = (byte) (bArr3[8] & 127);
        bArr3[12] = (byte) (bArr3[12] & 127);
        cipherA.init(2, new SecretKeySpec(this.f88336b, "AES"), new IvParameterSpec(bArr3));
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, 16, bArr.length);
        byte[] bArrDoFinal = cipherA.doFinal(bArrCopyOfRange2);
        if (bArrCopyOfRange2.length == 0 && bArrDoFinal == null && q.b()) {
            bArrDoFinal = new byte[0];
        }
        if (f.b(bArrCopyOfRange, c(bArr2, bArrDoFinal))) {
            return bArrDoFinal;
        }
        throw new AEADBadTagException("Integrity check failed.");
    }
}
