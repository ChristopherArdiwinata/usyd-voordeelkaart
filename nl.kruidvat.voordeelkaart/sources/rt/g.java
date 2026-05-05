package rt;

import java.util.concurrent.atomic.AtomicReference;
import ut.b;

/* JADX INFO: compiled from: MutableMonitoringRegistry.java */
/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final g f66260b = new g();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final b f66261c = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference<ut.b> f66262a = new AtomicReference<>();

    /* JADX INFO: compiled from: MutableMonitoringRegistry.java */
    private static class b implements ut.b {
        private b() {
        }

        @Override // ut.b
        public b.a a(ut.c cVar, String str, String str2) {
            return f.f66258a;
        }
    }

    public static g b() {
        return f66260b;
    }

    public ut.b a() {
        ut.b bVar = this.f66262a.get();
        return bVar == null ? f66261c : bVar;
    }
}
