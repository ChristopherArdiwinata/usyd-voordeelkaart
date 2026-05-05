package pp;

import javax.inject.Provider;

/* JADX INFO: compiled from: TransportRuntime_Factory.java */
/* JADX INFO: loaded from: classes4.dex */
public final class w implements rp.b<u> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider<zp.a> f61870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider<zp.a> f61871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider<vp.e> f61872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Provider<wp.r> f61873d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Provider<wp.v> f61874e;

    public w(Provider<zp.a> provider, Provider<zp.a> provider2, Provider<vp.e> provider3, Provider<wp.r> provider4, Provider<wp.v> provider5) {
        this.f61870a = provider;
        this.f61871b = provider2;
        this.f61872c = provider3;
        this.f61873d = provider4;
        this.f61874e = provider5;
    }

    public static w a(Provider<zp.a> provider, Provider<zp.a> provider2, Provider<vp.e> provider3, Provider<wp.r> provider4, Provider<wp.v> provider5) {
        return new w(provider, provider2, provider3, provider4, provider5);
    }

    public static u c(zp.a aVar, zp.a aVar2, vp.e eVar, wp.r rVar, wp.v vVar) {
        return new u(aVar, aVar2, eVar, rVar, vVar);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public u get() {
        return c(this.f61870a.get(), this.f61871b.get(), this.f61872c.get(), this.f61873d.get(), this.f61874e.get());
    }
}
