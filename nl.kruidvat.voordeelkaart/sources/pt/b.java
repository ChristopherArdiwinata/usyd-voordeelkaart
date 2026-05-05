package pt;

import java.security.GeneralSecurityException;
import wt.j0;

/* JADX INFO: compiled from: DeterministicAeadConfig.java */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f61909a = new a().d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    public static final j0 f61910b = j0.O();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public static final j0 f61911c = j0.O();

    static {
        try {
            a();
        } catch (GeneralSecurityException e11) {
            throw new ExceptionInInitializerError(e11);
        }
    }

    public static void a() throws GeneralSecurityException {
        c.e();
        if (nt.a.a()) {
            return;
        }
        a.m(true);
    }
}
