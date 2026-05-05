package qg0;

import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;
import lh0.f;
import org.bouncycastle.asn1.a0;
import ti0.j;

/* JADX INFO: loaded from: classes6.dex */
public class a implements PrivateKey, Key {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient f f63193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient String f63194b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient a0 f63195c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private transient byte[] f63196d;

    public a(f fVar) {
        this.f63193a = fVar;
        this.f63194b = j.g(fVar.b().b());
    }

    private void e(rf0.b bVar) throws IOException {
        this.f63195c = bVar.h();
        this.f63196d = bVar.getEncoded();
        f fVar = (f) wh0.a.b(bVar);
        this.f63193a = fVar;
        this.f63194b = j.g(ug0.b.a(fVar.b().b()).b());
    }

    public ug0.b a() {
        return ug0.b.a(this.f63193a.b().b());
    }

    public byte[] b() {
        return this.f63193a.getEncoded();
    }

    public og0.a c() {
        return new b(this.f63193a.e());
    }

    public byte[] d() {
        return this.f63193a.f();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            return ti0.a.c(this.f63193a.getEncoded(), ((a) obj).f63193a.getEncoded());
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return this.f63194b;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            byte[] bArr = this.f63196d;
            return bArr != null ? bArr : wh0.b.a(this.f63193a, this.f63195c).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        return ti0.a.r(this.f63193a.getEncoded());
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        String strD = j.d();
        byte[] bArrD = this.f63193a.d();
        sb2.append(getAlgorithm());
        sb2.append(" ");
        sb2.append("Private Key");
        sb2.append(" [");
        sb2.append(new ti0.d(bArrD).toString());
        sb2.append("]");
        sb2.append(strD);
        sb2.append("    public data: ");
        sb2.append(org.bouncycastle.util.encoders.a.e(bArrD));
        sb2.append(strD);
        return sb2.toString();
    }

    public a(rf0.b bVar) throws IOException {
        e(bVar);
    }
}
