package vp;

import android.content.Context;
import javax.inject.Provider;
import wp.x;

/* JADX INFO: compiled from: SchedulingModule_WorkSchedulerFactory.java */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements rp.b<x> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider<Context> f81518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider<xp.d> f81519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider<wp.f> f81520c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Provider<zp.a> f81521d;

    public i(Provider<Context> provider, Provider<xp.d> provider2, Provider<wp.f> provider3, Provider<zp.a> provider4) {
        this.f81518a = provider;
        this.f81519b = provider2;
        this.f81520c = provider3;
        this.f81521d = provider4;
    }

    public static i a(Provider<Context> provider, Provider<xp.d> provider2, Provider<wp.f> provider3, Provider<zp.a> provider4) {
        return new i(provider, provider2, provider3, provider4);
    }

    public static x c(Context context, xp.d dVar, wp.f fVar, zp.a aVar) {
        return (x) rp.d.d(h.a(context, dVar, fVar, aVar));
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x get() {
        return c(this.f81518a.get(), this.f81519b.get(), this.f81520c.get(), this.f81521d.get());
    }
}
