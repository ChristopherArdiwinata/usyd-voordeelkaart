package ei0;

import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;
import lh0.f;
import org.bouncycastle.asn1.a0;
import ti0.j;

/* JADX INFO: loaded from: classes6.dex */
public class a implements PrivateKey, Key {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient f f26607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient String f26608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient a0 f26609c;

    public a(rf0.b bVar) throws IOException {
        a(bVar);
    }

    private void a(rf0.b bVar) throws IOException {
        this.f26609c = bVar.h();
        f fVar = (f) wh0.a.b(bVar);
        this.f26607a = fVar;
        this.f26608b = j.g(fVar.b().b());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            return ti0.a.c(getEncoded(), ((a) obj).getEncoded());
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return this.f26608b;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return wh0.b.a(this.f26607a, this.f26609c).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        return ti0.a.r(getEncoded());
    }
}
