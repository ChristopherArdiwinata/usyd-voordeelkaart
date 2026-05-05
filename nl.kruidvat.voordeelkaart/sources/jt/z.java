package jt;

import com.adjust.sdk.Constants;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.util.Iterator;
import wt.c0;
import wt.d0;
import wt.i0;
import wt.y;

/* JADX INFO: compiled from: Util.java */
/* JADX INFO: loaded from: classes4.dex */
final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f42729a = Charset.forName(Constants.ENCODING);

    public static d0.c a(c0.c cVar) {
        return d0.c.T().v(cVar.S().T()).u(cVar.V()).t(cVar.U()).s(cVar.T()).build();
    }

    public static d0 b(c0 c0Var) {
        d0.b bVarT = d0.T().t(c0Var.V());
        Iterator<c0.c> it = c0Var.U().iterator();
        while (it.hasNext()) {
            bVarT.s(a(it.next()));
        }
        return bVarT.build();
    }

    public static void c(c0.c cVar) throws GeneralSecurityException {
        if (!cVar.W()) {
            throw new GeneralSecurityException(String.format("key %d has no key data", Integer.valueOf(cVar.T())));
        }
        if (cVar.U() == i0.UNKNOWN_PREFIX) {
            throw new GeneralSecurityException(String.format("key %d has unknown prefix", Integer.valueOf(cVar.T())));
        }
        if (cVar.V() == wt.z.UNKNOWN_STATUS) {
            throw new GeneralSecurityException(String.format("key %d has unknown status", Integer.valueOf(cVar.T())));
        }
    }

    public static void d(c0 c0Var) throws GeneralSecurityException {
        int iV = c0Var.V();
        int i11 = 0;
        boolean z11 = false;
        boolean z12 = true;
        for (c0.c cVar : c0Var.U()) {
            if (cVar.V() == wt.z.ENABLED) {
                c(cVar);
                if (cVar.T() == iV) {
                    if (z11) {
                        throw new GeneralSecurityException("keyset contains multiple primary keys");
                    }
                    z11 = true;
                }
                if (cVar.S().S() != y.c.ASYMMETRIC_PUBLIC) {
                    z12 = false;
                }
                i11++;
            }
        }
        if (i11 == 0) {
            throw new GeneralSecurityException("keyset must contain at least one ENABLED key");
        }
        if (!z11 && !z12) {
            throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
        }
    }
}
