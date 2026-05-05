package c30;

import c30.p;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: ThreadLocalContextStorage.java */
/* JADX INFO: loaded from: classes5.dex */
final class o0 extends p.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f12218a = Logger.getLogger(o0.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final ThreadLocal<p> f12219b = new ThreadLocal<>();

    o0() {
    }

    @Override // c30.p.c
    public p a() {
        p pVar = f12219b.get();
        return pVar == null ? p.f12221c : pVar;
    }

    @Override // c30.p.c
    public void b(p pVar, p pVar2) {
        if (a() != pVar) {
            f12218a.log(Level.SEVERE, "Context was not attached when detaching", new Throwable().fillInStackTrace());
        }
        if (pVar2 != p.f12221c) {
            f12219b.set(pVar2);
        } else {
            f12219b.set(null);
        }
    }

    @Override // c30.p.c
    public p c(p pVar) {
        p pVarA = a();
        f12219b.set(pVar);
        return pVarA;
    }
}
