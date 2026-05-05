package qp;

import android.content.Context;
import javax.inject.Provider;

/* JADX INFO: compiled from: CreationContextFactory_Factory.java */
/* JADX INFO: loaded from: classes4.dex */
public final class j implements rp.b<i> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider<Context> f63578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider<zp.a> f63579b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider<zp.a> f63580c;

    public j(Provider<Context> provider, Provider<zp.a> provider2, Provider<zp.a> provider3) {
        this.f63578a = provider;
        this.f63579b = provider2;
        this.f63580c = provider3;
    }

    public static j a(Provider<Context> provider, Provider<zp.a> provider2, Provider<zp.a> provider3) {
        return new j(provider, provider2, provider3);
    }

    public static i c(Context context, zp.a aVar, zp.a aVar2) {
        return new i(context, aVar, aVar2);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        return c(this.f63578a.get(), this.f63579b.get(), this.f63580c.get());
    }
}
