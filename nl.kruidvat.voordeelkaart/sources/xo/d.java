package xo;

import ip.n;
import ro.w;
import yo.o;

/* JADX INFO: compiled from: Java7Support.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final d f87704a;

    static {
        d dVar;
        try {
            dVar = (d) ip.h.l(e.class, false);
        } catch (Throwable th2) {
            n.b(th2);
            dVar = null;
        }
        f87704a = dVar;
    }

    public static d d() {
        return f87704a;
    }

    public abstract w a(o oVar);

    public abstract Boolean b(yo.b bVar);

    public abstract Boolean c(yo.b bVar);
}
