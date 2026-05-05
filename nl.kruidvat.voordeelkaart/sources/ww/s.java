package ww;

import javax.inject.Provider;

/* JADX INFO: compiled from: FirebaseSessions_Factory.java */
/* JADX INFO: loaded from: classes4.dex */
public final class s implements yw.b<l> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider<com.google.firebase.f> f84848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider<zw.j> f84849b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider<p30.h> f84850c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Provider<q0> f84851d;

    public s(Provider<com.google.firebase.f> provider, Provider<zw.j> provider2, Provider<p30.h> provider3, Provider<q0> provider4) {
        this.f84848a = provider;
        this.f84849b = provider2;
        this.f84850c = provider3;
        this.f84851d = provider4;
    }

    public static s a(Provider<com.google.firebase.f> provider, Provider<zw.j> provider2, Provider<p30.h> provider3, Provider<q0> provider4) {
        return new s(provider, provider2, provider3, provider4);
    }

    public static l c(com.google.firebase.f fVar, zw.j jVar, p30.h hVar, q0 q0Var) {
        return new l(fVar, jVar, hVar, q0Var);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public l get() {
        return c(this.f84848a.get(), this.f84849b.get(), this.f84850c.get(), this.f84851d.get());
    }
}
