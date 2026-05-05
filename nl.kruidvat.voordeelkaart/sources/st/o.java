package st;

import java.security.GeneralSecurityException;
import wt.j0;

/* JADX INFO: compiled from: MacConfig.java */
/* JADX INFO: loaded from: classes4.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f69440a = new k().d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    public static final j0 f69441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public static final j0 f69442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Deprecated
    public static final j0 f69443d;

    static {
        j0 j0VarO = j0.O();
        f69441b = j0VarO;
        f69442c = j0VarO;
        f69443d = j0VarO;
        try {
            a();
        } catch (GeneralSecurityException e11) {
            throw new ExceptionInInitializerError(e11);
        }
    }

    @Deprecated
    public static void a() throws GeneralSecurityException {
        b();
    }

    public static void b() throws GeneralSecurityException {
        r.f();
        h.d();
        k.p(true);
        if (nt.a.a()) {
            return;
        }
        c.o(true);
    }
}
