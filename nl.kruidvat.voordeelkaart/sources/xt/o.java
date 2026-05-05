package xt;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import jt.t;

/* JADX INFO: compiled from: PrfMac.java */
/* JADX INFO: loaded from: classes4.dex */
public class o implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final vt.a f88379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f88380b;

    public o(vt.a aVar, int i11) throws GeneralSecurityException {
        this.f88379a = aVar;
        this.f88380b = i11;
        if (i11 < 10) {
            throw new InvalidAlgorithmParameterException("tag size too small, need at least 10 bytes");
        }
        aVar.a(new byte[0], i11);
    }

    @Override // jt.t
    public void a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (!f.b(b(bArr2), bArr)) {
            throw new GeneralSecurityException("invalid MAC");
        }
    }

    @Override // jt.t
    public byte[] b(byte[] bArr) throws GeneralSecurityException {
        return this.f88379a.a(bArr, this.f88380b);
    }
}
