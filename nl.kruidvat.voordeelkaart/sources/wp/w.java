package wp;

import java.util.concurrent.Executor;
import javax.inject.Provider;

/* JADX INFO: compiled from: WorkInitializer_Factory.java */
/* JADX INFO: loaded from: classes4.dex */
public final class w implements rp.b<v> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider<Executor> f84619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider<xp.d> f84620b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider<x> f84621c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Provider<yp.a> f84622d;

    public w(Provider<Executor> provider, Provider<xp.d> provider2, Provider<x> provider3, Provider<yp.a> provider4) {
        this.f84619a = provider;
        this.f84620b = provider2;
        this.f84621c = provider3;
        this.f84622d = provider4;
    }

    public static w a(Provider<Executor> provider, Provider<xp.d> provider2, Provider<x> provider3, Provider<yp.a> provider4) {
        return new w(provider, provider2, provider3, provider4);
    }

    public static v c(Executor executor, xp.d dVar, x xVar, yp.a aVar) {
        return new v(executor, dVar, xVar, aVar);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public v get() {
        return c(this.f84619a.get(), this.f84620b.get(), this.f84621c.get(), this.f84622d.get());
    }
}
