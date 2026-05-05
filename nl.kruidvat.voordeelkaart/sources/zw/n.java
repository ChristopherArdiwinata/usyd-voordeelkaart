package zw;

import androidx.datastore.core.DataStore;
import javax.inject.Provider;
import ww.w0;

/* JADX INFO: compiled from: SettingsCacheImpl_Factory.java */
/* JADX INFO: loaded from: classes4.dex */
public final class n implements yw.b<m> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider<p30.h> f93690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider<w0> f93691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider<DataStore<SessionConfigs>> f93692c;

    public n(Provider<p30.h> provider, Provider<w0> provider2, Provider<DataStore<SessionConfigs>> provider3) {
        this.f93690a = provider;
        this.f93691b = provider2;
        this.f93692c = provider3;
    }

    public static n a(Provider<p30.h> provider, Provider<w0> provider2, Provider<DataStore<SessionConfigs>> provider3) {
        return new n(provider, provider2, provider3);
    }

    public static m c(p30.h hVar, w0 w0Var, DataStore<SessionConfigs> dataStore) {
        return new m(hVar, w0Var, dataStore);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public m get() {
        return c(this.f93690a.get(), this.f93691b.get(), this.f93692c.get());
    }
}
