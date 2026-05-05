package ci0;

import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;
import org.bouncycastle.asn1.a0;
import ti0.j;

/* JADX INFO: loaded from: classes6.dex */
public class a implements PrivateKey, Key {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient fh0.c f13062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient String f13063b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient byte[] f13064c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private transient a0 f13065d;

    public a(rf0.b bVar) throws IOException {
        b(bVar);
    }

    private void a(fh0.c cVar, a0 a0Var) {
        this.f13065d = a0Var;
        this.f13062a = cVar;
        this.f13063b = j.g(cVar.b().b());
    }

    private void b(rf0.b bVar) throws IOException {
        a((fh0.c) wh0.a.b(bVar), bVar.h());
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
        return this.f13063b;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        if (this.f13064c == null) {
            this.f13064c = ni0.b.a(this.f13062a, this.f13065d);
        }
        return ti0.a.f(this.f13064c);
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        return ti0.a.r(getEncoded());
    }
}
