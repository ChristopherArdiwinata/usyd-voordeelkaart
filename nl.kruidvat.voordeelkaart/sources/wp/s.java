package wp;

import android.content.Context;
import java.util.concurrent.Executor;
import javax.inject.Provider;

/* JADX INFO: compiled from: Uploader_Factory.java */
/* JADX INFO: loaded from: classes4.dex */
public final class s implements rp.b<r> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider<Context> f84604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider<qp.e> f84605b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider<xp.d> f84606c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Provider<x> f84607d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Provider<Executor> f84608e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Provider<yp.a> f84609f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Provider<zp.a> f84610g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Provider<zp.a> f84611h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Provider<xp.c> f84612i;

    public s(Provider<Context> provider, Provider<qp.e> provider2, Provider<xp.d> provider3, Provider<x> provider4, Provider<Executor> provider5, Provider<yp.a> provider6, Provider<zp.a> provider7, Provider<zp.a> provider8, Provider<xp.c> provider9) {
        this.f84604a = provider;
        this.f84605b = provider2;
        this.f84606c = provider3;
        this.f84607d = provider4;
        this.f84608e = provider5;
        this.f84609f = provider6;
        this.f84610g = provider7;
        this.f84611h = provider8;
        this.f84612i = provider9;
    }

    public static s a(Provider<Context> provider, Provider<qp.e> provider2, Provider<xp.d> provider3, Provider<x> provider4, Provider<Executor> provider5, Provider<yp.a> provider6, Provider<zp.a> provider7, Provider<zp.a> provider8, Provider<xp.c> provider9) {
        return new s(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static r c(Context context, qp.e eVar, xp.d dVar, x xVar, Executor executor, yp.a aVar, zp.a aVar2, zp.a aVar3, xp.c cVar) {
        return new r(context, eVar, dVar, xVar, executor, aVar, aVar2, aVar3, cVar);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public r get() {
        return c(this.f84604a.get(), this.f84605b.get(), this.f84606c.get(), this.f84607d.get(), this.f84608e.get(), this.f84609f.get(), this.f84610g.get(), this.f84611h.get(), this.f84612i.get());
    }
}
