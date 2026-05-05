package hi0;

import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;
import org.bouncycastle.asn1.a0;

/* JADX INFO: loaded from: classes6.dex */
public class a implements Key, PrivateKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient mh0.a f35293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient a0 f35294b;

    public a(rf0.b bVar) throws IOException {
        a(bVar);
    }

    private void a(rf0.b bVar) throws IOException {
        this.f35294b = bVar.h();
        this.f35293a = (mh0.a) wh0.a.b(bVar);
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            return ti0.a.e(this.f35293a.b(), ((a) obj).f35293a.b());
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "NH";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return wh0.b.a(this.f35293a, this.f35294b).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        return ti0.a.v(this.f35293a.b());
    }
}
