package bi0;

import eh0.d;
import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;
import org.bouncycastle.asn1.a0;
import ti0.j;

/* JADX INFO: loaded from: classes6.dex */
public class a implements PrivateKey, Key {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient d f10519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient String f10520b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient byte[] f10521c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private transient a0 f10522d;

    public a(rf0.b bVar) throws IOException {
        b(bVar);
    }

    private void a(d dVar, a0 a0Var) {
        this.f10522d = a0Var;
        this.f10519a = dVar;
        this.f10520b = j.g(dVar.b().b());
    }

    private void b(rf0.b bVar) throws IOException {
        a((d) wh0.a.b(bVar), bVar.h());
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
        return this.f10520b;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        if (this.f10521c == null) {
            this.f10521c = ni0.b.a(this.f10519a, this.f10522d);
        }
        return ti0.a.f(this.f10521c);
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        return ti0.a.r(getEncoded());
    }
}
