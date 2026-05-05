package oi0;

import java.io.IOException;
import java.security.PublicKey;
import org.bouncycastle.asn1.t;

/* JADX INFO: loaded from: classes6.dex */
public class b implements PublicKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient t f58122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient xh0.t f58123b;

    public b(wf0.f fVar) throws IOException {
        a(fVar);
    }

    private void a(wf0.f fVar) throws IOException {
        xh0.t tVar = (xh0.t) wh0.c.a(fVar);
        this.f58123b = tVar;
        this.f58122a = e.a(tVar.b());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f58122a.o(bVar.f58122a) && ti0.a.c(this.f58123b.f(), bVar.f58123b.f())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "XMSSMT";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return wh0.d.a(this.f58123b).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        return this.f58122a.hashCode() + (ti0.a.r(this.f58123b.f()) * 37);
    }
}
