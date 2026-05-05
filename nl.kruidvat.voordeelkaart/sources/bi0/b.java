package bi0;

import eh0.e;
import java.io.IOException;
import java.security.Key;
import java.security.PublicKey;
import ti0.j;
import wf0.f;

/* JADX INFO: loaded from: classes6.dex */
public class b implements PublicKey, Key {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient e f10523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient String f10524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient byte[] f10525c;

    public b(f fVar) throws IOException {
        b(fVar);
    }

    private void a(e eVar) {
        this.f10523a = eVar;
        this.f10524b = j.g(eVar.b().b());
    }

    private void b(f fVar) throws IOException {
        a((e) wh0.c.a(fVar));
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
        return this.f10524b;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        if (this.f10525c == null) {
            this.f10525c = ni0.b.c(this.f10523a);
        }
        return ti0.a.f(this.f10525c);
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        return ti0.a.r(getEncoded());
    }
}
