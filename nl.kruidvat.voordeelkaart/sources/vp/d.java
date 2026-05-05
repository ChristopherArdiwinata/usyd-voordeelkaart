package vp;

import java.util.concurrent.Executor;
import javax.inject.Provider;
import wp.x;

/* JADX INFO: compiled from: DefaultScheduler_Factory.java */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements rp.b<c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider<Executor> f81512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider<qp.e> f81513b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider<x> f81514c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Provider<xp.d> f81515d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Provider<yp.a> f81516e;

    public d(Provider<Executor> provider, Provider<qp.e> provider2, Provider<x> provider3, Provider<xp.d> provider4, Provider<yp.a> provider5) {
        this.f81512a = provider;
        this.f81513b = provider2;
        this.f81514c = provider3;
        this.f81515d = provider4;
        this.f81516e = provider5;
    }

    public static d a(Provider<Executor> provider, Provider<qp.e> provider2, Provider<x> provider3, Provider<xp.d> provider4, Provider<yp.a> provider5) {
        return new d(provider, provider2, provider3, provider4, provider5);
    }

    public static c c(Executor executor, qp.e eVar, x xVar, xp.d dVar, yp.a aVar) {
        return new c(executor, eVar, xVar, dVar, aVar);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c(this.f81512a.get(), this.f81513b.get(), this.f81514c.get(), this.f81515d.get(), this.f81516e.get());
    }
}
