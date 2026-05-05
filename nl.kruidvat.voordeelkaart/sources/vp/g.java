package vp;

import javax.inject.Provider;

/* JADX INFO: compiled from: SchedulingConfigModule_ConfigFactory.java */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements rp.b<wp.f> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider<zp.a> f81517a;

    public g(Provider<zp.a> provider) {
        this.f81517a = provider;
    }

    public static wp.f a(zp.a aVar) {
        return (wp.f) rp.d.d(f.a(aVar));
    }

    public static g b(Provider<zp.a> provider) {
        return new g(provider);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public wp.f get() {
        return a(this.f81517a.get());
    }
}
