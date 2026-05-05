package li0;

import bh0.g;
import bh0.h;
import java.io.IOException;
import java.security.Key;
import java.security.PublicKey;
import org.bouncycastle.asn1.t;
import wf0.f;
import wh0.d;

/* JADX INFO: loaded from: classes6.dex */
public class b implements PublicKey, Key {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient t f48462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient uh0.c f48463b;

    public b(f fVar) throws IOException {
        a(fVar);
    }

    private void a(f fVar) throws IOException {
        this.f48462a = h.h(fVar.h().l()).i().h();
        this.f48463b = (uh0.c) wh0.c.a(fVar);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f48462a.o(bVar.f48462a) && ti0.a.c(this.f48463b.c(), bVar.f48463b.c())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "SPHINCS-256";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return (this.f48463b.b() != null ? d.a(this.f48463b) : new f(new wf0.a(g.f10469r, new h(new wf0.a(this.f48462a))), this.f48463b.c())).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        return this.f48462a.hashCode() + (ti0.a.r(this.f48463b.c()) * 37);
    }
}
