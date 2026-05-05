package fi0;

import ih0.j;
import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;
import org.bouncycastle.asn1.a0;

/* JADX INFO: loaded from: classes6.dex */
public class a implements PrivateKey, Key {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient j f30475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient a0 f30476b;

    public a(rf0.b bVar) throws IOException {
        a(bVar);
    }

    private void a(rf0.b bVar) throws IOException {
        this.f30476b = bVar.h();
        this.f30475a = (j) wh0.a.b(bVar);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        try {
            return ti0.a.c(this.f30475a.getEncoded(), ((a) obj).f30475a.getEncoded());
        } catch (IOException unused) {
            throw new IllegalStateException("unable to perform equals");
        }
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "LMS";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return wh0.b.a(this.f30475a, this.f30476b).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        try {
            return ti0.a.r(this.f30475a.getEncoded());
        } catch (IOException unused) {
            throw new IllegalStateException("unable to calculate hashCode");
        }
    }
}
