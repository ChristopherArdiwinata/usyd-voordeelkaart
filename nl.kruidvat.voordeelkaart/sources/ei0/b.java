package ei0;

import java.io.IOException;
import java.security.Key;
import java.security.PublicKey;
import lh0.g;
import ti0.j;
import wf0.f;

/* JADX INFO: loaded from: classes6.dex */
public class b implements PublicKey, Key {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient g f26610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient String f26611b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient byte[] f26612c;

    public b(f fVar) throws IOException {
        b(fVar);
    }

    private void a(g gVar) {
        this.f26610a = gVar;
        this.f26611b = j.g(gVar.b().b());
    }

    private void b(f fVar) throws IOException {
        a((g) wh0.c.a(fVar));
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
        return this.f26611b;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        if (this.f26612c == null) {
            this.f26612c = ni0.b.c(this.f26610a);
        }
        return ti0.a.f(this.f26612c);
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        return ti0.a.r(getEncoded());
    }
}
