package ww;

import javax.inject.Provider;

/* JADX INFO: compiled from: SessionFirelogPublisherImpl_Factory.java */
/* JADX INFO: loaded from: classes4.dex */
public final class m0 implements yw.b<l0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider<com.google.firebase.f> f84826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider<zv.e> f84827b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider<zw.j> f84828c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Provider<h> f84829d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Provider<p30.h> f84830e;

    public m0(Provider<com.google.firebase.f> provider, Provider<zv.e> provider2, Provider<zw.j> provider3, Provider<h> provider4, Provider<p30.h> provider5) {
        this.f84826a = provider;
        this.f84827b = provider2;
        this.f84828c = provider3;
        this.f84829d = provider4;
        this.f84830e = provider5;
    }

    public static m0 a(Provider<com.google.firebase.f> provider, Provider<zv.e> provider2, Provider<zw.j> provider3, Provider<h> provider4, Provider<p30.h> provider5) {
        return new m0(provider, provider2, provider3, provider4, provider5);
    }

    public static l0 c(com.google.firebase.f fVar, zv.e eVar, zw.j jVar, h hVar, p30.h hVar2) {
        return new l0(fVar, eVar, jVar, hVar, hVar2);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public l0 get() {
        return c(this.f84826a.get(), this.f84827b.get(), this.f84828c.get(), this.f84829d.get(), this.f84830e.get());
    }
}
