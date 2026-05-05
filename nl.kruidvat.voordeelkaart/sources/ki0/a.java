package ki0;

import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;
import org.bouncycastle.asn1.a0;
import ti0.j;

/* JADX INFO: loaded from: classes6.dex */
public class a implements PrivateKey, Key {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient th0.b f44736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient a0 f44737b;

    public a(rf0.b bVar) throws IOException {
        a(bVar);
    }

    private void a(rf0.b bVar) throws IOException {
        this.f44737b = bVar.h();
        this.f44736a = (th0.b) wh0.a.b(bVar);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            return ti0.a.c(this.f44736a.getEncoded(), ((a) obj).f44736a.getEncoded());
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return j.g(this.f44736a.b().a());
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return wh0.b.a(this.f44736a, this.f44737b).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        return ti0.a.r(this.f44736a.getEncoded());
    }
}
