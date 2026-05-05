package zw;

import javax.inject.Provider;
import ww.ApplicationInfo;

/* JADX INFO: compiled from: RemoteSettingsFetcher_Factory.java */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements yw.b<e> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider<ApplicationInfo> f93652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider<p30.h> f93653b;

    public f(Provider<ApplicationInfo> provider, Provider<p30.h> provider2) {
        this.f93652a = provider;
        this.f93653b = provider2;
    }

    public static f a(Provider<ApplicationInfo> provider, Provider<p30.h> provider2) {
        return new f(provider, provider2);
    }

    public static e c(ApplicationInfo applicationInfo, p30.h hVar) {
        return new e(applicationInfo, hVar);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c(this.f93652a.get(), this.f93653b.get());
    }
}
