package hi0;

import java.io.IOException;
import java.security.Key;
import java.security.PublicKey;
import wf0.f;
import wh0.d;

/* JADX INFO: loaded from: classes6.dex */
public class b implements Key, PublicKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient mh0.b f35295a;

    public b(f fVar) throws IOException {
        a(fVar);
    }

    private void a(f fVar) throws IOException {
        this.f35295a = (mh0.b) wh0.c.a(fVar);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof b)) {
            return false;
        }
        return ti0.a.c(this.f35295a.b(), ((b) obj).f35295a.b());
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "NH";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return d.a(this.f35295a).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        return ti0.a.r(this.f35295a.b());
    }
}
