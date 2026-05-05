package qg0;

import java.io.IOException;
import lh0.g;
import ti0.j;
import wf0.f;

/* JADX INFO: loaded from: classes6.dex */
public class b implements og0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient g f63197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient String f63198b;

    public b(g gVar) {
        b(gVar);
    }

    private void b(g gVar) {
        this.f63197a = gVar;
        this.f63198b = j.g(ug0.b.a(gVar.b().b()).b());
    }

    private void c(f fVar) throws IOException {
        g gVar = (g) wh0.c.a(fVar);
        this.f63197a = gVar;
        this.f63198b = j.g(ug0.b.a(gVar.b().b()).b());
    }

    public ug0.b a() {
        return ug0.b.a(this.f63197a.b().b());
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
        return this.f63198b;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return wh0.d.a(this.f63197a).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        return ti0.a.r(getEncoded());
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        String strD = j.d();
        byte[] encoded = this.f63197a.getEncoded();
        sb2.append(getAlgorithm());
        sb2.append(" ");
        sb2.append("Public Key");
        sb2.append(" [");
        sb2.append(new ti0.d(encoded).toString());
        sb2.append("]");
        sb2.append(strD);
        sb2.append("    public data: ");
        sb2.append(org.bouncycastle.util.encoders.a.e(encoded));
        sb2.append(strD);
        return sb2.toString();
    }

    @Override // og0.a
    public byte[] w() {
        return this.f63197a.getEncoded();
    }

    public b(f fVar) throws IOException {
        c(fVar);
    }
}
