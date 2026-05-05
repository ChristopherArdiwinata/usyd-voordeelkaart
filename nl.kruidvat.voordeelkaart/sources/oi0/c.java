package oi0;

import bh0.k;
import java.io.IOException;
import java.security.PrivateKey;
import org.bouncycastle.asn1.a0;
import org.bouncycastle.asn1.t;
import xh0.y;

/* JADX INFO: loaded from: classes6.dex */
public class c implements PrivateKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient y f58124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient t f58125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient a0 f58126c;

    public c(rf0.b bVar) throws IOException {
        a(bVar);
    }

    private void a(rf0.b bVar) throws IOException {
        this.f58126c = bVar.h();
        this.f58125b = k.i(bVar.l().l()).j().h();
        this.f58124a = (y) wh0.a.b(bVar);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f58125b.o(cVar.f58125b) && ti0.a.c(this.f58124a.d(), cVar.f58124a.d())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "XMSS";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return wh0.b.a(this.f58124a, this.f58126c).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        return this.f58125b.hashCode() + (ti0.a.r(this.f58124a.d()) * 37);
    }
}
