package zw;

import javax.inject.Provider;

/* JADX INFO: compiled from: SessionsSettings_Factory.java */
/* JADX INFO: loaded from: classes4.dex */
public final class k implements yw.b<j> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider<o> f93674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider<o> f93675b;

    public k(Provider<o> provider, Provider<o> provider2) {
        this.f93674a = provider;
        this.f93675b = provider2;
    }

    public static k a(Provider<o> provider, Provider<o> provider2) {
        return new k(provider, provider2);
    }

    public static j c(o oVar, o oVar2) {
        return new j(oVar, oVar2);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public j get() {
        return c(this.f93674a.get(), this.f93675b.get());
    }
}
