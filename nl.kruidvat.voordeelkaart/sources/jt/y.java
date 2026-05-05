package jt;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: SecretKeyAccess.java */
/* JADX INFO: loaded from: classes4.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final y f42728a = new y();

    private y() {
    }

    static y a() {
        return f42728a;
    }

    public static y b(y yVar) throws GeneralSecurityException {
        if (yVar != null) {
            return yVar;
        }
        throw new GeneralSecurityException("SecretKeyAccess is required");
    }
}
