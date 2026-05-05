package gi0;

import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;
import org.bouncycastle.asn1.a0;
import ti0.j;

/* JADX INFO: loaded from: classes6.dex */
public class a implements PrivateKey, Key {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient jh0.c f32506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient a0 f32507b;

    public a(rf0.b bVar) throws IOException {
        a(bVar);
    }

    private void a(rf0.b bVar) throws IOException {
        this.f32507b = bVar.h();
        this.f32506a = (jh0.c) wh0.a.b(bVar);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            return ti0.a.c(this.f32506a.getEncoded(), ((a) obj).f32506a.getEncoded());
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return j.g(this.f32506a.b().a());
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return wh0.b.a(this.f32506a, this.f32507b).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        return ti0.a.r(this.f32506a.getEncoded());
    }
}
