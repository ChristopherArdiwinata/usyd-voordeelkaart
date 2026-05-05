package ag0;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
public class f implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final org.bouncycastle.asn1.t f2282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f2283b;

    public f(org.bouncycastle.asn1.t tVar, byte[] bArr) {
        this.f2282a = tVar;
        this.f2283b = bArr;
    }

    @Override // ag0.g
    public InputStream a() {
        return new ByteArrayInputStream(this.f2283b);
    }

    public f(byte[] bArr) {
        this(nf0.a.f52621c0, bArr);
    }
}
