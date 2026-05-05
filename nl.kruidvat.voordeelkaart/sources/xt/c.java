package xt;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import ot.b;

/* JADX INFO: compiled from: AesGcmJce.java */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements jt.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b.EnumC0911b f88329b = b.EnumC0911b.ALGORITHM_REQUIRES_BORINGCRYPTO;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final lt.b f88330a;

    public c(byte[] bArr) throws GeneralSecurityException {
        if (!f88329b.a()) {
            throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
        }
        this.f88330a = new lt.b(bArr, true);
    }

    @Override // jt.a
    public byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        return this.f88330a.b(p.c(12), bArr, bArr2);
    }

    @Override // jt.a
    public byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        return this.f88330a.a(Arrays.copyOf(bArr, 12), bArr, bArr2);
    }
}
