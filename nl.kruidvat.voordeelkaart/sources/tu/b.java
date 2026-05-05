package tu;

import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import sr.j;
import sr.k;
import sr.m;

/* JADX INFO: compiled from: CrashlyticsTasks.java */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Executor f74193a = new androidx.privacysandbox.ads.adservices.measurement.g();

    public static /* synthetic */ j a(k kVar, AtomicBoolean atomicBoolean, sr.b bVar, j jVar) {
        if (jVar.p()) {
            kVar.e(jVar.l());
        } else if (jVar.k() != null) {
            kVar.d(jVar.k());
        } else if (atomicBoolean.getAndSet(true)) {
            bVar.a();
        }
        return m.f(null);
    }

    public static <T> j<T> b(j<T> jVar, j<T> jVar2) {
        final sr.b bVar = new sr.b();
        final k kVar = new k(bVar.b());
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        sr.c<T, j<TContinuationResult>> cVar = new sr.c() { // from class: tu.a
            @Override // sr.c
            public final Object a(j jVar3) {
                return b.a(kVar, atomicBoolean, bVar, jVar3);
            }
        };
        Executor executor = f74193a;
        jVar.j(executor, cVar);
        jVar2.j(executor, cVar);
        return kVar.a();
    }
}
