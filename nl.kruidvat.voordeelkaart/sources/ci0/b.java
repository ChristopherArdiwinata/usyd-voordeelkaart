package ci0;

import fh0.d;
import java.io.IOException;
import java.security.Key;
import java.security.PublicKey;
import ti0.j;
import wf0.f;

/* JADX INFO: loaded from: classes6.dex */
public class b implements PublicKey, Key {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient d f13066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient String f13067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient byte[] f13068c;

    public b(f fVar) throws IOException {
        b(fVar);
    }

    private void a(d dVar) {
        this.f13066a = dVar;
        this.f13067b = j.g(dVar.b().b());
    }

    private void b(f fVar) throws IOException {
        a((d) wh0.c.a(fVar));
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            return ti0.a.c(getEncoded(), ((b) obj).getEncoded());
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return this.f13067b;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        if (this.f13068c == null) {
            this.f13068c = ni0.b.c(this.f13066a);
        }
        return ti0.a.f(this.f13068c);
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        return ti0.a.r(getEncoded());
    }
}
