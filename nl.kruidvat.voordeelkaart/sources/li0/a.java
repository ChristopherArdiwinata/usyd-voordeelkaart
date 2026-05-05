package li0;

import bh0.g;
import bh0.h;
import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;
import org.bouncycastle.asn1.a0;
import org.bouncycastle.asn1.l1;
import org.bouncycastle.asn1.t;

/* JADX INFO: loaded from: classes6.dex */
public class a implements PrivateKey, Key {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient t f48459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient uh0.b f48460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient a0 f48461c;

    public a(rf0.b bVar) throws IOException {
        a(bVar);
    }

    private void a(rf0.b bVar) throws IOException {
        this.f48461c = bVar.h();
        this.f48459a = h.h(bVar.l().l()).i().h();
        this.f48460b = (uh0.b) wh0.a.b(bVar);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f48459a.o(aVar.f48459a) && ti0.a.c(this.f48460b.c(), aVar.f48460b.c())) {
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
            return (this.f48460b.b() != null ? wh0.b.a(this.f48460b, this.f48461c) : new rf0.b(new wf0.a(g.f10469r, new h(new wf0.a(this.f48459a))), new l1(this.f48460b.c()), this.f48461c)).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        return this.f48459a.hashCode() + (ti0.a.r(this.f48460b.c()) * 37);
    }
}
