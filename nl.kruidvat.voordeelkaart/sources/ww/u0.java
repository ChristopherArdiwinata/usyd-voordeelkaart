package ww;

import androidx.datastore.core.DataStore;
import javax.inject.Provider;

/* JADX INFO: compiled from: SharedSessionRepositoryImpl_Factory.java */
/* JADX INFO: loaded from: classes4.dex */
public final class u0 implements yw.b<t0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider<zw.j> f84897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider<n0> f84898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider<k0> f84899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Provider<w0> f84900d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Provider<DataStore<SessionData>> f84901e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Provider<w> f84902f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Provider<p30.h> f84903g;

    public u0(Provider<zw.j> provider, Provider<n0> provider2, Provider<k0> provider3, Provider<w0> provider4, Provider<DataStore<SessionData>> provider5, Provider<w> provider6, Provider<p30.h> provider7) {
        this.f84897a = provider;
        this.f84898b = provider2;
        this.f84899c = provider3;
        this.f84900d = provider4;
        this.f84901e = provider5;
        this.f84902f = provider6;
        this.f84903g = provider7;
    }

    public static u0 a(Provider<zw.j> provider, Provider<n0> provider2, Provider<k0> provider3, Provider<w0> provider4, Provider<DataStore<SessionData>> provider5, Provider<w> provider6, Provider<p30.h> provider7) {
        return new u0(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static t0 c(zw.j jVar, n0 n0Var, k0 k0Var, w0 w0Var, DataStore<SessionData> dataStore, w wVar, p30.h hVar) {
        return new t0(jVar, n0Var, k0Var, w0Var, dataStore, wVar, hVar);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public t0 get() {
        return c(this.f84897a.get(), this.f84898b.get(), this.f84899c.get(), this.f84900d.get(), this.f84901e.get(), this.f84902f.get(), this.f84903g.get());
    }
}
