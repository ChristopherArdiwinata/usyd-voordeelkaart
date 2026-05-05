package t20;

import a30.c;
import g20.i;
import g20.n;
import java.io.IOException;
import java.io.InputStream;
import k20.f;
import k20.h;
import l20.g;
import q20.d;

/* JADX INFO: compiled from: PDFormXObject.java */
/* JADX INFO: loaded from: classes5.dex */
public class a extends d implements d20.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f70924b;

    public a(n nVar, h hVar) {
        super(nVar, i.C5);
        this.f70924b = hVar;
    }

    @Override // d20.a
    public c a() {
        return c.e(d0().U1(i.f30942f7));
    }

    @Override // d20.a
    public g b() {
        g20.a aVar = (g20.a) d0().U1(i.f30959h2);
        if (aVar != null) {
            return new g(aVar);
        }
        return null;
    }

    @Override // d20.a
    public InputStream c() throws IOException {
        return d0().J2();
    }

    @Override // d20.a
    public f d() {
        n nVarD0 = d0();
        i iVar = i.f30988j9;
        g20.d dVarC1 = nVarD0.c1(iVar);
        if (dVarC1 != null) {
            return new f(dVarC1, this.f70924b);
        }
        if (d0().A0(iVar)) {
            return new f();
        }
        return null;
    }
}
