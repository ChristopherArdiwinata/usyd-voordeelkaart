package xp;

import javax.inject.Provider;

/* JADX INFO: compiled from: SQLiteEventStore_Factory.java */
/* JADX INFO: loaded from: classes4.dex */
public final class n0 implements rp.b<m0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider<zp.a> f87758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider<zp.a> f87759b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider<e> f87760c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Provider<v0> f87761d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Provider<String> f87762e;

    public n0(Provider<zp.a> provider, Provider<zp.a> provider2, Provider<e> provider3, Provider<v0> provider4, Provider<String> provider5) {
        this.f87758a = provider;
        this.f87759b = provider2;
        this.f87760c = provider3;
        this.f87761d = provider4;
        this.f87762e = provider5;
    }

    public static n0 a(Provider<zp.a> provider, Provider<zp.a> provider2, Provider<e> provider3, Provider<v0> provider4, Provider<String> provider5) {
        return new n0(provider, provider2, provider3, provider4, provider5);
    }

    public static m0 c(zp.a aVar, zp.a aVar2, Object obj, Object obj2, Provider<String> provider) {
        return new m0(aVar, aVar2, (e) obj, (v0) obj2, provider);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public m0 get() {
        return c(this.f87758a.get(), this.f87759b.get(), this.f87760c.get(), this.f87761d.get(), this.f87762e);
    }
}
