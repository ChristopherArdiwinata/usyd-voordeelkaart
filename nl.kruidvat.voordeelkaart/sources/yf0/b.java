package yf0;

import java.io.IOException;
import java.io.Serializable;
import org.bouncycastle.asn1.t;
import org.bouncycastle.cert.CertIOException;
import ti0.c;
import wf0.d;
import wf0.f;

/* JADX INFO: loaded from: classes6.dex */
public class b implements c, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient wf0.b f90770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient d f90771b;

    public b(wf0.b bVar) {
        d(bVar);
    }

    private void d(wf0.b bVar) {
        this.f90770a = bVar;
        this.f90771b = bVar.m().h();
    }

    private static wf0.b e(byte[] bArr) throws IOException {
        try {
            return wf0.b.h(a.a(bArr));
        } catch (ClassCastException e11) {
            throw new CertIOException("malformed data: " + e11.getMessage(), e11);
        } catch (IllegalArgumentException e12) {
            throw new CertIOException("malformed data: " + e12.getMessage(), e12);
        }
    }

    public wf0.c a(t tVar) {
        d dVar = this.f90771b;
        if (dVar != null) {
            return dVar.h(tVar);
        }
        return null;
    }

    public uf0.c b() {
        return uf0.c.h(this.f90770a.i());
    }

    public f c() {
        return this.f90770a.l();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            return this.f90770a.equals(((b) obj).f90770a);
        }
        return false;
    }

    public wf0.b f() {
        return this.f90770a;
    }

    @Override // ti0.c
    public byte[] getEncoded() throws IOException {
        return this.f90770a.getEncoded();
    }

    public int hashCode() {
        return this.f90770a.hashCode();
    }

    public b(byte[] bArr) throws IOException {
        this(e(bArr));
    }
}
