package hw;

import com.google.firebase.perf.config.RemoteConfigManager;
import com.google.firebase.perf.session.SessionManager;
import javax.inject.Provider;
import np.j;

/* JADX INFO: compiled from: FirebasePerformance_Factory.java */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements b30.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider<com.google.firebase.f> f35715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider<yv.b<com.google.firebase.remoteconfig.c>> f35716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider<zv.e> f35717c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Provider<yv.b<j>> f35718d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Provider<RemoteConfigManager> f35719e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Provider<com.google.firebase.perf.config.a> f35720f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Provider<SessionManager> f35721g;

    public g(Provider<com.google.firebase.f> provider, Provider<yv.b<com.google.firebase.remoteconfig.c>> provider2, Provider<zv.e> provider3, Provider<yv.b<j>> provider4, Provider<RemoteConfigManager> provider5, Provider<com.google.firebase.perf.config.a> provider6, Provider<SessionManager> provider7) {
        this.f35715a = provider;
        this.f35716b = provider2;
        this.f35717c = provider3;
        this.f35718d = provider4;
        this.f35719e = provider5;
        this.f35720f = provider6;
        this.f35721g = provider7;
    }

    public static g a(Provider<com.google.firebase.f> provider, Provider<yv.b<com.google.firebase.remoteconfig.c>> provider2, Provider<zv.e> provider3, Provider<yv.b<j>> provider4, Provider<RemoteConfigManager> provider5, Provider<com.google.firebase.perf.config.a> provider6, Provider<SessionManager> provider7) {
        return new g(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static e c(com.google.firebase.f fVar, yv.b<com.google.firebase.remoteconfig.c> bVar, zv.e eVar, yv.b<j> bVar2, RemoteConfigManager remoteConfigManager, com.google.firebase.perf.config.a aVar, SessionManager sessionManager) {
        return new e(fVar, bVar, eVar, bVar2, remoteConfigManager, aVar, sessionManager);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c(this.f35715a.get(), this.f35716b.get(), this.f35717c.get(), this.f35718d.get(), this.f35719e.get(), this.f35720f.get(), this.f35721g.get());
    }
}
