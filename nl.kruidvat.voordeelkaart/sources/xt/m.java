package xt;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import ot.b;

/* JADX INFO: compiled from: PrfAesCmac.java */
/* JADX INFO: loaded from: classes4.dex */
public final class m implements vt.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b.EnumC0911b f88369d = b.EnumC0911b.ALGORITHM_NOT_FIPS;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SecretKey f88370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f88371b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f88372c;

    public m(byte[] bArr) throws GeneralSecurityException {
        r.a(bArr.length);
        this.f88370a = new SecretKeySpec(bArr, "AES");
        b();
    }

    private void b() throws GeneralSecurityException {
        Cipher cipherC = c();
        cipherC.init(1, this.f88370a);
        byte[] bArrB = tt.a.b(cipherC.doFinal(new byte[16]));
        this.f88371b = bArrB;
        this.f88372c = tt.a.b(bArrB);
    }

    private static Cipher c() throws GeneralSecurityException {
        if (f88369d.a()) {
            return i.f88358b.a("AES/ECB/NoPadding");
        }
        throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
    }

    @Override // vt.a
    public byte[] a(byte[] bArr, int i11) throws GeneralSecurityException {
        if (i11 > 16) {
            throw new InvalidAlgorithmParameterException("outputLength too large, max is 16 bytes");
        }
        Cipher cipherC = c();
        cipherC.init(1, this.f88370a);
        int iMax = Math.max(1, (int) Math.ceil(((double) bArr.length) / 16.0d));
        byte[] bArrD = iMax * 16 == bArr.length ? f.d(bArr, (iMax - 1) * 16, this.f88371b, 0, 16) : f.e(tt.a.a(Arrays.copyOfRange(bArr, (iMax - 1) * 16, bArr.length)), this.f88372c);
        byte[] bArrDoFinal = new byte[16];
        for (int i12 = 0; i12 < iMax - 1; i12++) {
            bArrDoFinal = cipherC.doFinal(f.d(bArrDoFinal, 0, bArr, i12 * 16, 16));
        }
        return Arrays.copyOf(cipherC.doFinal(f.e(bArrD, bArrDoFinal)), i11);
    }
}
