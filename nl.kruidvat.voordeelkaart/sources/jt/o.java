package jt;

import java.security.GeneralSecurityException;
import java.util.Iterator;
import wt.a0;
import wt.c0;
import wt.i0;

/* JADX INFO: compiled from: KeysetManager.java */
/* JADX INFO: loaded from: classes4.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c0.b f42701a;

    private o(c0.b bVar) {
        this.f42701a = bVar;
    }

    private synchronized c0.c c(wt.y yVar, i0 i0Var) throws GeneralSecurityException {
        int iG;
        iG = g();
        if (i0Var == i0.UNKNOWN_PREFIX) {
            throw new GeneralSecurityException("unknown output prefix type");
        }
        return c0.c.X().s(yVar).t(iG).v(wt.z.ENABLED).u(i0Var).build();
    }

    private synchronized boolean e(int i11) {
        Iterator<c0.c> it = this.f42701a.v().iterator();
        while (it.hasNext()) {
            if (it.next().T() == i11) {
                return true;
            }
        }
        return false;
    }

    private synchronized c0.c f(a0 a0Var) throws GeneralSecurityException {
        return c(x.k(a0Var), a0Var.S());
    }

    private synchronized int g() {
        int iC;
        iC = rt.s.c();
        while (e(iC)) {
            iC = rt.s.c();
        }
        return iC;
    }

    public static o i() {
        return new o(c0.W());
    }

    public static o j(n nVar) {
        return new o(nVar.h().toBuilder());
    }

    public synchronized o a(l lVar) throws GeneralSecurityException {
        b(lVar.b(), false);
        return this;
    }

    @Deprecated
    public synchronized int b(a0 a0Var, boolean z11) throws GeneralSecurityException {
        c0.c cVarF;
        try {
            cVarF = f(a0Var);
            this.f42701a.s(cVarF);
            if (z11) {
                this.f42701a.w(cVarF.T());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return cVarF.T();
    }

    public synchronized n d() throws GeneralSecurityException {
        return n.e(this.f42701a.build());
    }

    public synchronized o h(int i11) throws GeneralSecurityException {
        for (int i12 = 0; i12 < this.f42701a.u(); i12++) {
            c0.c cVarT = this.f42701a.t(i12);
            if (cVarT.T() == i11) {
                if (!cVarT.V().equals(wt.z.ENABLED)) {
                    throw new GeneralSecurityException("cannot set key as primary because it's not enabled: " + i11);
                }
                this.f42701a.w(i11);
            }
        }
        throw new GeneralSecurityException("key not found: " + i11);
        return this;
    }
}
