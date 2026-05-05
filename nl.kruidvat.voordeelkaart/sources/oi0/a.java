package oi0;

import bh0.l;
import java.io.IOException;
import java.security.PrivateKey;
import org.bouncycastle.asn1.a0;
import org.bouncycastle.asn1.t;
import xh0.s;

/* JADX INFO: loaded from: classes6.dex */
public class a implements PrivateKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient t f58119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient s f58120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient a0 f58121c;

    public a(rf0.b bVar) throws IOException {
        a(bVar);
    }

    private void a(rf0.b bVar) throws IOException {
        this.f58121c = bVar.h();
        this.f58119a = l.i(bVar.l().l()).l().h();
        this.f58120b = (s) wh0.a.b(bVar);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f58119a.o(aVar.f58119a) && ti0.a.c(this.f58120b.d(), aVar.f58120b.d())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "XMSSMT";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return wh0.b.a(this.f58120b, this.f58121c).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        return this.f58119a.hashCode() + (ti0.a.r(this.f58120b.d()) * 37);
    }
}
