package oi0;

import java.io.IOException;
import java.security.PublicKey;
import org.bouncycastle.asn1.t;
import xh0.z;

/* JADX INFO: loaded from: classes6.dex */
public class d implements PublicKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient z f58127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient t f58128b;

    public d(wf0.f fVar) throws IOException {
        a(fVar);
    }

    private void a(wf0.f fVar) throws IOException {
        z zVar = (z) wh0.c.a(fVar);
        this.f58127a = zVar;
        this.f58128b = e.a(zVar.b());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            try {
                if (this.f58128b.o(dVar.f58128b)) {
                    if (ti0.a.c(this.f58127a.getEncoded(), dVar.f58127a.getEncoded())) {
                        return true;
                    }
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "XMSS";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return wh0.d.a(this.f58127a).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        try {
            return this.f58128b.hashCode() + (ti0.a.r(this.f58127a.getEncoded()) * 37);
        } catch (IOException unused) {
            return this.f58128b.hashCode();
        }
    }
}
