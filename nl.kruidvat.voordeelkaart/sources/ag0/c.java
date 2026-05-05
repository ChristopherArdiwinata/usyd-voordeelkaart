package ag0;

import ag0.e;
import java.io.IOException;
import org.bouncycastle.cms.CMSException;

/* JADX INFO: loaded from: classes6.dex */
public class c implements ti0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    b0 f2254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    nf0.b f2255b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private wf0.a f2256c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private org.bouncycastle.asn1.a0 f2257d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private u f2258e;

    public c(nf0.b bVar) throws CMSException {
        this.f2255b = bVar;
        try {
            nf0.d dVarI = nf0.d.i(bVar.h());
            if (dVarI.j() != null) {
                this.f2258e = new u(dVarI.j());
            }
            org.bouncycastle.asn1.a0 a0VarL = dVarI.l();
            nf0.c cVarH = dVarI.h();
            this.f2256c = cVarH.h();
            this.f2254a = e.a(a0VarL, this.f2256c, new e.a(this.f2256c, cVarH.i(), new f(cVarH.j().x())));
            this.f2257d = dVarI.m();
        } catch (ClassCastException e11) {
            throw new CMSException("Malformed content.", e11);
        } catch (IllegalArgumentException e12) {
            throw new CMSException("Malformed content.", e12);
        }
    }

    public b0 a() {
        return this.f2254a;
    }

    @Override // ti0.c
    public byte[] getEncoded() throws IOException {
        return this.f2255b.getEncoded();
    }

    public c(byte[] bArr) throws CMSException {
        this(j.b(bArr));
    }
}
