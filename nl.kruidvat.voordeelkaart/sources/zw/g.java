package zw;

import javax.inject.Provider;
import ww.ApplicationInfo;
import ww.w0;

/* JADX INFO: compiled from: RemoteSettings_Factory.java */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements yw.b<d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider<w0> f93654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider<zv.e> f93655b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider<ApplicationInfo> f93656c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Provider<a> f93657d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Provider<l> f93658e;

    public g(Provider<w0> provider, Provider<zv.e> provider2, Provider<ApplicationInfo> provider3, Provider<a> provider4, Provider<l> provider5) {
        this.f93654a = provider;
        this.f93655b = provider2;
        this.f93656c = provider3;
        this.f93657d = provider4;
        this.f93658e = provider5;
    }

    public static g a(Provider<w0> provider, Provider<zv.e> provider2, Provider<ApplicationInfo> provider3, Provider<a> provider4, Provider<l> provider5) {
        return new g(provider, provider2, provider3, provider4, provider5);
    }

    public static d c(w0 w0Var, zv.e eVar, ApplicationInfo applicationInfo, a aVar, l lVar) {
        return new d(w0Var, eVar, applicationInfo, aVar, lVar);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        return c(this.f93654a.get(), this.f93655b.get(), this.f93656c.get(), this.f93657d.get(), this.f93658e.get());
    }
}
