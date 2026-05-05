package q20;

import g20.i;
import g20.n;
import java.io.IOException;
import k20.f;
import l20.h;

/* JADX INFO: compiled from: PDXObject.java */
/* JADX INFO: loaded from: classes5.dex */
public class d implements l20.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f62388a;

    protected d(n nVar, i iVar) {
        this.f62388a = new h(nVar);
        nVar.C2(i.Oa, i.f31141xb.A0());
        nVar.C2(i.f30978ia, iVar.A0());
    }

    public static d e(g20.b bVar, f fVar) throws IOException {
        if (bVar == null) {
            return null;
        }
        if (!(bVar instanceof n)) {
            throw new IOException("Unexpected object type: " + bVar.getClass().getName());
        }
        n nVar = (n) bVar;
        String strI2 = nVar.i2(i.f30978ia);
        if (i.f30952g6.A0().equals(strI2)) {
            return new u20.a(new h(nVar), fVar);
        }
        if (i.C5.A0().equals(strI2)) {
            k20.h hVarF = fVar != null ? fVar.f() : null;
            g20.d dVarC1 = nVar.c1(i.L5);
            return (dVarC1 == null || !i.Ha.equals(dVarC1.d1(i.f31097t9))) ? new t20.a(nVar, hVarF) : new t20.b(nVar, hVarF);
        }
        if (i.R8.A0().equals(strI2)) {
            return new c(nVar);
        }
        throw new IOException("Invalid XObject Subtype: " + strI2);
    }

    @Override // l20.c
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final n d0() {
        return this.f62388a.d0();
    }

    protected d(h hVar, i iVar) {
        this.f62388a = hVar;
        hVar.d0().C2(i.Oa, i.f31141xb.A0());
        hVar.d0().C2(i.f30978ia, iVar.A0());
    }
}
