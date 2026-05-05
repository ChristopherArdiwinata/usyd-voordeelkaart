package kotlin.jvm.internal;

import j40.m3;
import java.util.Collections;

/* JADX INFO: compiled from: Reflection.java */
/* JADX INFO: loaded from: classes5.dex */
public class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final p0 f45125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final g40.d[] f45126b;

    static {
        p0 p0Var = null;
        try {
            p0Var = (p0) m3.class.newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (p0Var == null) {
            p0Var = new p0();
        }
        f45125a = p0Var;
        f45126b = new g40.d[0];
    }

    public static g40.d a(Class cls) {
        return f45125a.a(cls);
    }

    public static g40.g b(o oVar) {
        return f45125a.b(oVar);
    }

    public static g40.d c(Class cls) {
        return f45125a.c(cls);
    }

    public static g40.f d(Class cls) {
        return f45125a.d(cls, "");
    }

    public static g40.i e(w wVar) {
        return f45125a.e(wVar);
    }

    public static g40.j f(y yVar) {
        return f45125a.f(yVar);
    }

    public static g40.m g(c0 c0Var) {
        return f45125a.g(c0Var);
    }

    public static g40.n h(e0 e0Var) {
        return f45125a.h(e0Var);
    }

    public static g40.o i(g0 g0Var) {
        return f45125a.i(g0Var);
    }

    public static String j(n nVar) {
        return f45125a.j(nVar);
    }

    public static String k(u uVar) {
        return f45125a.k(uVar);
    }

    public static g40.p l(Class cls) {
        return f45125a.l(c(cls), Collections.EMPTY_LIST, false);
    }

    public static g40.p m(Class cls, g40.r rVar) {
        return f45125a.l(c(cls), Collections.singletonList(rVar), false);
    }
}
